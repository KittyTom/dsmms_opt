package com.org.dsmms;

import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.attr.service.IAttrValueSourceService;
import com.org.dsmms.busi.common.domain.FuncTypeDict;
import com.org.dsmms.busi.common.domain.SettleRatioDict;
import com.org.dsmms.busi.common.service.IFuncTypeDictService;
import com.org.dsmms.busi.common.service.ISettleDictService;
import com.org.dsmms.busi.common.service.ISettleRatioDictService;
import com.org.dsmms.busi.drg.controller.DrgController;
import com.org.dsmms.busi.drg.domain.Data;
import com.org.dsmms.busi.homepage.domain.*;
import com.org.dsmms.busi.homepage.mapper.PreconditionColumnRelMapper;
import com.org.dsmms.busi.homepage.mapper.VerifColumnRelMapper;
import com.org.dsmms.busi.homepage.mapper.VerifRuleDictMapper;
import com.org.dsmms.busi.homepage.service.IMedicalHomePageService;
import com.org.dsmms.busi.homepage.service.IVerifRuleMultiService;
import com.org.dsmms.busi.kc.domain.Kc21;
import com.org.dsmms.busi.kc.domain.Kc22;
import com.org.dsmms.busi.kc.domain.Kc24;
import com.org.dsmms.busi.kc.service.IKc21Service;
import com.org.dsmms.busi.kc.service.IKc22Service;
import com.org.dsmms.busi.kc.service.IKc24Service;
import com.org.dsmms.busi.trans.domain.TransDataSource;
import com.org.dsmms.busi.trans.service.ITransDataSourceService;
import com.org.dsmms.common.utils.DateUtils;
import com.org.dsmms.common.utils.ListUtil;
import com.org.dsmms.common.utils.StringUtils;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.apache.poi.hssf.usermodel.HSSFDateUtil;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.*;

