package com.org.dsmms.web.controller.common;

import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.zip.ZipOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.org.dsmms.common.core.domain.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import com.org.dsmms.common.config.DsmmsConfig;
import com.org.dsmms.common.config.ServerConfig;
import com.org.dsmms.common.constant.Constants;
import com.org.dsmms.common.core.domain.AjaxResult;
import com.org.dsmms.common.utils.StringUtils;
import com.org.dsmms.common.utils.file.FileUploadUtils;
import com.org.dsmms.common.utils.file.FileUtils;

/**
 * 通用请求处理
 *
 * @author Captain
 */
@Api(value = "文件处理接口", tags = {"文件处理接口"})
@Controller
@RequestMapping("/common")
public class CommonController {
    private static final Logger log = LoggerFactory.getLogger(CommonController.class);

    @Autowired
    private ServerConfig serverConfig;
    @Value("${dsmms.templatePath}")
    private String path;

    @Value("${dsmms.profile}")
    private String profile;
    private static final String FILE_DELIMETER = ",";

    /**
     * 通用下载请求
     *
     * @param fileName 文件名称
     * @param delete   是否删除
     */
    @ApiOperation("文件导出接口")
    @GetMapping("/download")
    public void fileDownload(String fileName, Boolean delete, HttpServletResponse response, HttpServletRequest request) {
        try {
            if (!FileUtils.checkAllowDownload(fileName)) {
                throw new Exception(StringUtils.format("文件名称({})非法，不允许下载。 ", fileName));
            }
            String realFileName = System.currentTimeMillis() + fileName.substring(fileName.indexOf("_") + 1);
            String filePath = DsmmsConfig.getDownloadPath() + fileName;

            response.setContentType(MediaType.APPLICATION_OCTET_STREAM_VALUE);
            FileUtils.setAttachmentResponseHeader(response, realFileName);
            FileUtils.writeBytes(filePath, response.getOutputStream());
            if (delete == null) {
                delete = true;
            }
            if (delete) {
                FileUtils.deleteFile(filePath);
            }
        } catch (Exception e) {
            log.error("下载文件失败", e);
        }
    }

    /**
     * 通用上传请求（单个）
     */
    @ApiOperation("文件上传接口")
    @PostMapping("/upload")
    @ResponseBody
    public R<String> uploadFile(MultipartFile file) throws Exception {
        try {
            // 上传文件路径
            String filePath = DsmmsConfig.getUploadPath();
            // 上传并返回新文件名称
            String fileName = FileUploadUtils.upload(filePath, file);
            String url = serverConfig.getUrl() + fileName;
//            AjaxResult ajax = AjaxResult.success();
            Map map = new HashMap();
            map.put("url", url);
            map.put("fileName", fileName);
            map.put("newFileName", FileUtils.getName(fileName));
            map.put("originalFilename", file.getOriginalFilename());
            //替换url
            if (StringUtils.isNotEmpty(url)) {
                String[] urlSplit = url.split("\\/");

                String urlNew = "";
                for (int i = 0; i < urlSplit.length; i++) {
                    if (i < 4) {
                        continue;
                    } else {
                        urlNew = urlNew + "/" + urlSplit[i];
                    }
                }
                url = profile + urlNew;
            }
            //url.replace("http://39.105.0.70:8088/profile","http://testcare.shuyizhiguan.com/api")
            return R.ok(url);
        } catch (Exception e) {
            return R.fail(e.getMessage());
        }
    }

    /**
     * 通用上传请求（多个）
     */
    @PostMapping("/uploads")
    @ResponseBody
    public AjaxResult uploadFiles(List<MultipartFile> files) throws Exception {
        try {
            // 上传文件路径
            String filePath = DsmmsConfig.getUploadPath();
            List<String> urls = new ArrayList<String>();
            List<String> fileNames = new ArrayList<String>();
            List<String> newFileNames = new ArrayList<String>();
            List<String> originalFilenames = new ArrayList<String>();
            for (MultipartFile file : files) {
                // 上传并返回新文件名称
                String fileName = FileUploadUtils.upload(filePath, file);
                String url = serverConfig.getUrl() + fileName;
                urls.add(url);
                fileNames.add(fileName);
                newFileNames.add(FileUtils.getName(fileName));
                originalFilenames.add(file.getOriginalFilename());
            }
            AjaxResult ajax = AjaxResult.success();
            ajax.put("urls", StringUtils.join(urls, FILE_DELIMETER));
            ajax.put("fileNames", StringUtils.join(fileNames, FILE_DELIMETER));
            ajax.put("newFileNames", StringUtils.join(newFileNames, FILE_DELIMETER));
            ajax.put("originalFilenames", StringUtils.join(originalFilenames, FILE_DELIMETER));
            return ajax;
        } catch (Exception e) {
            return AjaxResult.error(e.getMessage());
        }
    }

