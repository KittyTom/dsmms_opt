package com.org.dsmms.busi.utils;

import com.org.dsmms.common.config.DsmmsConfig;
import com.org.dsmms.common.core.domain.AjaxResult;
import com.org.dsmms.common.utils.file.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.formula.functions.T;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.springframework.http.MediaType;

import javax.servlet.http.HttpServletResponse;

import java.io.File;
import java.io.OutputStream;
import java.util.List;

import static com.org.dsmms.common.config.datasource.DynamicDataSourceContextHolder.log;

/**
 * @author 不知名小卒
 * @create 2023-04-14 14:49
 * @Describe
 */
public class ExcelUtils {
    public static void downloadExcel(AjaxResult result, HttpServletResponse response, Boolean delete) {
        String fileName = (String) result.get("msg");
        String realFileName = System.currentTimeMillis() + fileName.substring(fileName.indexOf("_") + 1);
        String filePath = DsmmsConfig.getDownloadPath() + fileName;
        try {
            response.setContentType(MediaType.APPLICATION_OCTET_STREAM_VALUE);
            FileUtils.setAttachmentResponseHeader(response, realFileName);
            FileUtils.writeBytes(filePath, response.getOutputStream());
            if (delete == null) {
                delete = true;
            }
            if (delete) {
                FileUtils.deleteFile(filePath);
            }
        } catch (
                Exception e) {
            log.error("下载文件失败", e);
        }
    }

    /**
     * 判断该行是否为空
     *
     * @param row 行对象
     * @return
     */
    public static boolean isEmptyRow(Row row) {
        //行不存在
        if (row == null) {
            return true;
        }
        //第一个列位置
        int firstCellNum = row.getFirstCellNum();
        //最后一列位置
        int lastCellNum = row.getLastCellNum();
        //空列数量
        int nullCellNum = 0;
        for (int c = firstCellNum; c < lastCellNum; c++) {
            Cell cell = row.getCell(c);
            if (null == cell || CellType.BLANK == cell.getCellType()) {
                nullCellNum++;
                continue;
            }
            cell.setCellType(CellType.STRING);
            String cellValue = cell.getStringCellValue().trim();
            if (StringUtils.isEmpty(cellValue)) {
                nullCellNum++;
            }
        }
        //所有列都为空
        if (nullCellNum == (lastCellNum - firstCellNum)) {
            return true;
        }
        return false;
    }


    public static void info(File file) {
        //得到文件里面全部的文件及文件夹
        File[] files = file.listFiles();

        //遍历files里面的全部文件及文件夹
        for (File f : files) {
            //得到绝对路径下的文件及文件夹
            File absFile = f.getAbsoluteFile();

            long currTime = System.currentTimeMillis(); //当前时间

            long lastTime = absFile.lastModified(); //文件被最后一次修改的时间

            //时间差

            long diffen = currTime - lastTime;

            String name = file.getName();
            if (!"template".equals(name)) {
                if (diffen > 1000 * 60 * 5) {
                    boolean delete1 = absFile.delete();
                }
                if (absFile.isDirectory()) {
                    info(absFile);
                    boolean delete2 = absFile.delete();
                }
            }
        }
    }

    public static void Deletefiles(File srcFolder) {
        //计算时间
        long day = 7;

        long hour = 24;

        long minute = 60;

        long second = 60;

        long mmcond = 1000;

        long currTime = System.currentTimeMillis(); //当前时间

        // 定义指定天数删除时间
        long thDay = day * hour * minute * second * mmcond;
        // TODO Auto-generated method stub
        File[] fileArrayFiles = srcFolder.listFiles();
        if (fileArrayFiles != null) {
            for (File file : fileArrayFiles) {
                long lastTime = file.lastModified(); //文件被最后一次修改的时间
                //时间差
                long diffen = currTime - lastTime;
                if (diffen > thDay) {
                    file.delete();
                    if (file.isDirectory()) {
                        Deletefiles(file);
                    } else if (file.getName().equals("upload")) {

                    } else {
                        System.out.println(file.getName() + ":" + file.delete());
                    }
                }
            }
        }
        System.out.println(srcFolder.getName() + ":" + srcFolder.delete());
    }


}
