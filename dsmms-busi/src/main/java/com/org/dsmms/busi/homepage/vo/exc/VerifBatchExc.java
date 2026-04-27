package com.org.dsmms.busi.homepage.vo.exc;

import com.org.dsmms.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;

/**
 * 数据校验结果对象 verif_batch
 *
 * @author Captain
 * @date 2022-11-17
 */
@ApiModel("数据校验结果对象")
public class VerifBatchExc {
    /**
     * 记录主键
     */
    private Long verifBatchId;

    /**
     * 校验数据的主键
     */
    @ApiModelProperty("校验数据的主键")
    private String objId;

    /**
     * 校验数据的序号
     */
    @ApiModelProperty("校验数据的序号")
    private String objNbr;

    /**
     * 校验数据其他关键属性
     */
    @ApiModelProperty("校验数据其他关键属性")
    private String objOtherId;

    /**
     * 校验数据其他关键序号
     */
    @ApiModelProperty("校验数据其他关键序号")
    private String objOtherNbr;

    /**
     * 记录规则主键
     */
    @ApiModelProperty("记录规则主键")
    private Long verifRuleDictId;

    /**
     * 规则序号
     */
    @ApiModelProperty("规则序号")
    private String ruleDictNbr;

    /**
     * 使用的方法名称
     */
    @ApiModelProperty("使用的方法名称")
    private String applyMethod;

    /**
     * 列英文名
     */
    @ApiModelProperty("列英文名")
    private String enColumnName;

    /**
     * 列中文名
     */
    @ApiModelProperty("列中文名")
    private String cnColumnName;

    /**
     * 首要规则提示信
     */
    @ApiModelProperty("首要规则提示信")
    private String mainTipsMsg;

    /**
     * 首要规则类型
     */
    @ApiModelProperty("首要规则类型")
    private String mainVerifRuleType;

    /**
     * 首要规则类型名称
     */
    @ApiModelProperty("首要规则类型名称")
    private String mainVerifRuleName;

    /**
     * 首要项目类别
     */
    @ApiModelProperty("首要项目类别")
    private String mainRuleCtlg;

    /**
     * 首要项目类别名称
     */
    @ApiModelProperty("首要项目类别名称")
    private String mainRuleCtlgName;

    /**
     * 首要信息分类
     */
    @ApiModelProperty("首要信息分类")
    private String mainInfoCtlg;

    /**
     * 首要信息分类名称
     */
    @ApiModelProperty("首要信息分类名称")
    private String mainInfoCtlgName;

    /**
     * 计算总分
     */
    @ApiModelProperty("计算总分")
    private BigDecimal verifBatchScore;

    /**
     * 校验项目总数
     */
    @ApiModelProperty("校验项目总数")
    private Long itemCount;

    /**
     * 校验的值
     */
    @ApiModelProperty("校验的值")
    private String verifValue;
    private Integer statusCd;

    private String dateMouthStr;

    private String dateYearStr;

    public void setVerifBatchId(Long verifBatchId) {
        this.verifBatchId = verifBatchId;
    }

    public Long getVerifBatchId() {
        return verifBatchId;
    }

    public void setObjId(String objId) {
        this.objId = objId;
    }

    public String getObjId() {
        return objId;
    }

    public void setObjNbr(String objNbr) {
        this.objNbr = objNbr;
    }

    public String getObjNbr() {
        return objNbr;
    }

    public void setObjOtherId(String objOtherId) {
        this.objOtherId = objOtherId;
    }

    public String getObjOtherId() {
        return objOtherId;
    }

    public void setObjOtherNbr(String objOtherNbr) {
        this.objOtherNbr = objOtherNbr;
    }

    public String getObjOtherNbr() {
        return objOtherNbr;
    }

    public void setVerifRuleDictId(Long verifRuleDictId) {
        this.verifRuleDictId = verifRuleDictId;
    }

    public Long getVerifRuleDictId() {
        return verifRuleDictId;
    }

    public void setRuleDictNbr(String ruleDictNbr) {
        this.ruleDictNbr = ruleDictNbr;
    }

    public String getRuleDictNbr() {
        return ruleDictNbr;
    }

