package com.org.dsmms.busi.trans.controller;

import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.common.domain.SysJobBusi;
import com.org.dsmms.busi.common.service.ISysJobBusiService;
import com.org.dsmms.busi.homepage.service.IMedicalHomePageService;
import com.org.dsmms.busi.homepage.service.impl.MedicalHomePageServiceImpl;
import com.org.dsmms.busi.trans.ExcelColName;
import com.org.dsmms.busi.trans.service.ITransDataSourceService;
import com.org.dsmms.busi.utils.ExcelUtils;
import com.org.dsmms.common.core.domain.R;
import com.org.dsmms.common.json.JSONUtil;
import com.org.dsmms.common.utils.DateUtils;
import com.org.dsmms.common.utils.ListUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.models.auth.In;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFDateUtil;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * @author 不知名小卒
 * @create 2022-12-15 13:47
 * @Describe
 */
@Api(value = "导入源数据控制器", tags = {"导入源数据控制器"})
@RestController
@RequestMapping("/transData/trans")
public class TransDataSourceController {

    @Autowired
    private ITransDataSourceService dataSourceService;
    //    @Autowired
//    private IMedicalHomePageService medicalHomePageService;
    @Autowired
    private ISysJobBusiService sysJobBusiService;

    @RequestMapping(value = "/importExcelData", method = RequestMethod.POST)
    public void importExcelData(HttpServletRequest request, HttpServletResponse response) throws Exception {
        Map<String, Object> resultMap = new HashMap<>();
        String message = "导入成功！";
        String resultCode = "0";
        boolean isError = false;
        boolean oldVersion = true;
        Part filePart = request.getPart("upFile");
        if (null != filePart) {
            String fileName = filePart.getSubmittedFileName();
            if (fileName.matches("^.+\\.(?i)(xls)$")) {
                oldVersion = true;
            } else if (fileName.matches("^.+\\.(?i)(xlsx)$")) {
                oldVersion = false;
            } else {
                message = "导入的文件类型错误，后缀必须为.xls或.xlsx！";
                isError = true;
            }
            if (isError) {
                resultCode = "1";
                resultMap.put("resultCode", resultCode);
                resultMap.put("resultMsg", message);
                response.setHeader("Content-type", "text/html;charset=UTF-8");
                response.setCharacterEncoding("UTF-8");
                PrintWriter out = response.getWriter();
                out.write(JSONUtil.marshal(resultMap));
                return;
            }
            Workbook workbook = getworkBook(fileName, filePart.getInputStream());
            String settleName = "结算清单";
            String diagName = "DISEINFO（诊断信息）";
            String operName = "OPRNINFO（手术信息）";
            String feeItemName = "ITEMINFO（收费项目信息）";
            String feePlanName = "费用（统筹结算）";
            Map<String, List<Map<String, String>>> dataListMap = new HashMap<>();
            for (int k = 0; k < workbook.getNumberOfSheets(); k++) {
                //获取文件中的表格
                Sheet sheetAt = workbook.getSheetAt(k);
                String sheetName = sheetAt.getSheetName();
                String sheetInfo = BusiConstants.SHEET_NAME_DATA_TYPE_REL.get(sheetName);
                if (settleName.equalsIgnoreCase(sheetName)) {
                    List<Map<String, String>> settleMaps = commonSheet(sheetAt, 80, sheetInfo);
                    dataListMap.put("settleMaps", settleMaps);
                } else if (diagName.equalsIgnoreCase(sheetName)) {
                    List<Map<String, String>> diagMaps = commonSheet(sheetAt, 8, sheetInfo);
                    dataListMap.put("diagMaps", diagMaps);
                } else if (operName.equalsIgnoreCase(sheetName)) {
                    List<Map<String, String>> operMaps = commonSheet(sheetAt, 7, sheetInfo);
                    dataListMap.put("operMaps", operMaps);
                } else if (feeItemName.equalsIgnoreCase(sheetName)) {
                    List<Map<String, String>> feeItemMaps = commonSheet(sheetAt, 12, sheetInfo);
                    dataListMap.put("feeItemMaps", feeItemMaps);
                } else if (feePlanName.equalsIgnoreCase(sheetName)) {
                    List<Map<String, String>> feePlanMaps = commonSheet(sheetAt, 5, sheetInfo);
                    dataListMap.put("feePlanMaps", feePlanMaps);
                }
            }
            dataSourceService.insertMulitTransDataSource(dataListMap);
        }
        resultMap.put("resultCode", resultCode);
        resultMap.put("resultMsg", message);
        response.setHeader("Content-type", "text/html;charset=UTF-8");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();
        out.write(JSONUtil.marshal(resultMap));
    }

