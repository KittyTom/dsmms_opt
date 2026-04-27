package com.org.dsmms.busi.homepage.vo.audit.problem;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.models.auth.In;
import lombok.Data;

/**
 * @author 不知名小卒
 * @create 2023-06-19 12:14
 * @Describe 政策二级分类VO
 */
@Data
@ApiModel("审核二级分类")
public class VerifAuditSecondTypeVo {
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
    @ApiModelProperty("违规病例数量")
    //违规病例数量
    private Integer illegalNumber;
    @ApiModelProperty("违规病例占比")
    //违规病例占比
    private Double illegalProportion;
}
