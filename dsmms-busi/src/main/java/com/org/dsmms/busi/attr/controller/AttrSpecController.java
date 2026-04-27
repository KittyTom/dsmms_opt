package com.org.dsmms.busi.attr.controller;

import com.org.dsmms.busi.attr.domain.AttrValue;
import com.org.dsmms.busi.attr.service.IAttrValueService;
import com.org.dsmms.common.core.domain.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author Captain
 * @create 2022-11-19 20:59
 * @Describe 查询通用属性配置
 */
@Api(value = "查询通用属性配置", tags = {"查询通用属性配置接口"})
@RestController
@RequestMapping("/AttrSpec")
public class AttrSpecController {
    @Autowired
    private IAttrValueService attrValueService;

    @ApiOperation("根据属性ID查询通用属性配置接口")
    @RequestMapping("/queryAttrValueById")
    public R<List<AttrValue>> queryAttrValueById(@RequestParam(value = "attrId", required = false) String attrId) {
        List<AttrValue> attrValues = attrValueService.selectAttrValuesByAttrId(Long.valueOf(attrId));
        return R.ok(attrValues);
    }
}