    /*结算清单导入接口（第一版）*/
    @RequestMapping(value = "/importExcelDataSingleExtend", method = RequestMethod.POST)
    public void importExcelDataSingleExtend(HttpServletRequest request, HttpServletResponse response) throws Exception {
        Map<String, Object> resultMap = new HashMap<>();
        String message = "导入成功！";
        String resultCode = "0";
        boolean isError = false;
        boolean oldVersion = true;
        Part filePart = request.getPart("upFile");
        if (null != filePart) {
            String fileName = filePart.getSubmittedFileName();
            if (fileName.matches("^.+\\.(?i)(xls)$")) {
                oldVersion = true;
            } else if (fileName.matches("^.+\\.(?i)(xlsx)$")) {
                oldVersion = false;
            } else {
                message = "导入的文件类型错误，后缀必须为.xls或.xlsx！";
                isError = true;
            }
            if (isError) {
                resultCode = "1";
                resultMap.put("resultCode", resultCode);
                resultMap.put("resultMsg", message);
                response.setHeader("Content-type", "text/html;charset=UTF-8");
                response.setCharacterEncoding("UTF-8");
                PrintWriter out = response.getWriter();
                out.write(JSONUtil.marshal(resultMap));
                return;
            }
            Workbook workbook = getworkBook(fileName, filePart.getInputStream());
            String settleName = "结算清单";
            List<Map<String, String>> extendMaps = new ArrayList<>();
            Map<String, List<Map<String, String>>> dataListMap = new HashMap<>();
            for (int k = 0; k < workbook.getNumberOfSheets(); k++) {
                //获取文件中的表格
                Sheet sheetAt = workbook.getSheetAt(k);
                String sheetName = sheetAt.getSheetName();
                String sheetInfo = BusiConstants.SHEET_NAME_DATA_TYPE_REL.get(sheetName);
                if (settleName.equalsIgnoreCase(sheetName)) {
                    List<Map<String, String>> settleMaps = commonSheet(sheetAt, 80, sheetInfo);
                    dataListMap.put("settleMaps", settleMaps);
                } else {
                    List<Map<String, String>> tempMaps = commonSheet(sheetAt, 12, sheetInfo);
                    extendMaps.addAll(tempMaps);
                    dataListMap.put("extendMaps", extendMaps);
                }
            }
            dataSourceService.insertMulitTransDataSourceSingleExtend(dataListMap);
        }
        resultMap.put("resultCode", resultCode);
        resultMap.put("resultMsg", message);
        response.setHeader("Content-type", "text/html;charset=UTF-8");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();
        out.write(JSONUtil.marshal(resultMap));

    }

