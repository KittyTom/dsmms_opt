package com.org.dsmms.busi.common.controller;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.org.dsmms.busi.common.domain.GroupActualDisease;
import com.org.dsmms.busi.common.domain.GrouperCalcInfoVo;
import com.org.dsmms.busi.common.service.IGroupActualDiseaseService;
import com.org.dsmms.busi.common.service.IGrouperCalcInfoService;
import com.org.dsmms.busi.common.vo.exc.GrouperCalcInfoExcVo;
import com.org.dsmms.busi.common.vo.exc.GrouperDictExcVo;
import com.org.dsmms.busi.utils.PageUtils;
import com.org.dsmms.common.core.domain.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * @author 不知名小卒
 * @create 2022-11-26 15:17
 * @Describe 分组类型配置接口
 */
@Api(value = "分组类型配置接口", tags = {"分组类型配置接口"})
@RestController
@RequestMapping("/GrouperCalcInfo")
public class GrouperCalcInfoController {
    @Autowired
    private IGrouperCalcInfoService grouperCalcInfoService;
    @Autowired
    private IGroupActualDiseaseService groupActualDiseaseService;


    @ApiOperation("通过结算方式code查询分组类型配置")
    @GetMapping("/queryByGroupId")
    public R<GrouperCalcInfoExcVo> queryByGroupId(@RequestParam("settleCode") String settleDictCode) {
        GrouperCalcInfoVo grouperCalcInfoVo = grouperCalcInfoService.selectGrouperCalcInfoListBySettleDictCode(settleDictCode);
        GrouperCalcInfoExcVo grouperCalcInfoExcVo = grouperCalcInfoService.exceptRemark(grouperCalcInfoVo);
        return R.ok(grouperCalcInfoExcVo);
    }

    @ApiOperation("修改分组类型配置")
    @PutMapping("/updateGrouperCalcInfo")
    public R<String> addGroup(@RequestBody GrouperCalcInfoVo grouperCalcInfoVo) {
        grouperCalcInfoService.updateGrouperCalcInfoByGrouperCalcInfoVo(grouperCalcInfoVo);
        return R.ok("修改分组类型配置成功");
    }

    @ApiOperation("据实支付病种导入接口")
    @PostMapping("/excel/upload")
    public R<String> upload(@RequestParam("url") String url) {
        grouperCalcInfoService.uploadGrouperCalcInfos(url);
        return R.ok("文件导入成功");
    }

    @ApiOperation("据实支付病种导入接口——新")
    @PostMapping("/excel/uploadNew")
    public R<String> upload2(@RequestParam("file")MultipartFile file) {
        grouperCalcInfoService.uploadGrouperCalcInfos2(file);
        return R.ok("文件导入成功");
    }
    @ApiOperation("据实支付查询列表")
    @GetMapping("/queryActualDisease")
    public R<PageInfo<GroupActualDisease>> queryActualDisease(@RequestParam("settleCode") String settleDictCode, @RequestParam("pageIndex") Integer pageIndex, @RequestParam("pageSize") Integer pageSize) {
        GroupActualDisease queryActualDisease = new GroupActualDisease();
        queryActualDisease.setSettleCode(settleDictCode);
        PageHelper.startPage(pageIndex, pageSize);
        List<GroupActualDisease> groupActualDiseases = groupActualDiseaseService.selectGroupActualDiseaseList(queryActualDisease);
        PageInfo<GroupActualDisease> pageInfo = new PageInfo<>(groupActualDiseases);
        return R.ok(pageInfo);
    }

    @ApiOperation("删除据实支付查询病种")
    @GetMapping("/deleteActualDiseaseById")
    public R<String> queryActualDisease(@RequestParam("groupActualDiseaseId") Long groupActualDiseaseId) {
        groupActualDiseaseService.deleteGroupActualDiseaseByGroupActualDiseaseId(groupActualDiseaseId);
        return R.ok("删除成功");
    }

    @ApiOperation("删除全部据实支付查询病种")
    @GetMapping("/deleteActualDiseaseBySettleCode")
    public R<String> deleteActualDiseaseBySettleCode(@RequestParam("settleCode") String settleCode) {
        groupActualDiseaseService.deleteGroupActualDiseaseBySettleCode(settleCode);
        return R.ok("删除成功");
    }
}