/**
 * 启动程序
 *
 * @author Captain
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = DsmmsApplication.class)
public class DsmmsApplicationImportDataTests {

    @Autowired
    private ITransDataSourceService dataSourceService;

    @Autowired
    private IVerifRuleMultiService verifRuleMultiService;

    @Test
    public void testImportExcel() {
        Map<String, List<Map<String, String>>> stringListMap = new HashMap<>();
        try {
            stringListMap = dealImportExcel();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        System.out.println("/** ===========save==data==start============= */");
        if (!stringListMap.isEmpty()) {
            System.out.println("/** ===========save==data==ing============= */");
            dataSourceService.insertMulitTransDataSource(stringListMap);
        }
        System.out.println("/** ===========save==data==end============= */");
    }


    public static Map<String, List<Map<String, String>>> dealImportExcel() throws Exception {
        FileInputStream inputStream = new FileInputStream("G://testFile//清单真实测试数据.xlsx");
        //获取名称
        String fileName = "清单真实测试数据.xlsx";
        //判断什么版本
        Workbook workbook = getworkBook(fileName, inputStream);
        int length = workbook.getNumberOfSheets();
        System.out.println("共有多少个sheet页: " + length);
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
        return dataListMap;
    }

    private static List<Map<String, String>> commonSheet(Sheet sheet, int length, String dataType) {
        Iterator<Row> rowIterator = sheet.rowIterator();
        List<Map<String, String>> dataSources = new ArrayList<>();
        int rowNumber = 0;
        while (rowIterator.hasNext()) {
            Row row = rowIterator.next();
            Map<String, String> dataSource = new HashMap<>();
            rowNumber++;
            dataSource.put("fileRowId", String.valueOf(rowNumber));
            dataSource.put("dataType", dataType);
            if (rowNumber < 3) {
                // 过滤表头
                //continue;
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


    @Test
    public void testImportExcelSingleExtend() {
        Map<String, List<Map<String, String>>> stringListMap = new HashMap<>();
        try {
            stringListMap = dealImportExcelSingleExtend();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        System.out.println("/** ===========save==data==start============= */");
        if (!stringListMap.isEmpty()) {
            System.out.println("/** ===========save==data==ing============= */");
            dataSourceService.insertMulitTransDataSourceSingleExtend(stringListMap);
        }
        System.out.println("/** ===========save==data==end============= */");
    }


    public static Map<String, List<Map<String, String>>> dealImportExcelSingleExtend() throws Exception {
        FileInputStream inputStream = new FileInputStream("G://testFile//结算清单202201-10.xlsx");
        //获取名称
        String fileName = "清单真实测试数据.xlsx";
        //判断什么版本
        Workbook workbook = getworkBook(fileName, inputStream);
        int length = workbook.getNumberOfSheets();
        System.out.println("共有多少个sheet页: " + length);
        String settleName = "结算清单";
        String diagName = "DISEINFO（诊断信息）";
        String operName = "OPRNINFO（手术信息）";
        String feeItemName = "ITEMINFO（收费项目信息）";
        String feePlanName = "费用（统筹结算）";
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
        return dataListMap;
    }

    @Test
    public void testTransData() {
        TransDataSource qryTransSource = new TransDataSource();
        //List<TransDataSource> transDataSources = dataSourceService.selectTransDataSourceList(qryTransSource);
        Long id = 6187L;
        TransDataSource transDataSource = dataSourceService.selectTransDataSourceByTransDataSourceId(id);
        String transType = "1000";
        dataSourceService.transDataToHomePage(transDataSource, transType);
    }

    @Test
    public void testVerifBatch() {
        Long id = 33L;
        Map<String, Object> stringObjectMap = verifRuleMultiService.saveVerifBatch(id);
        System.out.println(stringObjectMap);
    }


    @Test
    public void testVerifBatchSingle() {
        Long id = 31L;
        Map<String, Object> testMap = new HashMap<>();
        Date date = DateUtils.parseDate("1993-11-04");
        testMap.put("CSRQ", date);
        testMap.put("HZZJHM", "140424199310044418");
        // testMap.put("HZZJHM","");
        testMap.put("HZZJLB", "01");
        testMap.put("ruleDictNbr", "CSRQ.3.1");

        VerifBatch verifBatch = verifRuleMultiService.saveVerifDataForMap(testMap);
        System.out.println(verifBatch);
    }

    @Test
    public void testVerifBatchSingleXB() {
        Long id = 31L;
        Map<String, Object> testMap = new HashMap<>();
        Date date = DateUtils.parseDate("1993-11-04");
        testMap.put("CSRQ", date);
        testMap.put("HZZJHM", "140424199310044418");
        testMap.put("NL", "39");
        Date date1 = DateUtils.parseDate("2022-10-11 15:10:20");
        testMap.put("RYSJ", date1);
        testMap.put("ruleDictNbr", "NL.3.1");
        VerifBatch verifBatch = verifRuleMultiService.saveVerifDataForMap(testMap);
        System.out.println(verifBatch);
    }

    @Test
    public void testListSort() {
        List<String> list = new ArrayList<>();
        list.add("20");
        list.add("30");
        list.add("10");
        list.add("3");
        list.add("2");
        list.add("87");
        list.sort((s1, s2) -> {
            return Integer.valueOf(s1) - Integer.valueOf(s2);
        });
        System.out.println(list);
    }



    @Autowired
    private IFuncTypeDictService funcTypeDictService;
    @Test
    public void testFuncTypeCode() {
        String str = "市医保";
        FuncTypeDict fundTypeCode = funcTypeDictService.getFundTypeCode(str);
        System.out.println(fundTypeCode);
    }


    @Autowired
    private VerifColumnRelMapper verColuRelDao;
    @Autowired
    private PreconditionColumnRelMapper preColuRelDao;
    @Autowired
    private VerifRuleDictMapper verfRuleDictDao;

    @Test
    public void addPreconditionDataAll() {
        List<String> strs = new ArrayList<>();
        strs.add("JBDM1.2.2");
        strs.add("JBDM1.3.1");
        strs.add("RYBQ1.1.1");
        strs.add("JBDM1.3.1");
        strs.add("SSJCZMC1.1.1");
        strs.add("SSJCZMC1.2.1");
        strs.add("SSJCZMC1.3.1");
        strs.add("SSJCZBM1.2.1");
        strs.add("SSJCZBM1.2.2");
        strs.add("SSJCZRQ1.1.1");
        strs.add("SSJCZKSSJ1.1.1");
        strs.add("SSJCZKSSJ1.3.1");
        strs.add("SSJCZKSSJ1.3.2");
        strs.add("SSJCZJSSJ1.1.1");
        strs.add("MZKSSJ1.1.1");
        strs.add("MZKSSJ1.3.1");
        strs.add("MZJSSJ1.1.1");
        strs.add("SXPZ1.2.1");
        strs.add("SXL1.1.1");
        strs.add("SXLDW1.1.1");
        strs.add("MZFS1.1.1");
        strs.add("SZ1.1.1");
        strs.add("SZYSDM1.1.1");
        strs.add("MZYS1.1.1");
        strs.add("MZYSDM1.1.1");
        strs.forEach(e -> {
            addPreconditionData(e.trim());
        });
    }


    public void addPreconditionData(String ruleDictNbr) {
        PreconditionColumnRel qryPreColuRel = new PreconditionColumnRel();
        qryPreColuRel.setRuleDictNbr(ruleDictNbr);
        //qryPreColuRel.setStatusCd(BusiConstants.STATUS_CD_USING);
        List<PreconditionColumnRel> preColuRels = preColuRelDao.selectPreconditionColumnRelList(qryPreColuRel);
        PreconditionColumnRel preRel = preColuRels.get(0);

        List<PreconditionColumnRel> preRels = new ArrayList<>();
        int index = ruleDictNbr.indexOf("1");
        String ruleDictNbrS1 = ruleDictNbr.substring(0, index);
        String ruleDictNbrS2 = ruleDictNbr.substring(index + 1, ruleDictNbr.length());
        String s0 = "1";
        for (int i = 2; i <= 10; i++) {
            PreconditionColumnRel rel = new PreconditionColumnRel();
            String nbr = ruleDictNbrS1 + i + ruleDictNbrS2;
            VerifRuleDict qryDict = new VerifRuleDict();
            qryDict.setRuleDictNbr(nbr);
            //qryDict.setStatusCd(BusiConstants.STATUS_CD_USING);
            List<VerifRuleDict> dicts = verfRuleDictDao.selectVerifRuleDictList(qryDict);
            if (!ListUtil.isListEmpty(dicts)) {
                VerifRuleDict ruleDict = dicts.get(0);
                rel.setVerifRuleDictId(ruleDict.getVerifRuleDictId());
            }
            dicts.get(0);
            rel.setRuleDictNbr(nbr);
            String s1 = i + "";
            String verifColumnName = preRel.getVerifColumnName();
            verifColumnName = verifColumnName.replace(s0, s1);
            rel.setVerifColumnName(verifColumnName);
            String columnSt = preRel.getRelColumnSt();
            if (StringUtils.isNotEmpty(columnSt)) {
                columnSt = columnSt.replace(s0, s1);
                rel.setRelColumnSt(columnSt);
            }
            String columnNd = preRel.getRelColumnNd();
            if (StringUtils.isNotEmpty(columnNd)) {
                columnNd = columnNd.replace(s0, s1);
                rel.setRelColumnNd(columnNd);
            }
            String columnRd = preRel.getRelColumnRd();
            if (StringUtils.isNotEmpty(columnRd)) {
                columnRd = columnRd.replace(s0, s1);
                rel.setRelColumnRd(columnRd);
            }
            String columnTh = preRel.getRelColumnTh();
            if (StringUtils.isNotEmpty(columnTh)) {
                columnTh = columnTh.replace(s0, s1);
                rel.setRelColumnTh(columnTh);
            }
            rel.setRelType(preRel.getRelType());
            rel.setColumnValueType(preRel.getColumnValueType());
            rel.setColumnValueSt(preRel.getColumnValueSt());
            rel.setColumnValueNd(preRel.getColumnValueNd());
            rel.setColumnValueRd(preRel.getColumnValueRd());
            rel.setColumnValueTh(preRel.getColumnValueTh());
            rel.setColumnValueFth(preRel.getColumnValueFth());

            rel.setCreateDate(DateUtils.getNowDate());
            rel.setUpdateDate(DateUtils.getNowDate());
            rel.setStatusDate(DateUtils.getNowDate());
            rel.setCreateStaff(BusiConstants.COMMON_STAFF_ID);
            preRels.add(rel);
        }


        preRels.forEach(e -> {
            System.out.println(e);
            preColuRelDao.insertPreconditionColumnRel(e);
        });
    }


    @Test
    public void addVerifDataAll() {
        List<String> strs = new ArrayList<>();
        strs.add("QTZD1.2.1");
        strs.add("QTZD1.3.1");
        strs.add("JBDM1.2.1");
        strs.add("JBDM1.2.2");
        strs.add("JBDM1.3.1");
        strs.add("RYBQ1.1.1");
        strs.add("SSJCZMC1.1.1");
        strs.add("SSJCZMC1.2.1");
        strs.add("SSJCZMC1.3.1");
        strs.add("SSJCZBM1.2.1");
        strs.add("SSJCZBM1.2.2");
        strs.add("SSJCZRQ1.1.1");
        strs.add("SSJCZKSSJ1.1.1");
        strs.add("SSJCZKSSJ1.3.1");
        strs.add("SSJCZKSSJ1.3.2");
        strs.add("SSJCZJSSJ1.1.1");
        strs.add("MZKSSJ1.1.1");
        strs.add("MZKSSJ1.3.1");
        strs.add("MZJSSJ1.1.1");
        strs.add("MZFS1.1.1");
        strs.add("SZ1.1.1");
        strs.add("SZYSDM1.1.1");
        strs.add("MZYS1.1.1");
        strs.add("MZYSDM1.1.1");
        strs.add("SXL1.1.1");
        strs.add("SXLDW1.1.1");
        strs.forEach(e -> {
            addVerifData(e.trim());
        });
    }


    public void addVerifData( String ruleDictNbr) {

        VerifColumnRel qryVerifColuRel = new VerifColumnRel();
        qryVerifColuRel.setRuleDictNbr(ruleDictNbr);
        //qryVerifColuRel.setStatusCd(BusiConstants.STATUS_CD_USING);
        List<VerifColumnRel> preColuRels = verColuRelDao.selectVerifColumnRelList(qryVerifColuRel);
        VerifColumnRel preRel = preColuRels.get(0);

        List<VerifColumnRel> preRels = new ArrayList<>();
        int index = ruleDictNbr.indexOf("1");
        String ruleDictNbrS1 = ruleDictNbr.substring(0, index);
        String ruleDictNbrS2 = ruleDictNbr.substring(index + 1, ruleDictNbr.length());
        String s0 = "1";
        for (int i = 2; i <= 10; i++) {
            VerifColumnRel rel = new VerifColumnRel();
            String nbr = ruleDictNbrS1 + i + ruleDictNbrS2;
            VerifRuleDict qryDict = new VerifRuleDict();
            qryDict.setRuleDictNbr(nbr);
            //qryDict.setStatusCd(BusiConstants.STATUS_CD_USING);
            List<VerifRuleDict> dicts = verfRuleDictDao.selectVerifRuleDictList(qryDict);
            if (!ListUtil.isListEmpty(dicts)) {
                VerifRuleDict ruleDict = dicts.get(0);
                rel.setVerifRuleDictId(ruleDict.getVerifRuleDictId());
            }
            dicts.get(0);
            rel.setRuleDictNbr(nbr);
            String s1 = i + "";
            String verifColumnName = preRel.getVerifColumnName();
            verifColumnName = verifColumnName.replace(s0, s1);
            rel.setVerifColumnName(verifColumnName);
            String columnSt = preRel.getRelColumnSt();
            if (StringUtils.isNotEmpty(columnSt)) {
                columnSt = columnSt.replace(s0, s1);
                rel.setRelColumnSt(columnSt);
            }
            String columnNd = preRel.getRelColumnNd();
            if (StringUtils.isNotEmpty(columnNd)) {
                columnNd = columnNd.replace(s0, s1);
                rel.setRelColumnNd(columnNd);
            }
            String columnRd = preRel.getRelColumnRd();
            if (StringUtils.isNotEmpty(columnRd)) {
                columnRd = columnRd.replace(s0, s1);
                rel.setRelColumnRd(columnRd);
            }
            String columnTh = preRel.getRelColumnTh();
            if (StringUtils.isNotEmpty(columnTh)) {
                columnTh = columnTh.replace(s0, s1);
                rel.setRelColumnTh(columnTh);
            }
            rel.setRelType(preRel.getRelType());
            rel.setColumnValueType(preRel.getColumnValueType());
            rel.setColumnValueSt(preRel.getColumnValueSt());
            rel.setColumnValueNd(preRel.getColumnValueNd());
            rel.setColumnValueRd(preRel.getColumnValueRd());
            rel.setColumnValueTh(preRel.getColumnValueTh());
            rel.setColumnValueFth(preRel.getColumnValueFth());
            rel.setMajorLevel(preRel.getMajorLevel());
            rel.setCreateDate(DateUtils.getNowDate());
            rel.setUpdateDate(DateUtils.getNowDate());
            rel.setStatusDate(DateUtils.getNowDate());
            rel.setCreateStaff(BusiConstants.COMMON_STAFF_ID);
            preRels.add(rel);
        }

        preRels.forEach(e -> {
            System.out.println(e);
            verColuRelDao.insertVerifColumnRel(e);
        });
    }





    @Autowired
    private ISettleRatioDictService settleRatioDictService;
    @Autowired
    private IAttrValueSourceService attrValueSourceService;
    @Autowired
    private ISettleDictService settleDictService;

    @Test
    public void testGetCurrentSettleRatioDict() {
        Map<String, Object> param = new HashMap<>();
        param.put("statusCd", "1000");
        List<SettleRatioDict> currentSettleRatioDict = settleRatioDictService.getCurrentSettleRatioDict(param);
        System.out.println("----end-----");
        System.out.println(currentSettleRatioDict);
    }

    @Test
    public void testGetyiketianqi() {
        String city = "北京";
        Map<String, Object> getyiketianqi = attrValueSourceService.getyiketianqi(city);
        System.out.println("----end-----");
        System.out.println(getyiketianqi);
    }


    @Test
    public void testSettleScoreForDecimal() {
        Map<String, Object> param = new HashMap<>();
        param.put("DRGDiseaseWeight", new BigDecimal("0.6488"));
        param.put("itemAllFee", new BigDecimal("5150.3400"));
        param.put("payLevel", new BigDecimal("5004.6356"));
        param.put("settleRatio", new BigDecimal("1200"));
        param.put("differCoefficient", new BigDecimal("0"));
        param.put("DRGSettleWeight", new BigDecimal("0"));
        param.put("isDefault", "N");
        param.put("settleTypeCode", "high");
        param.put("settleCode", BusiConstants.SETTLE_CODE_DRGW);
        BigDecimal settleScore = settleDictService.getSettleFeeForDecimal(param);
        DecimalFormat df = new DecimalFormat("0.0000000000000000000000");
        System.out.println("----end-----");
        System.out.println(df.format(settleScore));
    }


    @Test
    public void testSettleScoreForDecimalNew() {
        Map<String, Object> param = new HashMap<>();
        param.put("DRGDiseaseWeight", new BigDecimal("0.6488"));
        param.put("itemAllFee", new BigDecimal("5150.3400"));
        param.put("payLevel", new BigDecimal("5004.6356"));
        param.put("settleRatio", new BigDecimal("7713.68"));
        param.put("differCoefficient", new BigDecimal("0"));
        param.put("DRGSettleWeight", new BigDecimal("0.6488"));
        param.put("isDefault", "N");
        param.put("settleTypeCode", "normal");
        param.put("settleCode", BusiConstants.SETTLE_CODE_DRGW);
        BigDecimal settleScore = settleDictService.getSettleFeeForDecimal(param);
        DecimalFormat df = new DecimalFormat("0.0000000000000000000000");
        System.out.println("----end-----");
        System.out.println(df.format(settleScore));
    }

    @Test
    public void testSettleScore() {
        Map<String, String> param = new HashMap<>();
        /**
        param.put("DRGDiseaseWeight", "0.6488") ;
        param.put("itemAllFee",  "5150.3400" );
        param.put("payLevel","5004.6356");
        param.put("settleRatio", "7713.68");
        param.put("differCoefficient", "0");
        param.put("DRGSettleWeight", "0.6488");
        param.put("isDefault", "N");
        param.put("settleTypeCode", "normal");
        param.put("settleCode", BusiConstants.SETTLE_CODE_DRGW);
         //
         param.put("DRGDiseaseWeight", "1.1886");
         param.put("isDefault", "N");
         param.put("settleTypeCode", "low");
         param.put("payLevel", "9168.4800");
         param.put("itemAllFee", "3087.6300");
         param.put("settleCode", "DRGWeight");
         param.put("settleRatio", "7713.68");
         param.put("DRGSettleWeight", "0");
         param.put("differCoefficient", "");
         */
        param.put("DRGDiseaseWeight", "1.0827");
        param.put("isDefault", "N");
        param.put("settleTypeCode", "high");
        param.put("payLevel", "8351.6013");
        param.put("itemAllFee", "25042.5100");
        param.put("settleCode", "DRGWeight");
        param.put("settleRatio", "7713.68");
        param.put("DRGSettleWeight", "0");
        param.put("differCoefficient", "");
        BigDecimal settleScore = settleDictService.getSettleFee(param);
        DecimalFormat df = new DecimalFormat("0.0000000000000000000000");
        System.out.println("----end-----");
        System.out.println(df.format(settleScore));
    }

    @Autowired
    private IMedicalHomePageService medicalHomePageService;

    @Test
    public void InsertVerifRule() {
        List<MedicalHomePage> homePages = medicalHomePageService.selectMedicalHomePageList(new MedicalHomePage());
//        for (MedicalHomePage medicalHomePage : homePages) {
//            verifRuleMultiService.saveVerifBatch(medicalHomePage.getMedicalHomePageId());
//        }

        Map<String, Object> stringObjectMap = verifRuleMultiService.saveVerifBatch(homePages.get(1).getMedicalHomePageId());
    }



    @Autowired
    private DrgController drgController;

    @Test
    public void IntoDRGGroup() throws Exception {
        long ls1 = System.currentTimeMillis();
        List a = new ArrayList<>();
        a.add("B90.902");
        List<String> b = new ArrayList<>();
        Data data = drgController.intoDrgGroupOld("S32.802", a, "", new ArrayList<>(), 1, 0, 68, 0, false);
        System.out.println(data);
        long ls2 = System.currentTimeMillis();
        System.out.println(ls2 - ls1);
        Data dataNew = drgController.intoDrgGroup("S32.802", a, "", new ArrayList<>(), 1, 0, 68, 0, false);
        System.out.println(data);
        long ls3 = System.currentTimeMillis();
        System.out.println(ls3 - ls2);
    }

    @Test
    public void IntoDRGGroup1() throws Exception {
        long ls1 = System.currentTimeMillis();
        String mainDiagCode = "S92.000";
        List<String> otherDiagCodes = new ArrayList<>();
        String mainOperCode = "79.3700x013";
        List<String> otherOperCodes = new ArrayList<>();
        int sex = 1;
        int newbornBirthWeight = 0;
        int ageLargeThanOneYear = 42;
        int ageLessThanOneYear = 0 ;
        boolean key = true;
        Data data = drgController.intoDrgGroupOld(mainDiagCode, otherDiagCodes, mainOperCode,otherOperCodes, sex, newbornBirthWeight, ageLargeThanOneYear, ageLessThanOneYear, key);
        System.out.println(data);
        long ls2 = System.currentTimeMillis();
        System.out.println(ls2 - ls1);
        Data dataNew = drgController.intoDrgGroup(mainDiagCode, otherDiagCodes, mainOperCode,otherOperCodes, sex, newbornBirthWeight, ageLargeThanOneYear, ageLessThanOneYear, key);
        System.out.println(dataNew);
        long ls3 = System.currentTimeMillis();
        System.out.println(ls3 - ls2);
    }

    @Autowired
    private IKc21Service kc21Service;

    @Autowired
    private IKc22Service kc22Service;

    @Autowired
    private IKc24Service kc24Service;
    @Test
    public void addQryKC() {
        Long id = 1L;
        Kc21 kc21 = kc21Service.selectKc21ByKc21Id(id);
        System.out.println(kc21);
        Kc22 kc22 = kc22Service.selectKc22ByKc22Id(id);
        System.out.println(kc22);
        Kc24 kc24 = kc24Service.selectKc24ByKc24Id(id);
        System.out.println(kc24);
    }

}