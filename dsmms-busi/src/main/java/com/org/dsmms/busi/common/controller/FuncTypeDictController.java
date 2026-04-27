package com.org.dsmms.busi.common.controller;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.org.dsmms.busi.common.domain.FuncTypeDict;
import com.org.dsmms.busi.common.domain.FuncTypeDictVo;
import com.org.dsmms.busi.common.service.IFuncTypeDictService;
import com.org.dsmms.busi.common.service.IFundInsuranceRelService;
import com.org.dsmms.busi.common.service.IInsuranceTypeDictService;
import com.org.dsmms.busi.common.vo.exc.FuncTypeDictExc;
import com.org.dsmms.busi.common.vo.exc.FuncTypeDictExcVo;
import com.org.dsmms.busi.utils.PageUtils;
import com.org.dsmms.common.core.domain.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * @author 不知名小卒
 * @create 2022-11-25 15:30
 * @Describe 基金类型配置
 */
@Api(value = "基金类型配置接口", tags = {"基金类型配置接口"})
@RestController
@RequestMapping("/FuncTypeDict")
public class FuncTypeDictController {
    @Autowired
    private IFuncTypeDictService funcTypeDictService;
    @Autowired
    private IFundInsuranceRelService fundInsuranceRelService;
    @Autowired
    IInsuranceTypeDictService insuranceTypeDictService;

    @ApiOperation("查询基金类型配置(分页查询)")
    @GetMapping("/queryAll")
    public R<PageInfo<FuncTypeDictExcVo>> queryAll(@RequestParam("pageSize") int pageSize, @RequestParam("pageIndex") int pageIndex) {
        List<FuncTypeDictVo> funcTypeDictVos = funcTypeDictService.selectFuncTypeDictList(new FuncTypeDict());
        List<FuncTypeDictExcVo> funcTypeDictExcVos = funcTypeDictService.exceptRemark(funcTypeDictVos);
        PageInfo<FuncTypeDictExcVo> pageInfo = PageUtils.commonDealPage(pageIndex, pageSize, funcTypeDictExcVos);
        // pageInfo.setTotal(pageInfo1.getTotal());
        return R.ok(pageInfo);
    }

    @ApiOperation("删除基金类型接口")
    @DeleteMapping("/deleteFuncTypeDictById")
    public R<String> deleteFuncTypeDictById(@RequestParam("funcTypeDictId") Long funcTypeDictId) {
        funcTypeDictService.deleteFuncTypeDictByFuncTypeDictId(funcTypeDictId);
        return R.ok("删除基金类型成功");
    }

    @ApiOperation("批量删除基金类型接口")
    @DeleteMapping("/deleteFuncTypeDictByIds")
    public R<String> deleteFuncTypeDictByIds(@RequestParam("funcTypeDictIds") String funcTypeDictIdsStr) {
        funcTypeDictService.deleteFuncTypeDictByFuncTypeDictIds(funcTypeDictIdsStr);
        return R.ok("批量删除基金类型成功");
    }

    @ApiOperation("添加基金类型接口")
    @PostMapping("/addFuncTypeDict")
    public R<String> addFuncTypeDict(@RequestBody FuncTypeDictExcVo funcTypeDictExcVo) {
        funcTypeDictService.insertFuncTypeDict(funcTypeDictExcVo);
        return R.ok("添加基金类型成功");
    }

    @ApiOperation("修改基金类型接口")
    @PutMapping("/updateFuncTypeDict")
    public R<String> UpdateFuncTypeDict(@RequestBody FuncTypeDictExcVo funcTypeDictExcVo) {
        funcTypeDictService.updateFuncTypeDict(funcTypeDictExcVo);
        return R.ok("修改基金类型成功");
    }

    @ApiOperation("通过id查询基金类型配置")
    @GetMapping("/queryFuncTypeDictById")
    public R<FuncTypeDictVo> queryFuncTypeDictById(@RequestParam("FuncTypeDictId") Long funcTypeDictId) {
        FuncTypeDictVo funcTypeDictVo = funcTypeDictService.selectFuncTypeDictById(funcTypeDictId);
        return R.ok(funcTypeDictVo);
    }

    @ApiOperation("获取基金类型代码")
    @RequestMapping("/queryFundTypeCode")
    public R<FuncTypeDict> queryFundTypeCode(@RequestParam("funcTypeName") String funcTypeName) {
        FuncTypeDict funcTypeDict = funcTypeDictService.getFundTypeCode(funcTypeName);
        return R.ok(funcTypeDict);
    }

    @ApiOperation("修改基金状态")
    @PutMapping("/updateFuncTypeStatus")
    public R<String> updateFuncTypeStatus(@RequestParam("funcTypeId") Long funcTypeId, @RequestParam("status") Integer status) {
        funcTypeDictService.updateFuncTypeStatus(funcTypeId, status);
        return R.ok("修改基金类型成功");
    }

    @ApiOperation("点值费率部分使用查询基金")
    @GetMapping("/querySettleRatioUse")
    public R<List<Map<String, String>>> queryAll() {
        List<FuncTypeDictVo> funcTypeDictVos = funcTypeDictService.selectFuncTypeDictList(new FuncTypeDict());
        List<Map<String, String>> result = funcTypeDictService.tranSettleRatioNeed(funcTypeDictVos);
        return R.ok(result);
    }
}
