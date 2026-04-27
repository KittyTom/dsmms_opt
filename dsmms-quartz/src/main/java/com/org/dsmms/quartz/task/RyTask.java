package com.org.dsmms.quartz.task;

import com.org.dsmms.busi.common.service.ISysJobBusiService;
import com.org.dsmms.busi.utils.ExcelUtils;
import com.org.dsmms.common.utils.http.HttpUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import com.org.dsmms.common.utils.StringUtils;

import java.io.File;

/**
 * 定时任务调度测试
 *
 * @author ruoyi
 */
@Component("ryTask")
public class RyTask {
    @Value("${dsmms.profile}")
    private String profile;
    @Value("${quartz.task}")
    private String taskFlag;

    @Autowired
    private ISysJobBusiService jobBusiService;

    public void ryMultipleParams(String s, Boolean b, Long l, Double d, Integer i) {
        System.out.println(StringUtils.format("执行多参方法： 字符串类型{}，布尔类型{}，长整型{}，浮点型{}，整形{}", s, b, l, d, i));
    }

    public void ryParams(String params) {
        System.out.println("执行有参方法：" + params);
    }

    public void ryNoParams() {
        System.out.println("执行无参方法");
    }

    public void ryTest() {
        if ("true".equals(taskFlag)) {
            jobBusiService.saveMultiTaskForDispatch();
        }
        System.out.println("执行定时任务方法");
    }

    public void getTimeTask() {
        if ("true".equals(taskFlag)) {
           // jobBusiService.saveMultiTaskForDispatch();
            String s = HttpUtils.sendGet("http://localhost:8088/querzController/querzTask");
        }
        System.out.println("执行定时任务方法");
    }

    public void deleteFolder() {
        String path = "/upload";
        path = profile + path;
        File file = new File(path);
        if (file.exists()) { //文件或文件夹是否存在
            if (file.isDirectory()) { //判断是不是目录
                ExcelUtils.info(file);
            }
        }
        String pathDownload = "/download";
        pathDownload = profile + pathDownload;
        File fileDownload = new File(pathDownload);
        if (fileDownload.exists()) { //文件或文件夹是否存在
            if (fileDownload.isDirectory()) { //判断是不是目录
                ExcelUtils.info(fileDownload);
            }
        }
    }
}
