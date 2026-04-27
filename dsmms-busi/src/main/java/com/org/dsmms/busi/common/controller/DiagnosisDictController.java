package com.org.dsmms.busi.common.controller;

import com.org.dsmms.busi.common.domain.DiagnosisDict;
import com.org.dsmms.busi.common.domain.OperationDict;
import com.org.dsmms.busi.common.service.IDiagnosisDictRelService;
import com.org.dsmms.busi.common.service.IDiagnosisDictService;
import com.org.dsmms.busi.common.service.IOperationDictRelService;
import com.org.dsmms.busi.common.service.IOperationDictService;
import com.org.dsmms.busi.common.vo.exc.DiagnosisDictExc;
import com.org.dsmms.busi.common.vo.exc.OperationDictExc;
import com.org.dsmms.common.core.domain.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author 不知名小卒
 * @create 2022-11-19 20:59
 * @Describe 操作编码对照
 */
@Api(value = "操作编码对照接口", tags = {"操作编码对照接口"})
@RestController
@RequestMapping("/DiagnosisDict")
public class DiagnosisDictController {
    @Autowired
    private IDiagnosisDictService diagnosisDictService;
    @Autowired
    private IDiagnosisDictRelService diagnosisDictRelService;
    @Autowired
    private IOperationDictService operationDictService;
    @Autowired
    private IOperationDictRelService operationDictRelService;

    @ApiOperation("操作编码对照查询接口")
    @GetMapping("/query")
    public R<List<DiagnosisDictExc>> queryByCodeAndName(@RequestParam(value = "diagCode", required = false) String diagCode, @RequestParam(value = "diagName", required = false) String diagName) {
        List<DiagnosisDict> diagnosisDicts = diagnosisDictService.queryByCodeAndName(diagCode);
        List<DiagnosisDictExc> diagnosisDictExcs = diagnosisDictService.exceptRemark(diagnosisDicts);
        return R.ok(diagnosisDictExcs);
    }

    @ApiOperation("对照字典使用查询接口")
    @GetMapping("/queryDiffDicts")
    public R<Map<String, Object>> queryDiffDicts(@RequestParam(value = "diagCodes", required = false) String diagCodes,
                                                 @RequestParam(value = "operCodes", required = false) String operCodes) {
        List<DiagnosisDict> diagnosisDicts = diagnosisDictRelService.queryByCodeAndName(diagCodes, "All");
        List<DiagnosisDictExc> diagnosisDictExcs = diagnosisDictService.exceptRemark(diagnosisDicts);
        List<OperationDict> operationDictList = operationDictRelService.queryByCodeAndName(operCodes, "All");
        List<OperationDictExc> operationDictExcs = operationDictService.expectRemark(operationDictList);
        HashMap<String, Object> result = new HashMap<>();
        result.put("diag", diagnosisDictExcs);
        result.put("oper", operationDictExcs);
        return R.ok(result);
    }

}
