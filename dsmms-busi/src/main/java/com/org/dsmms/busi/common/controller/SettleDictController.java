package com.org.dsmms.busi.common.controller;

import com.org.dsmms.busi.common.domain.GrouperDict;
import com.org.dsmms.busi.common.domain.SettleDict;
import com.org.dsmms.busi.common.domain.SettleGrouperRel;
import com.org.dsmms.busi.common.service.IGrouperDictService;
import com.org.dsmms.busi.common.service.ISettleDictService;
import com.org.dsmms.busi.common.service.ISettleGrouperRelService;
import com.org.dsmms.busi.common.vo.exc.SettleDictExc;
import com.org.dsmms.common.core.domain.R;
import com.org.dsmms.common.utils.StringUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @author 不知名小卒
 * @create 2022-11-25 21:10
 * @Describe 结算方式接口
 */
@Api(value = "结算方式接口", tags = {"结算方式接口"})
@RestController
@RequestMapping("/SettleDict")
public class SettleDictController {
    @Autowired
    private ISettleDictService settleDictService;
    @Autowired
    private ISettleGrouperRelService settleGrouperRelService;
    @Autowired
    private IGrouperDictService grouperDictService;

    @ApiOperation("查找所有的结算方式")
    @GetMapping("/queryAll")
    public R<List<SettleDictExc>> queryAll(@RequestParam(value = "settleCode", required = false) String settleCode) {

        SettleDict settleDict = new SettleDict();
        if (StringUtils.isNotEmpty(settleCode)) {
            settleDict.setSettleCode(settleCode);
        }
        List<SettleDict> settleDicts = settleDictService.selectSettleDictList(settleDict);
        List<SettleDictExc> settleDictExcs = settleDictService.expectRemark(settleDicts);
        return R.ok(settleDictExcs);
    }

    @ApiOperation("通过结算方式查找所有的分组器")
    @GetMapping("/queryBySettleDictId")
    public R<List<GrouperDict>> queryBySettleDictId(@RequestParam("settleDictId") Long settleDictId) {
        List<SettleGrouperRel> settleGrouperRels = settleGrouperRelService.selectSettleGrouperRelList(new SettleGrouperRel(settleDictId));
        List<GrouperDict> grouperDicts = settleGrouperRels.stream().map((settleGrouperRel) -> {
            return grouperDictService.selectGrouperDictByGrouperDictId(settleGrouperRel.getGrouperDictId());
        }).collect(Collectors.toList());
        return R.ok(grouperDicts);
    }

    @ApiOperation("修改结算方式")
    @PutMapping("/updateSettleDict")
    public R<String> updateSettleDict(@RequestBody SettleDict settleDict) {
        settleDictService.updateSettleDict(settleDict);
        return R.ok("修改结算方式成功");
    }

    @ApiOperation("通过SettleDictId查询SettleDict")
    @GetMapping("/querySettleDictById")
    public R<SettleDict> querySettleDictById(@RequestParam("settleDictId") Long settleDictId) {
        SettleDict settleDict = settleDictService.selectSettleDictBySettleDictId(settleDictId);
        return R.ok(settleDict);
    }

    @ApiOperation("修改结算方式状态")
    @PutMapping("/updateSettleStatus")
    public R<String> updateSettleStatus(@RequestParam("settleDictId") Long settleDictId, @RequestParam("status") Integer status) {
        settleDictService.updateSettleStatus(settleDictId, status);
        return R.ok("修改状态成功");
    }
}
