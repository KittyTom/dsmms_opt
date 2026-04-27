package com.org.dsmms.busi.homepage.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 审核状态记录对象 home_page_review
 *
 * @author Captain
 * @date 2023-07-07
 */
public class HomePageReview extends BaseEntity {

    /**
     * 记录主键
     */
    private Long homePageReviewId;

    /**
     * 病案首页的主键
     */
    private Long medicalHomePageId;

    /**
     * 就诊流水号
     */
    private String admissionNo;

    /**
     * 病案号
     */
    private String medicalRecordId;

    /**
     * 审核修改人编号
     */
    private String reviewCode;

    /**
     * 审核修改人
     */
    private String reviewName;

    /**
     * 审核修改原因
     */
    private String reviewReason;

    /**
     * 操作状态（0待审核,1通过,2不通过）
     */
    private String reviewStatus;

    /**
     * （审核结果修改次数）
     */
    private String reviewChangeNum;

    /**
     * 流程编码
     */
    private String flowCode;

    /**
     * 流程环节
     */
    private String flowLink;

    /**
     * 流程审批人员
     */
    private String flowApproveStaff;

    /**
     * 流程申请人员
     */
    private String flowApplyStaff;


    public void setHomePageReviewId(Long homePageReviewId) {
        this.homePageReviewId = homePageReviewId;
    }

    public Long getHomePageReviewId() {
        return homePageReviewId;
    }

    public void setMedicalHomePageId(Long medicalHomePageId) {
        this.medicalHomePageId = medicalHomePageId;
    }

    public Long getMedicalHomePageId() {
        return medicalHomePageId;
    }

    public void setAdmissionNo(String admissionNo) {
        this.admissionNo = admissionNo;
    }

    public String getAdmissionNo() {
        return admissionNo;
    }

    public void setMedicalRecordId(String medicalRecordId) {
        this.medicalRecordId = medicalRecordId;
    }

    public String getMedicalRecordId() {
        return medicalRecordId;
    }

    public void setReviewCode(String reviewCode) {
        this.reviewCode = reviewCode;
    }

    public String getReviewCode() {
        return reviewCode;
    }

    public void setReviewName(String reviewName) {
        this.reviewName = reviewName;
    }

    public String getReviewName() {
        return reviewName;
    }

    public void setReviewReason(String reviewReason) {
        this.reviewReason = reviewReason;
    }

    public String getReviewReason() {
        return reviewReason;
    }

    public void setReviewStatus(String reviewStatus) {
        this.reviewStatus = reviewStatus;
    }

    public String getReviewStatus() {
        return reviewStatus;
    }

    public void setReviewChangeNum(String reviewChangeNum) {
        this.reviewChangeNum = reviewChangeNum;
    }

    public String getReviewChangeNum() {
        return reviewChangeNum;
    }

    public void setFlowCode(String flowCode) {
        this.flowCode = flowCode;
    }

    public String getFlowCode() {
        return flowCode;
    }

    public void setFlowLink(String flowLink) {
        this.flowLink = flowLink;
    }

    public String getFlowLink() {
        return flowLink;
    }

    public void setFlowApproveStaff(String flowApproveStaff) {
        this.flowApproveStaff = flowApproveStaff;
    }

    public String getFlowApproveStaff() {
        return flowApproveStaff;
    }

    public void setFlowApplyStaff(String flowApplyStaff) {
        this.flowApplyStaff = flowApplyStaff;
    }

    public String getFlowApplyStaff() {
        return flowApplyStaff;
    }


    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE).append("homePageReviewId", getHomePageReviewId())
                .append("medicalHomePageId", getMedicalHomePageId()).append("admissionNo", getAdmissionNo())
                .append("medicalRecordId", getMedicalRecordId()).append("reviewCode", getReviewCode())
                .append("reviewName", getReviewName()).append("reviewReason", getReviewReason())
                .append("reviewStatus", getReviewStatus()).append("reviewChangeNum", getReviewChangeNum())
                .append("flowCode", getFlowCode()).append("flowLink", getFlowLink())
                .append("flowApproveStaff", getFlowApproveStaff()).append("flowApplyStaff", getFlowApplyStaff())
                .append("statusCd", getStatusCd()).append("updateDate", getUpdateDate()).append("createDate", getCreateDate())
                .append("createStaff", getCreateStaff()).append("updateStaff", getUpdateStaff()).toString();
    }
}
