package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.HomePageReview;

import java.util.List;

/**
 * 审核状态记录Service接口
 *
 * @author Captain
 * @date 2023-07-07
 */
public interface IHomePageReviewService {
    /**
     * 查询审核状态记录
     *
     * @param homePageReviewId 审核状态记录主键
     * @return 审核状态记录
     */
    public HomePageReview selectHomePageReviewByHomePageReviewId(Long homePageReviewId);

    /**
     * 查询审核状态记录列表
     *
     * @param homePageReview 审核状态记录
     * @return 审核状态记录集合
     */
    public List<HomePageReview> selectHomePageReviewList(HomePageReview homePageReview);

    /**
     * 新增审核状态记录
     *
     * @param homePageReview 审核状态记录
     * @return 结果
     */
    public int insertHomePageReview(HomePageReview homePageReview);

    /**
     * 修改审核状态记录
     *
     * @param homePageReview 审核状态记录
     * @return 结果
     */
    public int updateHomePageReview(HomePageReview homePageReview);

    /**
     * 批量删除审核状态记录
     *
     * @param homePageReviewIds 需要删除的审核状态记录主键集合
     * @return 结果
     */
    public int deleteHomePageReviewByHomePageReviewIds(String homePageReviewIds);

    /**
     * 删除审核状态记录信息
     *
     * @param homePageReviewId 审核状态记录主键
     * @return 结果
     */
    public int deleteHomePageReviewByHomePageReviewId(Long homePageReviewId);

    /**
     * @description: 修改或添加审阅备注
     * @Param : admissionNo
     * @Param : medicalHomePageId
     * @Param : reviewRemark
     * @Date: 2023/9/12 10:59
     * @Return: void
     */
    void updateHomePageReviewRemark(String admissionNo, String medicalHomePageId, String reviewRemark);

    /**
     * @description:查询审阅备注
     * @Param : admissionNo
     * @Param : medicalHomePageId
     * @Date: 2023/9/12 11:12
     * @Return: HomePageReview
     */
    HomePageReview queryHomepageReviewRemark(String admissionNo, String medicalHomePageId);
}