    public void setApplyMethod(String applyMethod) {
        this.applyMethod = applyMethod;
    }

    public String getApplyMethod() {
        return applyMethod;
    }

    public void setEnColumnName(String enColumnName) {
        this.enColumnName = enColumnName;
    }

    public String getEnColumnName() {
        return enColumnName;
    }

    public void setCnColumnName(String cnColumnName) {
        this.cnColumnName = cnColumnName;
    }

    public String getCnColumnName() {
        return cnColumnName;
    }

    public void setMainTipsMsg(String mainTipsMsg) {
        this.mainTipsMsg = mainTipsMsg;
    }

    public String getMainTipsMsg() {
        return mainTipsMsg;
    }

    public void setMainVerifRuleType(String mainVerifRuleType) {
        this.mainVerifRuleType = mainVerifRuleType;
    }

    public String getMainVerifRuleType() {
        return mainVerifRuleType;
    }

    public void setMainVerifRuleName(String mainVerifRuleName) {
        this.mainVerifRuleName = mainVerifRuleName;
    }

    public String getMainVerifRuleName() {
        return mainVerifRuleName;
    }

    public void setMainRuleCtlg(String mainRuleCtlg) {
        this.mainRuleCtlg = mainRuleCtlg;
    }

    public String getMainRuleCtlg() {
        return mainRuleCtlg;
    }

    public void setMainRuleCtlgName(String mainRuleCtlgName) {
        this.mainRuleCtlgName = mainRuleCtlgName;
    }

    public String getMainRuleCtlgName() {
        return mainRuleCtlgName;
    }

    public void setMainInfoCtlg(String mainInfoCtlg) {
        this.mainInfoCtlg = mainInfoCtlg;
    }

    public String getMainInfoCtlg() {
        return mainInfoCtlg;
    }

    public void setMainInfoCtlgName(String mainInfoCtlgName) {
        this.mainInfoCtlgName = mainInfoCtlgName;
    }

    public String getMainInfoCtlgName() {
        return mainInfoCtlgName;
    }

    public void setVerifBatchScore(BigDecimal verifBatchScore) {
        this.verifBatchScore = verifBatchScore;
    }

    public BigDecimal getVerifBatchScore() {
        return verifBatchScore;
    }

    public void setItemCount(Long itemCount) {
        this.itemCount = itemCount;
    }

    public Long getItemCount() {
        return itemCount;
    }

    public void setVerifValue(String verifValue) {
        this.verifValue = verifValue;
    }

    public String getVerifValue() {

        return verifValue;
    }

    public Integer getStatusCd() {
        return statusCd;
    }

    public void setStatusCd(Integer statusCd) {
        this.statusCd = statusCd;
    }

    public String getDateMouthStr() {
        return dateMouthStr;
    }

    public void setDateMouthStr(String dateMouthStr) {
        this.dateMouthStr = dateMouthStr;
    }

    public String getDateYearStr() {
        return dateYearStr;
    }

    public void setDateYearStr(String dateYearStr) {
        this.dateYearStr = dateYearStr;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("verifBatchId", getVerifBatchId())
                .append("objId", getObjId())
                .append("objNbr", getObjNbr())
                .append("objOtherId", getObjOtherId())
                .append("objOtherNbr", getObjOtherNbr())
                .append("verifRuleDictId", getVerifRuleDictId())
                .append("ruleDictNbr", getRuleDictNbr())
                .append("applyMethod", getApplyMethod())
                .append("enColumnName", getEnColumnName())
                .append("cnColumnName", getCnColumnName())
                .append("mainTipsMsg", getMainTipsMsg())
                .append("mainVerifRuleType", getMainVerifRuleType())
                .append("mainVerifRuleName", getMainVerifRuleName())
                .append("mainRuleCtlg", getMainRuleCtlg())
                .append("mainRuleCtlgName", getMainRuleCtlgName())
                .append("mainInfoCtlg", getMainInfoCtlg())
                .append("mainInfoCtlgName", getMainInfoCtlgName())
                .append("verifBatchScore", getVerifBatchScore())
                .append("itemCount", getItemCount())
                .append("verifValue", getVerifValue())
                .toString();
    }
}
