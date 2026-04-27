package com.org.dsmms.busi.homepage.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 数据编码校验结果对象 verif_code_batch
 *
 * @author Captain
 * @date 2023-07-07
 */
public class VerifCodeBatch extends BaseEntity {

    /**
     * 记录主键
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
     * 记录规则主键
     */
    private Long verifCodeRuleDictId;

    /**
     * 首要规则提示信息
     */
    private String mainTipsMsg;

    /**
     * 错误类型
     */
    private String mainVerifWrongType;

    /**
     * 错误名称
     */
    private String mainVerifWrongName;

    /**
     * 记录科室代码
     */
    private String deptCode;

    /**
     * 记录科室名称
     */
    private String deptName;

    /**
     * 记录结算时间
     */
    private Date billDate;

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
     * 校验项目总数
     */
    private Long itemCount;

    /**
     * 校验的值
     */
    private String verifValue;

    /**
     * 校验的值类型
     */
    private String verifValueType;

    /**
     * 期数编码
     */
    private String phaseCode;

    /**
     * 期数名称
     */
    private String phaseName;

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

    public void setMainTipsMsg(String mainTipsMsg) {
        this.mainTipsMsg = mainTipsMsg;
    }

    public String getMainTipsMsg() {
        return mainTipsMsg;
    }

    public void setMainVerifWrongType(String mainVerifWrongType) {
        this.mainVerifWrongType = mainVerifWrongType;
    }

    public String getMainVerifWrongType() {
        return mainVerifWrongType;
    }

    public void setMainVerifWrongName(String mainVerifWrongName) {
        this.mainVerifWrongName = mainVerifWrongName;
    }

    public String getMainVerifWrongName() {
        return mainVerifWrongName;
    }

    public void setDeptCode(String deptCode) {
        this.deptCode = deptCode;
    }

    public String getDeptCode() {
        return deptCode;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setBillDate(Date billDate) {
        this.billDate = billDate;
    }

    public Date getBillDate() {
        return billDate;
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

    public void setVerifValueType(String verifValueType) {
        this.verifValueType = verifValueType;
    }

    public String getVerifValueType() {
        return verifValueType;
    }

    public void setPhaseCode(String phaseCode) {
        this.phaseCode = phaseCode;
    }

    public String getPhaseCode() {
        return phaseCode;
    }

    public void setPhaseName(String phaseName) {
        this.phaseName = phaseName;
    }

    public String getPhaseName() {
        return phaseName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("verifCodeBatchId", getVerifCodeBatchId())
                .append("objId", getObjId()).append("objNbr", getObjNbr())
                .append("objOtherId", getObjOtherId()).append("objOtherNbr", getObjOtherNbr())
                .append("verifCodeRuleDictId", getVerifCodeRuleDictId()).append("mainTipsMsg", getMainTipsMsg())
                .append("mainVerifWrongType", getMainVerifWrongType()).append("mainVerifWrongName", getMainVerifWrongName())
                .append("deptCode", getDeptCode()).append("deptName", getDeptName()).append("billDate", getBillDate())
                .append("mainDiagCode", getMainDiagCode()).append("mainDiagName", getMainDiagName())
                .append("otherDiagCode", getOtherDiagCode()).append("otherDiagName", getOtherDiagName())
                .append("operCode", getOperCode()).append("operName", getOperName())
                .append("itemCount", getItemCount()).append("verifValue", getVerifValue())
                .append("verifValueType", getVerifValueType()).append("phaseCode", getPhaseCode())
                .append("phaseName", getPhaseName()).append("statusCd", getStatusCd())
                .append("createStaff", getCreateStaff()).append("updateStaff", getUpdateStaff())
                .append("createDate", getCreateDate()).append("statusDate", getStatusDate())
                .append("updateDate", getUpdateDate()).append("remark", getRemark()).toString();
    }
}
