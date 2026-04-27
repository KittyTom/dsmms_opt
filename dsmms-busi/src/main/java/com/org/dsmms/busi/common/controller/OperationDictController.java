package com.org.dsmms.busi.common.controller;

import com.org.dsmms.busi.common.domain.OperationDict;
import com.org.dsmms.busi.common.service.IOperationDictService;
import com.org.dsmms.busi.common.vo.exc.OperationDictExc;
import com.org.dsmms.common.core.domain.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author 不知名小卒
 * @create 2022-11-19 21:00
 * @Describe 手术编码对照
 */
@Api(value = "手术编码对照接口", tags = {"手术编码对照"})
@RestController
@RequestMapping("/OperationDict")
public class OperationDictController {
    @Autowired
    private IOperationDictService operationDictService;

    @ApiOperation("手术编码对照查询接口")
    @GetMapping("/query")
    public R<List<OperationDictExc>> queryByCodeAndName(@RequestParam(value = "operationCode", required = false) String code, @RequestParam(value = "operationName", required = false) String name) {
        List<OperationDict> operationDictList = operationDictService.queryByCodeAndName(code);
        List<OperationDictExc> operationDictExcs = operationDictService.expectRemark(operationDictList);
        return R.ok(operationDictExcs);
    }
}
