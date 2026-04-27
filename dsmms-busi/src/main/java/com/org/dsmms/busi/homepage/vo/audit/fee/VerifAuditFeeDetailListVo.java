package com.org.dsmms.busi.homepage.vo.audit.fee;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author 不知名小卒
 * @create 2023-06-28 16:19
 * @Describe 结算结果审核费用列表部分
 */
@Data
@ApiModel("结算结果审核费用列表部分")
public class VerifAuditFeeDetailListVo {

    /**
     * 审核字段代码
     */
    @ApiModelProperty("审核字段代码")
    private String auditColumnCode;

    /**
     * 审核字段名称
     */
    @ApiModelProperty("审核字段名称")
    private String auditColumnName;

    /**
     * 审核字段数量
     */
    @ApiModelProperty("审核字段数量")
    private String auditColumnNumber;
    /**
     * 违规金额
     */
    @ApiModelProperty("违规金额")
    private BigDecimal illegalAmount;

}
