package com.org.dsmms.busi.homepage.vo;

import com.org.dsmms.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.models.auth.In;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author 不知名小卒
 * @create 2023-04-03 17:22
 * @Describe
 */
@Data
@ApiModel("问题列表")
public class HomepageCodeVerifDeptVo {
    //科室编码
    @ApiModelProperty("科室编码")

    private String deptCode;
    //科室名称
    @Excel(name = "科室")
    @ApiModelProperty("科室名称")
    private String deptName;
    //问题数量
    @ApiModelProperty("问题数量")
    private Integer problemNumber;
    //问题占比
    @Excel(name = "问题占比")
    @ApiModelProperty("问题占比")
    private BigDecimal problemProportion;
    //问题同比
    @Excel(name = "同比",defaultValue = "0")
    @ApiModelProperty("问题同比")
    private BigDecimal problemOnYear;
}
