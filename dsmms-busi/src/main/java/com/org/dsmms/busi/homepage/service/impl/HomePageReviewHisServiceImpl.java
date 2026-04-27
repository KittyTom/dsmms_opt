package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.HomePageReviewHis;
import com.org.dsmms.busi.homepage.mapper.HomePageReviewHisMapper;
import com.org.dsmms.busi.homepage.service.IHomePageReviewHisService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 审核状态记录历史Service业务层处理
 *
 * @author Captain
 * @date 2023-07-07
 */
@Service
public class HomePageReviewHisServiceImpl implements IHomePageReviewHisService {
    @Autowired
    private HomePageReviewHisMapper homePageReviewHisMapper;

    /**
     * 查询审核状态记录历史
     *
     * @param homePageReviewHisId 审核状态记录历史主键
     * @return 审核状态记录历史
     */
    @Override
    public HomePageReviewHis selectHomePageReviewHisByHomePageReviewHisId(Long homePageReviewHisId) {
        return homePageReviewHisMapper.selectHomePageReviewHisByHomePageReviewHisId(homePageReviewHisId);
    }

    /**
     * 查询审核状态记录历史列表
     *
     * @param homePageReviewHis 审核状态记录历史
     * @return 审核状态记录历史
     */
    @Override
    public List<HomePageReviewHis> selectHomePageReviewHisList(HomePageReviewHis homePageReviewHis) {
        return homePageReviewHisMapper.selectHomePageReviewHisList(homePageReviewHis);
    }

    /**
     * 新增审核状态记录历史
     *
     * @param homePageReviewHis 审核状态记录历史
     * @return 结果
     */
    @Override
    public int insertHomePageReviewHis(HomePageReviewHis homePageReviewHis) {
        return homePageReviewHisMapper.insertHomePageReviewHis(homePageReviewHis);
    }

    /**
     * 修改审核状态记录历史
     *
     * @param homePageReviewHis 审核状态记录历史
     * @return 结果
     */
    @Override
    public int updateHomePageReviewHis(HomePageReviewHis homePageReviewHis) {
        return homePageReviewHisMapper.updateHomePageReviewHis(homePageReviewHis);
    }

    /**
     * 批量删除审核状态记录历史
     *
     * @param homePageReviewHisIds 需要删除的审核状态记录历史主键
     * @return 结果
     */
    @Override
    public int deleteHomePageReviewHisByHomePageReviewHisIds(String homePageReviewHisIds) {
        return homePageReviewHisMapper.deleteHomePageReviewHisByHomePageReviewHisIds(Convert.toStrArray(homePageReviewHisIds));
    }

    /**
     * 删除审核状态记录历史信息
     *
     * @param homePageReviewHisId 审核状态记录历史主键
     * @return 结果
     */
    @Override
    public int deleteHomePageReviewHisByHomePageReviewHisId(Long homePageReviewHisId) {
        return homePageReviewHisMapper.deleteHomePageReviewHisByHomePageReviewHisId(homePageReviewHisId);
    }
}