    /**
     * 本地资源通用下载
     */
    @ApiOperation("文件下载请求")
    @GetMapping("/download/resource")
    public void resourceDownload(@ApiParam("文件url路径") String resource, HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        try {
            if (!FileUtils.checkAllowDownload(resource)) {
                throw new Exception(StringUtils.format("资源文件({})非法，不允许下载。 ", resource));
            }
            // 本地资源路径
            String localPath = DsmmsConfig.getProfile();
            // 数据库资源地址
            String downloadPath = localPath + StringUtils.substringAfter(resource, Constants.RESOURCE_PREFIX);
            System.out.println(downloadPath);
            // 下载名称
            String downloadName = StringUtils.substringAfterLast(downloadPath, "/");
            response.setContentType(MediaType.APPLICATION_OCTET_STREAM_VALUE);
            FileUtils.setAttachmentResponseHeader(response, downloadName);
            FileUtils.writeBytes(downloadPath, response.getOutputStream());
        } catch (Exception e) {
            log.error("下载文件失败", e);
        }
    }

    //模板文件下载接口
    @ApiOperation("模板文件下载接口")
    @GetMapping("/template/download")
    public void templateFileDownload(String fileName, HttpServletResponse response, HttpServletRequest request) {
        try {
            if (!FileUtils.checkAllowDownload(fileName)) {
                throw new Exception(StringUtils.format("文件名称({})非法，不允许下载。 ", fileName));
            }
            String realFileName = fileName;
            String filePath = DsmmsConfig.getDownloadPath() + "template/" + fileName;
            response.setContentType(MediaType.APPLICATION_OCTET_STREAM_VALUE);
            FileUtils.setAttachmentResponseHeader(response, realFileName);
            FileUtils.writeBytes(filePath, response.getOutputStream());
        } catch (Exception e) {
            log.error("下载文件失败", e);
        }
    }

    //模板文件全部下载接口
//    @ApiOperation("模板文件全部下载")
    @GetMapping("/template/downloads2")
    public void templateFilesDownload(HttpServletResponse response, HttpServletRequest request) {
        try {
            File file = new File(path);
            String[] fileNames = file.list();
            File[] srcFiles = new File[fileNames.length];
            for (int i = 0; i < fileNames.length; i++) {
                srcFiles[i] = new File(path + fileNames[i]);
            }
            File zipFile = new File(path + "templateFile.zip");
            FileUtils.zipFiles(srcFiles, zipFile);
            String realFileName = "templateFiles";
            response.setContentType(MediaType.APPLICATION_OCTET_STREAM_VALUE);
            FileUtils.setAttachmentResponseHeader(response, realFileName);
            FileUtils.writeZIPBytes(path + "templateFile.zip", response.getOutputStream());
            FileUtils.deleteFile(path + "templateFile.zip");
        } catch (Exception e) {
            log.error("下载文件失败", e);
        }
    }

    //模板文件全部下载接口
//    @ApiOperation("模板文件全部下载")
    @GetMapping("/template/downloads")
    public void templateFilesDownload2(HttpServletResponse response, HttpServletRequest request) {
        //获取文件名称
        File file1 = new File(path);
        String[] fileNames = file1.list();
        //获取附件路径（数据库获取）
        List<String> filePathList = new ArrayList<>();
        for (int i = 0; i < fileNames.length; i++) {
            filePathList.add(path + fileNames[i]);
        }
        if (filePathList.size() == 1) {
            //只存在一个附件时直接下载对应附件
            File file = new File(filePathList.get(0));
            if (!file.exists()) {
                throw new RuntimeException("文件不存在");
            }
            //输出文件流
            try {
                FileUtils.writeFileToRes(response, file.getName(), file);
            } catch (IOException e) {
                log.error("文件输出错误");
            }
        } else if (filePathList.size() > 1) {
            //压缩包名称（会拼上当前时间）
            String zipFileName = "templateFiles" + "-" + new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()) + ".zip";
            try {
                //压缩文件
                File file = null;
                file = FileUtils.compressedFileToZip(filePathList, path, zipFileName);

                //输出文件流
                FileUtils.writeFileToRes(response, file.getName(), file);
            } catch (Exception e) {
                e.printStackTrace();
            }
            //删除压缩包
            FileUtils.deleteFile(path + zipFileName);
        }

    }
}
