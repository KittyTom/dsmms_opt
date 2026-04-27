package com.org.dsmms.busi.attr.domain;

import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 属性计算规则对象 attr_calc_rul
 *
 * @author Captain
 * @date 2022-11-07
 */
public class AttrCalcRul extends BaseEntity {

    /**
     * 记录属性计算规则主键
     */
    private Long attrCalcRulId;

    /**
     * 记录对象类型，ATTR_NBR=RUL-0002
     */
    @Excel(name = "记录对象类型，ATTR_NBR=RUL-0002")
    private String objType;

    /**
     * 记录对象标识，销售品属性标识
     */
    @Excel(name = "记录对象标识，销售品属性标识")
    private Long objId;

    /**
     * 记录适用区域标识
     */
    @Excel(name = "记录适用区域标识")
    private Long applyRegionId;

    /**
     * 记录条件类型，ATTR_NBR=RUL-0003
     */
    @Excel(name = "记录条件类型，ATTR_NBR=RUL-0003")
    private String condType;

    /**
     * 记录条件表达式
     */
    @Excel(name = "记录条件表达式")
    private Long condExpId;

    /**
     * 记录结果类型，固定值或表达式。
     */
    @Excel(name = "记录结果类型，固定值或表达式。")
    private String resultType;

    /**
     * 记录自定义结果值
     */
    @Excel(name = "记录自定义结果值")
    private String result;

    /**
     * 记录结果表达式，值通过表达式运算获取
     */
    @Excel(name = "记录结果表达式，值通过表达式运算获取")
    private Long resultExpId;

    public void setAttrCalcRulId(Long attrCalcRulId) {
        this.attrCalcRulId = attrCalcRulId;
    }

    public Long getAttrCalcRulId() {
        return attrCalcRulId;
    }

    public void setObjType(String objType) {
        this.objType = objType;
    }

    public String getObjType() {
        return objType;
    }

    public void setObjId(Long objId) {
        this.objId = objId;
    }

    public Long getObjId() {
        return objId;
    }

    public void setApplyRegionId(Long applyRegionId) {
        this.applyRegionId = applyRegionId;
    }

    public Long getApplyRegionId() {
        return applyRegionId;
    }

    public void setCondType(String condType) {
        this.condType = condType;
    }

    public String getCondType() {
        return condType;
    }

    public void setCondExpId(Long condExpId) {
        this.condExpId = condExpId;
    }

    public Long getCondExpId() {
        return condExpId;
    }

    public void setResultType(String resultType) {
        this.resultType = resultType;
    }

    public String getResultType() {
        return resultType;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public String getResult() {
        return result;
    }

    public void setResultExpId(Long resultExpId) {
        this.resultExpId = resultExpId;
    }

    public Long getResultExpId() {
        return resultExpId;
    }


    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("attrCalcRulId" , getAttrCalcRulId())
                .append("objType" , getObjType())
                .append("objId" , getObjId())
                .append("applyRegionId" , getApplyRegionId())
                .append("condType" , getCondType())
                .append("condExpId" , getCondExpId())
                .append("resultType" , getResultType())
                .append("RESULT" , getResult())
                .append("resultExpId" , getResultExpId())
                .append("REMARK" , getRemark())
                .append("statusCd" , getStatusCd())
                .append("statusDate" , getStatusDate())
                .append("createStaff" , getCreateStaff())
                .append("createDate" , getCreateDate())
                .append("updateStaff" , getUpdateStaff())
                .append("updateDate" , getUpdateDate())
                .toString();
    }
}
