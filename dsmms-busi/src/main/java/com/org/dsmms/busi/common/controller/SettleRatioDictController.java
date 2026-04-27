package com.org.dsmms.busi.common.controller;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.org.dsmms.busi.common.domain.SettleRatioDict;
import com.org.dsmms.busi.common.service.ISettleRatioDictService;
import com.org.dsmms.busi.common.vo.exc.SettleRatioDictExc;
import com.org.dsmms.common.core.domain.R;
import com.org.dsmms.common.utils.StringUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author 不知名小卒
 * @create 2022-11-26 9:50
 * @Describe 结算点值费率接口
 */
@Api(value = "结算点值费率接口", tags = {"结算点值费率接口"})
@RestController
@RequestMapping("/SettleRatioDict")
public class SettleRatioDictController {
    @Autowired
    private ISettleRatioDictService settleRatioDictService;
    @Value("${dsmms.profile}")
    private String profile;

    @ApiOperation("结算点值费率查询(分页查询)")
    @GetMapping("/queryAll")
    public R<PageInfo<SettleRatioDict>> queryAllInsuranceType(@RequestParam("pageSize") int pageSize,
                                                              @RequestParam("pageIndex") int pageIndex,
                                                              @RequestParam(value = "settleRatioYear", required = false) String settleRatioYear,
                                                              @RequestParam(value = "settleCode", required = false) String settleCode,
                                                              @RequestParam(value = "fundTypeCode", required = false) String fundTypeCode
    ) {
        SettleRatioDict settleRatioDict = new SettleRatioDict();
        if (StringUtils.isNotEmpty(settleRatioYear)) {
            settleRatioDict.setSettleRatioYear(settleRatioYear);
        }
        if (StringUtils.isNotEmpty(settleCode)) {
            settleRatioDict.setSettleCode(settleCode);
        }
        if (StringUtils.isNotEmpty(fundTypeCode)) {
            settleRatioDict.setFundTypeCode(fundTypeCode);
        }
        PageHelper.startPage(pageIndex, pageSize);
        List<SettleRatioDict> settleRatioDicts = settleRatioDictService.selectSettleRatioDictList(settleRatioDict);
//        List<SettleRatioDictExc> settleRatioDictExcs = settleRatioDictService.expectRemark(settleRatioDicts);
//        PageInfo<SettleRatioDictExc> pageInfo1 = new PageInfo<SettleRatioDictExc>(settleRatioDictExcs);
        PageInfo<SettleRatioDict> pageInfo = new PageInfo<>(settleRatioDicts);
        pageInfo.setTotal(pageInfo.getTotal());
        return R.ok(pageInfo);
    }

    @ApiOperation("查询点值费率所有年份")
    @GetMapping("/selectAllYear")
    public R<List<String>> selectAllYear() {
        List<String> years = settleRatioDictService.selectAllYear();
        return R.ok(years);
    }


    @ApiOperation("新建结算点值费率接口")
    @PostMapping("/addSettleRatioDict")
    public R<String> addSettleRatioDict(@RequestBody SettleRatioDict settleRatioDict) {
        settleRatioDictService.insertSettleRatioDict(settleRatioDict);
        return R.ok("新建结算点值费率成功");
    }

    @ApiOperation("删除结算点值费率接口")
    @DeleteMapping("/deleteSettleRatioDict")
    public R<String> deleteInsuranceType(@RequestParam("settleRatioDictId") Long settleRatioDictId) {
        settleRatioDictService.deleteSettleRatioDictBySettleRatioDictId(settleRatioDictId);
        return R.ok("删除结算点值费率成功");
    }

    @ApiOperation("批量删除结算点值费率接口")
    @DeleteMapping("/deleteSettleRatioDicts")
    public R<String> deleteInsuranceTypes(@RequestParam("settleRatioDictIds") String settleRatioDictIds) {
        settleRatioDictService.deleteSettleRatioDictBySettleRatioDictIds(settleRatioDictIds);
        return R.ok("批量删除结算点值费率成功");
    }

    @ApiOperation("修改结算点值费率接口")
    @PutMapping("/updateSettleRatioDict")
    public R<String> updateInsuranceType(@RequestBody SettleRatioDict settleRatioDict) {
        settleRatioDictService.updateSettleRatioDict(settleRatioDict);
        return R.ok("修改删除结算点值费率方式成功");
    }

    @ApiOperation("通过SettleRatioDictId查找SettleRatioDictId")
    @GetMapping("/queryBySettleRatioDictId")
    public R<SettleRatioDict> queryByInsuranceTypeDictId(@RequestParam("settleRatioDictId") Long settleRatioDictId) {
        SettleRatioDict settleRatioDict = settleRatioDictService.selectSettleRatioDictBySettleRatioDictId(settleRatioDictId);
        return R.ok(settleRatioDict);
    }

    @ApiOperation("excel文件导入接口")
    @PostMapping("/excel/readSettleRatioDict")
    public R<String> readInsuranceTypeDict(@ApiParam("文件地址") @RequestParam("url") String url) {
        settleRatioDictService.readExcel(url, profile);
        return R.ok("文件导入成功");
    }

    @ApiOperation("excel文件导入接口_新")
    @PostMapping("/excel/readSettleRatioDictNew")
    public R<String> readInsuranceTypeDict2(@RequestParam("file")MultipartFile file) {
        settleRatioDictService.readExcel2(file);
        return R.ok("文件导入成功");
    }
    @ApiOperation("查询当前点值费率接口")
    @GetMapping("/queryCurrentSettleRatioDict")
    public R<PageInfo<SettleRatioDict>> queryCurrentSettleRatioDict() {
        Map<String, Object> param = new HashMap<>();
        param.put("statusCd", "1000");
        List<SettleRatioDict> settleRatioDicts = settleRatioDictService.getCurrentSettleRatioDict(param);
        PageInfo<SettleRatioDict> pageInfo = new PageInfo<>(settleRatioDicts);
        return R.ok(pageInfo);
    }
}