    /*病案首页批量导入接口（霍山县医院用）*/
    @PostMapping(value = "/importExcelDataSingleExtendHomePageUse")
    public void importExcelDataSingleExtendHomepageUse(HttpServletRequest request, HttpServletResponse response) throws Exception {
        Map<String, Object> resultMap = new HashMap<>();
        String message = "导入成功！";
        Integer resultCode = 0;
        boolean isError = false;
        boolean oldVersion = true;
        Part filePart = request.getPart("upFile");
        if (null != filePart) {
            String fileName = filePart.getSubmittedFileName();
            if (fileName.matches("^.+\\.(?i)(xls)$")) {
                oldVersion = true;
            } else if (fileName.matches("^.+\\.(?i)(xlsx)$")) {
                oldVersion = false;
            } else {
                message = "导入的文件类型错误，后缀必须为.xls或.xlsx！";
                isError = true;
            }
            if (isError) {
                resultCode = 1;
                resultMap.put("resultCode", resultCode);
                resultMap.put("resultMsg", message);
                response.setHeader("Content-type", "text/html;charset=UTF-8");
                response.setCharacterEncoding("UTF-8");
                PrintWriter out = response.getWriter();
                out.write(JSONUtil.marshal(resultMap));
                return;
            }
            Workbook workbook = getworkBook(fileName, filePart.getInputStream());
            List<Map<String, String>> extendMaps = new ArrayList<>();
            Map<String, List<Map<String, String>>> dataListMap = new HashMap<>();
            /* 各部分位置
               homepage 0-41 92-114 191-202
               diagInfo 41-92
               operInfo 114-191
               feeItemInfo 202-246
            */
            //获取第一个表格
            Sheet sheetAt = workbook.getSheetAt(0);
            List<Map<String, String>> homepageMaps = commonSheet(sheetAt, addNumbers(0, 41, 92, 114, 191, 202), BusiConstants.HOMEPAGE_NAME_DATA_TYPE_REL_HOMEPAGE, 7);
            dataListMap.put("homepageMaps", homepageMaps);
            extendMaps.addAll(commonSheet(sheetAt, addNumbers(41, 92), BusiConstants.HOMEPAGE_NAME_DATA_TYPE_REL_DIAGINFO, 7));
            extendMaps.addAll(commonSheet(sheetAt, addNumbers(114, 191), BusiConstants.HOMEPAGE_NAME_DATA_TYPE_REL_OPERINFO, 7));
            extendMaps.addAll(commonSheet(sheetAt, addNumbers(202, 246), BusiConstants.HOMEPAGE_NAME_DATA_TYPE_REL_FEEITEMINFO, 7));
            dataListMap.put("extendMaps", extendMaps);
            int result = dataSourceService.insertMulitTransDataSourceSingleExtendHomepageUse(dataListMap);
        }
        resultMap.put("resultCode", resultCode);
        resultMap.put("resultMsg", message);
        response.setHeader("Content-type", "text/html;charset=UTF-8");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();
        out.write(JSONUtil.marshal(resultMap));

    }

    @ApiOperation("病案首页批量导入接口")
    @PostMapping(value = "/importExcelDataSingleExtendHomePageListUse")
    public void importExcelDataSingleExtendHomepageListUse(HttpServletRequest request, HttpServletResponse response) throws Exception {
        Map<String, Object> resultMap = new HashMap<>();
        String message = "导入成功！";
        Integer resultCode = 0;
        boolean isError = false;
        boolean oldVersion = true;
        Part filePart = request.getPart("upFile");
        if (null != filePart) {
            String fileName = filePart.getSubmittedFileName();
            if (fileName.matches("^.+\\.(?i)(xls)$")) {
                oldVersion = true;
            } else if (fileName.matches("^.+\\.(?i)(xlsx)$")) {
                oldVersion = false;
            } else {
                message = "导入的文件类型错误，后缀必须为.xls或.xlsx！";
                isError = true;
            }
            if (isError) {
                resultCode = 1;
                resultMap.put("code", resultCode);
                resultMap.put("msg", message);
                resultMap.put("data","");
                response.setHeader("Content-type", "text/html;charset=UTF-8");
                response.setCharacterEncoding("UTF-8");
                PrintWriter out = response.getWriter();
                out.write(JSONUtil.marshal(resultMap));
                return;
            }
            Workbook workbook = getworkBook(fileName, filePart.getInputStream());
            List<Map<String, String>> extendMaps = new ArrayList<>();
            Map<String, List<Map<String, String>>> dataListMap = new HashMap<>();
            /* 各部分位置(掐头不去尾)
               homepage 0-46 111-133 353-364
               diagInfo 46-111
               operInfo 133-353
               feeItemInfo 364-394
            */
            //获取第一个表格
            Sheet sheetAt = workbook.getSheetAt(0);
            List<Map<String, String>> homepageMaps = commonSheet(sheetAt, addNumbers(0, 46, 111, 133, 353, 364), BusiConstants.HOMEPAGE_NAME_DATA_TYPE_REL_HOMEPAGE, 8);
            dataListMap.put("homepageMaps", homepageMaps);
            extendMaps.addAll(commonSheet(sheetAt, addNumbers(46, 111), BusiConstants.HOMEPAGE_NAME_DATA_TYPE_REL_DIAGINFO, 8));
            extendMaps.addAll(commonSheet(sheetAt, addNumbers(133, 353), BusiConstants.HOMEPAGE_NAME_DATA_TYPE_REL_OPERINFO, 8));
            extendMaps.addAll(commonSheet(sheetAt, addNumbers(364, 394), BusiConstants.HOMEPAGE_NAME_DATA_TYPE_REL_FEEITEMINFO, 8));
            dataListMap.put("extendMaps", extendMaps);
            int result = dataSourceService.insertMulitTransDataSourceSingleExtendHomepageListUse(dataListMap);
        }
        resultMap.put("code", resultCode);
        resultMap.put("msg", message);
        resultMap.put("data","");
        response.setHeader("Content-type", "text/html;charset=UTF-8");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();
        out.write(JSONUtil.marshal(resultMap));
    }

