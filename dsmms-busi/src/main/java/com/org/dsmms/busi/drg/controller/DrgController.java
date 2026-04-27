package com.org.dsmms.busi.drg.controller;

import com.org.dsmms.busi.drg.domain.Data;
import com.org.dsmms.busi.drg.domain.DataOrigin;
import com.org.dsmms.busi.drg.service.IDRGService;
import com.org.dsmms.busi.drg.service.IHomePageDrgLotInfoService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author 不知名小卒
 * @create 2022-12-15 13:47
 * @Describe
 */
@Api(value = "DRG控制器", tags = {"DRG控制器"})
@RestController
@RequestMapping("/Drg/drg")
public class DrgController {
    @Autowired
    private IDRGService drgService;
    @Autowired
    private IHomePageDrgLotInfoService homePageDrgLotInfoService;

    @ApiOperation("DRG入组接口旧版本")
    @GetMapping("/intoDrgGroupOld")
    public Data intoDrgGroupOld(@ApiParam("主诊编码") String main_diag_code,
                                @ApiParam("其他诊断编码集合") List<String> other_diag_code,
                                @ApiParam("主要手术编码") String main_operation_code,
                                @ApiParam("其他手术编码集合") List<String> other_operation_code,
                                @ApiParam("性别 男=1,女=2") int sex,
                                @ApiParam("新生儿体重") int newborn_birth_weight,
                                @ApiParam("年龄") int age_large_than_one_year,
                                @ApiParam("未满一周岁婴儿天数") int age_less_than_one_year,
                                @ApiParam("是否开启歧义") boolean key) {
        //加载数据源
        DataOrigin dataOrigin = drgService.dataLoad();
        Data getdrg = new Data();
        if (sex == 1) {
            try {
                getdrg = drgService.getdrg(main_diag_code, other_diag_code, main_operation_code, other_operation_code, DataOrigin.sex.男, newborn_birth_weight, age_large_than_one_year, age_less_than_one_year, key, dataOrigin);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (sex == 2) {
            try {
                getdrg = drgService.getdrg(main_diag_code, other_diag_code, main_operation_code, other_operation_code, DataOrigin.sex.女, newborn_birth_weight, age_large_than_one_year, age_less_than_one_year, key, dataOrigin);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            return null;
        }
        return getdrg;
    }

    @ApiOperation("DRG入组新接口")
    @GetMapping("/intoDrgGroup")
    public Data intoDrgGroup(@ApiParam("主诊编码") String main_diag_code,
                             @ApiParam("其他诊断编码集合") List<String> other_diag_code,
                             @ApiParam("主要手术编码") String main_operation_code,
                             @ApiParam("其他手术编码集合") List<String> other_operation_code,
                             @ApiParam("性别 男=1,女=2") int sex,
                             @ApiParam("新生儿体重") int newborn_birth_weight,
                             @ApiParam("年龄") int age_large_than_one_year,
                             @ApiParam("未满一周岁婴儿天数") int age_less_than_one_year,
                             @ApiParam("是否开启歧义") boolean key) {
        //加载数据源
        Data getdrg = new Data();
        if (sex == 1) {
            try {
                getdrg = drgService.getdrgCodeNew(main_diag_code, other_diag_code, main_operation_code, other_operation_code, DataOrigin.sex.男, newborn_birth_weight, age_large_than_one_year, age_less_than_one_year, key);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (sex == 2) {
            try {
                getdrg = drgService.getdrgCodeNew(main_diag_code, other_diag_code, main_operation_code, other_operation_code, DataOrigin.sex.女, newborn_birth_weight, age_large_than_one_year, age_less_than_one_year, key);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            return null;
        }
        return getdrg;
    }
}
