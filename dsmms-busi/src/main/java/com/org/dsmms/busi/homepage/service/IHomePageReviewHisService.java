package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.HomePageReviewHis;

import java.util.List;

/**
 * 审核状态记录历史Service接口
 *
 * @author Captain
 * @date 2023-07-07
 */
public interface IHomePageReviewHisService {
    /**
     * 查询审核状态记录历史
     *
     * @param homePageReviewHisId 审核状态记录历史主键
     * @return 审核状态记录历史
     */
    public HomePageReviewHis selectHomePageReviewHisByHomePageReviewHisId(Long homePageReviewHisId);

    /**
     * 查询审核状态记录历史列表
     *
     * @param homePageReviewHis 审核状态记录历史
     * @return 审核状态记录历史集合
     */
    public List<HomePageReviewHis> selectHomePageReviewHisList(HomePageReviewHis homePageReviewHis);

    /**
     * 新增审核状态记录历史
     *
     * @param homePageReviewHis 审核状态记录历史
     * @return 结果
     */
    public int insertHomePageReviewHis(HomePageReviewHis homePageReviewHis);

    /**
     * 修改审核状态记录历史
     *
     * @param homePageReviewHis 审核状态记录历史
     * @return 结果
     */
    public int updateHomePageReviewHis(HomePageReviewHis homePageReviewHis);

    /**
     * 批量删除审核状态记录历史
     *
     * @param homePageReviewHisIds 需要删除的审核状态记录历史主键集合
     * @return 结果
     */
    public int deleteHomePageReviewHisByHomePageReviewHisIds(String homePageReviewHisIds);

    /**
     * 删除审核状态记录历史信息
     *
     * @param homePageReviewHisId 审核状态记录历史主键
     * @return 结果
     */
    public int deleteHomePageReviewHisByHomePageReviewHisId(Long homePageReviewHisId);
}