    @ApiOperation("kc部分数据批量导入接口")
    @PostMapping(value = "/importExcelDataSingleExtendKcUse")
    public void importExcelDataSingleExtendKcUse(HttpServletRequest request, HttpServletResponse response) throws Exception {
        Map<String, Object> resultMap = new HashMap<>();
        String message = "导入成功！";
        Integer resultCode = 0;
        boolean isError = false;
        boolean oldVersion = true;
        Part filePart = request.getPart("upFile");
        if (null != filePart) {
            String fileName = filePart.getSubmittedFileName();
            if (fileName.matches("^.+\\.(?i)(xls)$")) {
                oldVersion = true;
            } else if (fileName.matches("^.+\\.(?i)(xlsx)$")) {
                oldVersion = false;
            } else {
                message = "导入的文件类型错误，后缀必须为.xls或.xlsx！";
                isError = true;
            }
            if (isError) {
                resultCode = 1;
                resultMap.put("code", resultCode);
                resultMap.put("msg", message);
                resultMap.put("data","");
                response.setHeader("Content-type", "text/html;charset=UTF-8");
                response.setCharacterEncoding("UTF-8");
                PrintWriter out = response.getWriter();
                out.write(JSONUtil.marshal(resultMap));
                return;
            }
            Workbook workbook = getworkBook(fileName, filePart.getInputStream());
            List<Map<String, String>> extendMaps = new ArrayList<>();
            Map<String, List<Map<String, String>>> dataListMap = new HashMap<>();
            /* 各部分位置(掐头不去尾,(] )
               homepage 0-35,50-62,99-123,203-233,319-334
               diagInfo 35-38,62-99
               operInfo 123-203,38-50
               feeItemInfo 233-308,308-319
            */
            //获取第一个表格
            Sheet sheetAt = workbook.getSheetAt(0);
            List<Map<String, String>> homepageMaps = commonSheetKcUse(sheetAt, addNumbers(0, 35, 50, 62, 99, 123, 203, 233, 319, 334), BusiConstants.HOMEPAGE_NAME_DATA_TYPE_REL_HOMEPAGE, 5);
            dataListMap.put("homepageMaps", homepageMaps);
            extendMaps.addAll(commonSheetKcUse(sheetAt, addNumbers(35, 38, 62, 99), BusiConstants.HOMEPAGE_NAME_DATA_TYPE_REL_DIAGINFO, 5));
            extendMaps.addAll(commonSheetKcUse(sheetAt, addNumbers(38,50,123, 203), BusiConstants.HOMEPAGE_NAME_DATA_TYPE_REL_OPERINFO, 5));
            extendMaps.addAll(commonSheetKcUse(sheetAt, addNumbers(233, 319), BusiConstants.HOMEPAGE_NAME_DATA_TYPE_REL_FEEITEMINFO, 5));
            dataListMap.put("extendMaps", extendMaps);
            int result = dataSourceService.insertMulitTransDataSourceSingleExtendKcUse(dataListMap);
        }
        resultMap.put("code", resultCode);
        resultMap.put("msg", message);
        resultMap.put("data","");
        response.setHeader("Content-type", "text/html;charset=UTF-8");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();
        out.write(JSONUtil.marshal(resultMap));
    }

    private List<Integer> addNumbers(Integer... numbers) {
        List<Integer> result = new ArrayList<>();
        for (Integer num : numbers) {
            result.add(num);
        }
        return result;
    }

    private static List<Map<String, String>> commonSheet(Sheet sheet, int length, String dataType) {
        Iterator<Row> rowIterator = sheet.rowIterator();
        List<Map<String, String>> dataSources = new ArrayList<>();
        int rowNumber = 0;
        while (rowIterator.hasNext()) {
            Row row = rowIterator.next();
            Map<String, String> dataSource = new LinkedHashMap<>();
            rowNumber++;
            dataSource.put("fileRowId", String.valueOf(rowNumber));
            dataSource.put("dataType", dataType);
            if (rowNumber < 3) {
                // 过滤表头
                continue;
            }
            for (int k = 0; k < length; k++) {
                Cell cellTemp = row.getCell(k);
                String cellValue = "";
                if (k == 0 && cellTemp.getCellType() == CellType.NUMERIC) {
                    Double cellValueDouble = cellTemp.getNumericCellValue();
                    cellValue = String.valueOf(cellValueDouble.longValue());
                } else {
                    cellValue = getCellValue(cellTemp);
                }
                dataSource.put("col" + String.valueOf(k + 1), cellValue);
            }
            dataSources.add(dataSource);
        }
        return dataSources;
    }

