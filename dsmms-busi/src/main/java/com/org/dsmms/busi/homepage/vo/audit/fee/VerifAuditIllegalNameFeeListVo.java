package com.org.dsmms.busi.homepage.vo.audit.fee;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author 不知名小卒
 * @create 2023-06-19 13:19
 * @Describe
 */
@Data
@ApiModel("违规费用名称问题列表")
public class VerifAuditIllegalNameFeeListVo {
    //违规规则代码
    @ApiModelProperty("违规规则代码")
    private String illegalCode;
    @ApiModelProperty("违规规则名称")
    //违规规则名称
    private String illegalName;
    @ApiModelProperty("违规病例数")
    //违规病例数
    private BigDecimal illegalAmount;
    @ApiModelProperty("违规费用占比")
    //违规病例占比
    private BigDecimal illegalProportion;
    @ApiModelProperty("上期违规病例费用")
    //上期违规病例数
    private BigDecimal lastIllegalAmount;
    @ApiModelProperty("上期违规病例费用占比")
    //上期违规病例占比
    private BigDecimal lastIllegalProportion;
    @ApiModelProperty("一级分类代码")
    //一级分类
    private String firstTypeCode;
    @ApiModelProperty("一级分类名称")
    private String firstTypeName;
    @ApiModelProperty("二级分类代码")
    //二级分类
    private String secondTypeCode;
    @ApiModelProperty("二级分类名称")

    private String secondTypeName;
}
