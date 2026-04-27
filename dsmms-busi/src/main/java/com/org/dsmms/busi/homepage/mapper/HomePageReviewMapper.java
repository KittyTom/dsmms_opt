package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.HomePageReview;

import java.util.List;

/**
 * 审核状态记录Mapper接口
 *
 * @author Captain
 * @date 2023-07-07
 */
public interface HomePageReviewMapper {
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
     * 删除审核状态记录
     *
     * @param homePageReviewId 审核状态记录主键
     * @return 结果
     */
    public int deleteHomePageReviewByHomePageReviewId(Long homePageReviewId);

    /**
     * 批量删除审核状态记录
     *
     * @param homePageReviewIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteHomePageReviewByHomePageReviewIds(String[] homePageReviewIds);
}
