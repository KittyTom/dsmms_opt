package com.org.dsmms.busi.homepage.vo.audit.fee;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author 不知名小卒
 * @create 2023-06-19 12:14
 * @Describe 政策二级分类VO
 */
@Data
@ApiModel("审核二级分类费用")
public class VerifAuditSecondTypeFeeVo {
    //一级分类代码
    @ApiModelProperty("一级分类代码")
    private String firstTypeCode;
    @ApiModelProperty("一级分类名称")
    //一级分类名称
    private String firstTypeName;
    @ApiModelProperty("二级分类代码")
    //二级分类代码
    private String secondTypeCode;
    @ApiModelProperty("二级分类名称")
    //二级分类名称
    private String secondTypeName;
    @ApiModelProperty("违规病例费用")
    //违规病例数量
    private BigDecimal illegalAmount;
    @ApiModelProperty("违规病例费用占比")
    //违规病例占比
    private BigDecimal illegalProportion;
}
