package com.org.dsmms.busi.common.controller;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.org.dsmms.busi.common.domain.InsuranceTypeDict;
import com.org.dsmms.busi.common.service.IInsuranceTypeDictService;
import com.org.dsmms.busi.common.vo.exc.InsuranceTypeDictExc;
import com.org.dsmms.common.core.domain.R;
import com.org.dsmms.common.utils.file.FileUtils;
import com.org.dsmms.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * @author 不知名小卒
 * @create 2022-11-25 14:24
 * @Describe 险种/付费方式接口
 */
@Api(value = "险种/付费方式接口", tags = {"险种/付费方式接口"})
@RestController
@RequestMapping("/InsuranceTypeDict")
public class InsuranceTypeDictController {
    @Autowired
    private IInsuranceTypeDictService insuranceTypeDictService;


    @ApiOperation("险种/付费方式查询(分页查询)")
    @GetMapping("/queryAll")
    public R<PageInfo<InsuranceTypeDictExc>> queryAllInsuranceType(@RequestParam("pageSize") int pageSize, @RequestParam("pageIndex") int pageIndex) {
        PageHelper.startPage(pageIndex, pageSize);
        List<InsuranceTypeDict> insuranceTypeDicts = insuranceTypeDictService.selectInsuranceTypeDictList(new InsuranceTypeDict());
        List<InsuranceTypeDictExc> insuranceTypeDictExcs = insuranceTypeDictService.expectRemark(insuranceTypeDicts);
        PageInfo<InsuranceTypeDictExc> pageInfo = new PageInfo<InsuranceTypeDictExc>(insuranceTypeDictExcs);
        PageInfo<InsuranceTypeDict> pageInfo2 = new PageInfo<InsuranceTypeDict>(insuranceTypeDicts);
        pageInfo.setTotal(pageInfo2.getTotal());
        return R.ok(pageInfo);
    }

    @ApiOperation("新建险种/付费方式接口")
    @PostMapping("/addInsuranceType")
    public R<String> addInsuranceType(@RequestBody InsuranceTypeDict insuranceTypeDict) {
        insuranceTypeDictService.insertInsuranceTypeDict(insuranceTypeDict);
        return R.ok("新建险种/付费方式成功");
    }

    @ApiOperation("删除险种/付费方式接口")
    @DeleteMapping("/deleteInsuranceType")
    public R<String> deleteInsuranceType(@RequestParam("insuranceTypeDictId") Long insuranceTypeDictId) {
        insuranceTypeDictService.deleteInsuranceTypeDictByInsuranceTypeDictId(insuranceTypeDictId);
        return R.ok("删除险种/付费方式成功");
    }

    @ApiOperation("批量删除险种/付费方式接口")
    @DeleteMapping("/deleteInsuranceTypes")
    public R<String> deleteInsuranceTypes(@RequestParam("insuranceTypeDictIds") String insuranceTypeDictIds) {
        insuranceTypeDictService.deleteInsuranceTypeDictByInsuranceTypeDictIds(insuranceTypeDictIds);
        return R.ok("批量删除险种/付费方式成功");
    }

    @ApiOperation("修改险种/付费方式接口")
    @PutMapping("/updateInsuranceType")
    public R<String> updateInsuranceType(@RequestBody InsuranceTypeDict insuranceTypeDict) {
        insuranceTypeDictService.updateInsuranceTypeDict(insuranceTypeDict);
        return R.ok("修改险种/付费方式成功");
    }

    @ApiOperation("通过insuranceTypeDictId查找insuranceTypeDict")
    @GetMapping("/queryByInsuranceTypeDictId")
    public R<InsuranceTypeDict> queryByInsuranceTypeDictId(@RequestParam("insuranceTypeDictId") Long insuranceTypeDictId) {
        InsuranceTypeDict insuranceTypeDict = insuranceTypeDictService.selectInsuranceTypeDictByInsuranceTypeDictId(insuranceTypeDictId);
        if (ObjectUtils.isEmpty(insuranceTypeDict)) {
            return R.fail("未找到该数据");
        }
        return R.ok(insuranceTypeDict);
    }

    @ApiOperation("excel文件读取接口")
    @PostMapping("/excel/readInsuranceTypeDict")
    public R<String> readInsuranceTypeDict(@ApiParam("文件地址") @RequestParam("url") String url) {
        insuranceTypeDictService.uploadInsuranceTypeDict(url);
        return R.ok("文件导入成功");
    }

    @ApiOperation("excel文件读取接口")
    @PostMapping("/excel/readInsuranceTypeDictNew")
    public R<String> readInsuranceTypeDict2(@RequestParam("file")MultipartFile file) {
        insuranceTypeDictService.uploadInsuranceTypeDict2(file);
        return R.ok("文件导入成功");
    }

    @ApiOperation("通过rangeType查找insuranceTypeDict列表")
    @RequestMapping("/queryInsuranceTypeDictListByType")
    public R<List<InsuranceTypeDict>> queryInsuranceTypeDictListByType(@RequestParam("rangeType") String rangeType) {
        List<InsuranceTypeDict> insurDicts = insuranceTypeDictService.getInsuranceTypeDictListByType(rangeType);
        if (ObjectUtils.isEmpty(insurDicts)) {
            return R.fail("未找到该数据");
        }
        return R.ok(insurDicts);
    }

}