    private static List<Map<String, String>> commonSheet(Sheet sheet, List<Integer> numbers, String dataType, Integer adLocation) {
        Iterator<Row> rowIterator = sheet.rowIterator();
        List<Map<String, String>> dataSources = new ArrayList<>();
        int rowNumber = 0;
        while (rowIterator.hasNext()) {
            Row row = rowIterator.next();
            if (ExcelUtils.isEmptyRow(row)) {
                break;
            }
            Map<String, String> dataSource = new LinkedHashMap<>();
            rowNumber++;
            dataSource.put("fileRowId", String.valueOf(rowNumber));
            dataSource.put("dataType", dataType);
            if (rowNumber < 4) {
                //处理行名和标头关系
                //  dealTitleOfCol(row);
                // 过滤表头
                continue;
            }
            if (!BusiConstants.HOMEPAGE_NAME_DATA_TYPE_REL_HOMEPAGE.equals(dataType)) {
                //添加col1(病案号)
                Cell cellTemp = row.getCell(adLocation);
                String cellValue = getCellValue(cellTemp);
                dataSource.put("col1", cellValue);
            }
            for (int i = 0; i <= numbers.size(); i += 2) {
                if (i == numbers.size()) {
                    dataSources.add(dataSource);
                    break;
                }
                for (int k = numbers.get(i); k < numbers.get(i + 1); k++) {
                    Cell cellTemp = row.getCell(k);
                    if (cellTemp != null) {
                        String cellValue = "";
                        if (k == 0 && cellTemp.getCellType() == CellType.NUMERIC) {
                            Double cellValueDouble = cellTemp.getNumericCellValue();
                            cellValue = String.valueOf(cellValueDouble.longValue());
                        } else {
                            cellValue = getCellValue(cellTemp);
                        }
                        dataSource.put("col" + String.valueOf(k + 1), cellValue);
                    } else {
                        //必填位置1，4,9,43,46,354,365
                        if (k == 0 || k == 3 || k == 8 || k == 42 || k == 46 || k == 354 || k == 365) {
                            throw new RuntimeException("第" + k + 1 + "行存在空值,该行为必填，请检查");
                        }
                        dataSource.put("col" + String.valueOf(k + 1), "");
                    }
                }

            }
        }
        return dataSources;
    }

    /*kc用数据导入*/
    private static List<Map<String, String>> commonSheetKcUse(Sheet sheet, List<Integer> numbers, String dataType, Integer adLocation) {
        Iterator<Row> rowIterator = sheet.rowIterator();
        List<Map<String, String>> dataSources = new ArrayList<>();
        int rowNumber = 0;
        while (rowIterator.hasNext()) {
            Row row = rowIterator.next();
            if (ExcelUtils.isEmptyRow(row)) {
                break;
            }
            Map<String, String> dataSource = new LinkedHashMap<>();
            rowNumber++;
            dataSource.put("fileRowId", String.valueOf(rowNumber));
            dataSource.put("dataType", dataType);
            if (rowNumber < 3) {
                //处理行名和标头关系
                //  dealTitleOfCol(row);
                // 过滤表头
                continue;
            }
            //此处的homepage代表页面主单不做改动
            if (!BusiConstants.HOMEPAGE_NAME_DATA_TYPE_REL_HOMEPAGE.equals(dataType)) {
                //添加col1(病案号)
                Cell cellTemp = row.getCell(adLocation);
                String cellValue = getCellValue(cellTemp);
                dataSource.put("col1", cellValue);
            }
            for (int i = 0; i <= numbers.size(); i += 2) {
                if (i == numbers.size()) {
                    dataSources.add(dataSource);
                    break;
                }
                for (int k = numbers.get(i); k < numbers.get(i + 1); k++) {
                    Cell cellTemp = row.getCell(k);
                    if (cellTemp != null) {
                        String cellValue = "";
                        if (k == 0 && cellTemp.getCellType() == CellType.NUMERIC) {
                            Double cellValueDouble = cellTemp.getNumericCellValue();
                            cellValue = String.valueOf(cellValueDouble.longValue());
                        } else {
                            cellValue = getCellValue(cellTemp);
                        }
                        dataSource.put("col" + String.valueOf(k + 1), cellValue);
                    } else {
//                        //必填位置1，4,9,43,46,354,365
//                        if (k == 0 || k == 3 || k == 8 || k == 42 || k == 46 || k == 354 || k == 365) {
//                            throw new RuntimeException("第" + k + 1 + "行存在空值,该行为必填，请检查");
//                        }
                        dataSource.put("col" + String.valueOf(k + 1), "");
                    }
                }

            }
        }
        return dataSources;
    }

