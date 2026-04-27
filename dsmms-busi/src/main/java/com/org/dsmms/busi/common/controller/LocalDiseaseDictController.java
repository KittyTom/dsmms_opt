package com.org.dsmms.busi.common.controller;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.org.dsmms.busi.common.domain.LocalDiseaseDict;
import com.org.dsmms.busi.common.service.ILocalDiseaseDictService;
import com.org.dsmms.busi.common.vo.exc.LocalDiseaseDictExc;
import com.org.dsmms.common.core.domain.AjaxResult;
import com.org.dsmms.common.core.domain.R;
import com.org.dsmms.common.utils.file.FileUtils;
import com.org.dsmms.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * @author 不知名小卒
 * @create 2022-11-25 21:30
 * @Describe 当地分组字典接口
 */
@Api(value = "当地分组字典接口", tags = {"当地分组字典接口"})
@RestController
@RequestMapping("/LocalDiseaseDict")
public class LocalDiseaseDictController {
    @Autowired
    private ILocalDiseaseDictService localDiseaseDictService;


    @ApiOperation("当地分组字典查询接口(分页查询)")
    @GetMapping("/queryAll")
    public R<PageInfo<LocalDiseaseDictExc>> queryAllLocalDiseaseDict(@RequestParam(value = "yearVersion", required = false) String yearVersion,
                                                                     @RequestParam(value = "dipCode", required = false) String dipCode,
                                                                     @RequestParam(value = "settleCode", required = false) String settleCode,
                                                                     @RequestParam("pageSize") int pageSize,
                                                                     @RequestParam("pageIndex") int pageIndex) {
        PageHelper.startPage(pageIndex, pageSize);
        List<LocalDiseaseDict> localDiseaseDicts = localDiseaseDictService.selectLocalDiseaseDictListByCondition(yearVersion, dipCode, settleCode);
        List<LocalDiseaseDictExc> localDiseaseDictExcs = localDiseaseDictService.exceptRemark(localDiseaseDicts);
        PageInfo<LocalDiseaseDictExc> pageInfo = new PageInfo<LocalDiseaseDictExc>(localDiseaseDictExcs);
        PageInfo<LocalDiseaseDict> pageInfo1 = new PageInfo<>(localDiseaseDicts);
        pageInfo.setTotal(pageInfo1.getTotal());
        return R.ok(pageInfo);
    }

    @ApiOperation("当地分组字典查询接口(通过Id查询)")
    @GetMapping("/queryByLocalDictId")
    public R<LocalDiseaseDict> queryByLocalDictId(@RequestParam("localDiseaseDictId") Long localDiseaseDictId) {
        LocalDiseaseDict localDiseaseDict = localDiseaseDictService.selectLocalDiseaseDictByLocalDiseaseDictId(localDiseaseDictId);
        return R.ok(localDiseaseDict);
    }


    @ApiOperation("当地分组字典修改接口")
    @PutMapping("/updateLocalDiseaseDict")
    public R<String> queryByLocalDictId(@RequestBody LocalDiseaseDict localDiseaseDict) {
        localDiseaseDictService.updateLocalDiseaseDict(localDiseaseDict);
        return R.ok("修改本地字典成功");
    }

    @ApiOperation("导入分组字典接口")
    @PostMapping("/excel/upload")
    public R<String> uploadLocalDiseaseDict(@RequestParam("url") String url) {
        localDiseaseDictService.uploadLocalDiseaseDict(url);
        return R.ok("文件导入成功");
    }

    @ApiOperation("导入分组字典接口_新")
    @PostMapping("/excel/uploadNew")
    public R<String> uploadLocalDiseaseDict(@RequestParam("file")MultipartFile file) {
        localDiseaseDictService.uploadLocalDiseaseDict2(file);
        return R.ok("文件导入成功");
    }

    @ApiOperation("excel文件导出接口")
    @PostMapping("/excel/downloadExcel")
    public AjaxResult downloadExcel(@ApiParam("传入数据") @RequestBody List<LocalDiseaseDict> localDiseaseDicts) {
        ExcelUtil<LocalDiseaseDict> util = new ExcelUtil<LocalDiseaseDict>(LocalDiseaseDict.class);
        return util.exportExcel(localDiseaseDicts, "当地分组字典数据");
    }
}
