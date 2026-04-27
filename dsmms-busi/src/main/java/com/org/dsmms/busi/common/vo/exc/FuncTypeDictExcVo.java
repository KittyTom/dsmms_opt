package com.org.dsmms.busi.common.vo.exc;

import com.fasterxml.jackson.annotation.JsonProperty;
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
public class FuncTypeDictExcVo extends FuncTypeDictExc {
    //险种付费类型名称集合
    private List<InsuranceTypeDictExc> insuranceTypeDicts;
    private List<Long> insuranceTypeCodes;
}
