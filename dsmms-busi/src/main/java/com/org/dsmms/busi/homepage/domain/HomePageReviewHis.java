package com.org.dsmms.busi.homepage.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 审核状态记录历史对象 home_page_review_his
 *
 * @author Captain
 * @date 2023-07-07
 */
public class HomePageReviewHis extends HomePageReview {

    /**
     * 记录主键
     */
    private Long homePageReviewHisId;
    /**
     * 历史转储时间
     */
    private Date dumpDate;

    /**
     * 历史转储员工
     */
    private String dumpStaff;

    public void setHomePageReviewHisId(Long homePageReviewHisId) {
        this.homePageReviewHisId = homePageReviewHisId;
    }

    public Long getHomePageReviewHisId() {
        return homePageReviewHisId;
    }

    public void setDumpDate(Date dumpDate) {
        this.dumpDate = dumpDate;
    }

    public Date getDumpDate() {
        return dumpDate;
    }

    public void setDumpStaff(String dumpStaff) {
        this.dumpStaff = dumpStaff;
    }

    public String getDumpStaff() {
        return dumpStaff;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("homePageReviewHisId", getHomePageReviewHisId()).append("homePageReviewId", getHomePageReviewId())
                .append("medicalHomePageId", getMedicalHomePageId()).append("admissionNo", getAdmissionNo())
                .append("medicalRecordId", getMedicalRecordId()).append("reviewCode", getReviewCode())
                .append("reviewName", getReviewName()).append("reviewReason", getReviewReason())
                .append("reviewStatus", getReviewStatus()).append("reviewChangeNum", getReviewChangeNum())
                .append("flowCode", getFlowCode()).append("flowLink", getFlowLink())
                .append("flowApproveStaff", getFlowApproveStaff()).append("flowApplyStaff", getFlowApplyStaff())
                .append("statusCd", getStatusCd()).append("updateDate", getUpdateDate()).append("createDate", getCreateDate())
                .append("createStaff", getCreateStaff()).append("updateStaff", getUpdateStaff())
                .append("dumpDate", getDumpDate()).append("dumpStaff", getDumpStaff()).toString();
    }
}
