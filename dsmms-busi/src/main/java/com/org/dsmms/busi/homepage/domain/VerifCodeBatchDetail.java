package com.org.dsmms.busi.homepage.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 数据编码校验结果明细对象 verif_code_batch_detail
 *
 * @author Captain
 * @date 2023-04-10
 */
public class VerifCodeBatchDetail extends BaseEntity {

    /**
     * 记录主键
     */
    private Long verifCodeBatchDetailId;

    /**
     * 数据编码校验结果表主键
     */
    private Long verifCodeBatchId;

    /**
     * 校验数据的主键
     */
    private String objId;

    /**
     * 校验数据的序号
     */
    private String objNbr;

    /**
     * 校验数据其他关键属性
     */
    private String objOtherId;

    /**
     * 校验数据其他关键序号
     */
    private String objOtherNbr;

    /**
     * 记录规则表主键
     */
    private Long verifCodeRuleDictId;

    /**
     * 首要规则提示信息
     */
    private String tipsMsg;

    /**
     * 错误类型
     */
    private String verifWrongType;

    /**
     * 错误名称
     */
    private String verifWrongName;

    /**
     * 主要诊断编码
     */
    private String mainDiagCode;

    /**
     * 主要诊断名称
     */
    private String mainDiagName;

    /**
     * 其他诊断编码
     */
    private String otherDiagCode;

    /**
     * 其他诊断名称
     */
    private String otherDiagName;

    /**
     * 手术编码
     */
    private String operCode;

    /**
     * 手术名称
     */
    private String operName;

    /**
     * 校验的值
     */
    private String verifValue;

    /**
     * 校验的值类型
     */
    private String verifValueType;

    /**
     * 显示顺序
     */
    private Long showSort;

    public void setVerifCodeBatchDetailId(Long verifCodeBatchDetailId) {
        this.verifCodeBatchDetailId = verifCodeBatchDetailId;
    }

    public Long getVerifCodeBatchDetailId() {
        return verifCodeBatchDetailId;
    }

    public void setVerifCodeBatchId(Long verifCodeBatchId) {
        this.verifCodeBatchId = verifCodeBatchId;
    }

    public Long getVerifCodeBatchId() {
        return verifCodeBatchId;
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

    public void setVerifCodeRuleDictId(Long verifCodeRuleDictId) {
        this.verifCodeRuleDictId = verifCodeRuleDictId;
    }

    public Long getVerifCodeRuleDictId() {
        return verifCodeRuleDictId;
    }

    public void setTipsMsg(String tipsMsg) {
        this.tipsMsg = tipsMsg;
    }

    public String getTipsMsg() {
        return tipsMsg;
    }

    public void setVerifWrongType(String verifWrongType) {
        this.verifWrongType = verifWrongType;
    }

    public String getVerifWrongType() {
        return verifWrongType;
    }

    public void setVerifWrongName(String verifWrongName) {
        this.verifWrongName = verifWrongName;
    }

    public String getVerifWrongName() {
        return verifWrongName;
    }

    public void setMainDiagCode(String mainDiagCode) {
        this.mainDiagCode = mainDiagCode;
    }

    public String getMainDiagCode() {
        return mainDiagCode;
    }

    public void setMainDiagName(String mainDiagName) {
        this.mainDiagName = mainDiagName;
    }

    public String getMainDiagName() {
        return mainDiagName;
    }

    public void setOtherDiagCode(String otherDiagCode) {
        this.otherDiagCode = otherDiagCode;
    }

    public String getOtherDiagCode() {
        return otherDiagCode;
    }

    public void setOtherDiagName(String otherDiagName) {
        this.otherDiagName = otherDiagName;
    }

    public String getOtherDiagName() {
        return otherDiagName;
    }

    public void setOperCode(String operCode) {
        this.operCode = operCode;
    }

    public String getOperCode() {
        return operCode;
    }

    public void setOperName(String operName) {
        this.operName = operName;
    }

    public String getOperName() {
        return operName;
    }

    public void setVerifValue(String verifValue) {
        this.verifValue = verifValue;
    }

    public String getVerifValue() {
        return verifValue;
    }

    public void setVerifValueType(String verifValueType) {
        this.verifValueType = verifValueType;
    }

    public String getVerifValueType() {
        return verifValueType;
    }

    public void setShowSort(Long showSort) {
        this.showSort = showSort;
    }

    public Long getShowSort() {
        return showSort;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("verifCodeBatchDetailId", getVerifCodeBatchDetailId())
                .append("verifCodeBatchId", getVerifCodeBatchId())
                .append("objId", getObjId()).append("objNbr", getObjNbr())
                .append("objOtherId", getObjOtherId()).append("objOtherNbr", getObjOtherNbr())
                .append("verifCodeRuleDictId", getVerifCodeRuleDictId()).append("tipsMsg", getTipsMsg())
                .append("verifWrongType", getVerifWrongType()).append("verifWrongName", getVerifWrongName())
                .append("mainDiagCode", getMainDiagCode()).append("mainDiagName", getMainDiagName())
                .append("otherDiagCode", getOtherDiagCode()).append("otherDiagName", getOtherDiagName())
                .append("operCode", getOperCode()).append("operName", getOperName())
                .append("verifValue", getVerifValue()).append("verifValueType", getVerifValueType())
                .append("showSort", getShowSort()).append("statusCd", getStatusCd())
                .append("createStaff", getCreateStaff()).append("updateStaff", getUpdateStaff())
                .append("createDate", getCreateDate()).append("statusDate", getStatusDate())
                .append("updateDate", getUpdateDate()).append("remark", getRemark()).toString();
    }
}