    private static void dealTitleOfCol(Row row) {
        for (int k = 0; k < row.getLastCellNum(); k++) {
            Cell cellTemp = row.getCell(k);
            String cellValue = "";
            if (k == 0 && cellTemp.getCellType() == CellType.NUMERIC) {
                Double cellValueDouble = cellTemp.getNumericCellValue();
                cellValue = String.valueOf(cellValueDouble.longValue());
            } else {
                cellValue = getCellValue(cellTemp);
            }
            ExcelColName[] values = ExcelColName.values();
            for (ExcelColName value : values) {
                if (value.getColCode().equals(cellValue)) {
                    value.setColLocation("col" + (k + 1));
                }
            }
        }
    }

    private static String getCellValue(Cell cell) {
        String cellValue = null;
        if (cell == null) {
            cellValue = null;
        } else if (cell.getCellType() == CellType.BLANK || cell.getCellType() == CellType.ERROR) {
            cellValue = "";
        } else if (cell.getCellType() == CellType.STRING) {
            cellValue = cell.getStringCellValue();
        } else if (cell.getCellType() == CellType.NUMERIC) {
            if (HSSFDateUtil.isCellDateFormatted(cell)) {
                Date dateCellValue = cell.getDateCellValue();
                cellValue = DateFormatUtils.format(dateCellValue, DateUtils.YYYY_MM_DD_HH_MM_SS);
            } else {
                Double numericCellValue = cell.getNumericCellValue();
                if (isIntegerForDouble(numericCellValue)) {
                    cellValue = String.valueOf(numericCellValue.longValue());
                } else {
                    cellValue = String.valueOf(numericCellValue);
                }
            }
        } else if (cell.getCellType() == CellType.BOOLEAN) {
            cellValue = String.valueOf(cell.getBooleanCellValue());
        } else if (cell.getCellType() == CellType.FORMULA) {
            cellValue = cell.getCellFormula();
        }
        return cellValue != null ? cellValue.trim() : "";
    }

    public static boolean isIntegerForDouble(Double obj) {
        double eps = 1e-10;
        return obj - Math.floor(obj) < eps;
    }

    public static Workbook getworkBook(String fileName, InputStream inputStream) throws IOException {
        Workbook workbook = null;
        if (fileName.endsWith(".xls")) {
            workbook = new HSSFWorkbook(inputStream);
        } else if (fileName.endsWith(".xlsx")) {
            workbook = new XSSFWorkbook(inputStream);
        }
        return workbook;
    }


    @RequestMapping(value = "/doTranKCData", method = RequestMethod.POST)
    public R<String> doTranKCData(@RequestParam("dealNum") Integer dealNum) throws Exception {
        dataSourceService.doTransKCDataService(dealNum);
        return R.ok("开始处理，KC表条数据");
    }

    @PostMapping(value = "/doTranSettleData")
    public R<String> doTranSettleData(@RequestParam("dealNum") Integer dealNum) throws Exception {
        SysJobBusi querySysJobBusi = new SysJobBusi();
        querySysJobBusi.setBusiStatus("1");
        querySysJobBusi.setStatusCd(Integer.valueOf(BusiConstants.STATUS_CD_USING));
        List<SysJobBusi> sysJobBusies = sysJobBusiService.selectSysJobBusiList(querySysJobBusi);
        if (!ListUtil.isListEmpty(sysJobBusies)) {
            for (SysJobBusi sysJobBusi : sysJobBusies) {
                String busiCode = sysJobBusi.getBusiCode();
                String[] split = busiCode.split(",");
                dataSourceService.doTransSettleDataService(dealNum, split[0], split[1]);
            }
        }
        return R.ok("开始处理，KC表条数据");
    }
}
