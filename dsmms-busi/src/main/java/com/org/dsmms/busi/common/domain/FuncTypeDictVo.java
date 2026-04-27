package com.org.dsmms.busi.common.domain;

import com.org.dsmms.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import lombok.Data;

import java.util.List;

/**
 * @author 不知名小卒
 * @create 2022-11-25 15:33
 * @Describe
 */
@Data
@ApiModel
public class FuncTypeDictVo extends FuncTypeDict {
    //险种付费类型名称集合
    private List<InsuranceTypeDict> insuranceTypeDicts;

}
