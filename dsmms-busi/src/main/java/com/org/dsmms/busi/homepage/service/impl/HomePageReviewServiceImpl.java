package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.homepage.domain.HomePageReview;
import com.org.dsmms.busi.homepage.domain.HomePageReviewHis;
import com.org.dsmms.busi.homepage.mapper.HomePageReviewHisMapper;
import com.org.dsmms.busi.homepage.mapper.HomePageReviewMapper;
import com.org.dsmms.busi.homepage.service.IHomePageReviewService;
import com.org.dsmms.common.core.text.Convert;
import com.org.dsmms.common.utils.ListUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

/**
 * 审核状态记录Service业务层处理
 *
 * @author Captain
 * @date 2023-07-07
 */
@Service
public class HomePageReviewServiceImpl implements IHomePageReviewService {
    @Autowired
    private HomePageReviewMapper homePageReviewMapper;
    @Autowired
    private HomePageReviewHisMapper homePageReviewHisMapper;

    /**
     * 查询审核状态记录
     *
     * @param homePageReviewId 审核状态记录主键
     * @return 审核状态记录
     */
    @Override
    public HomePageReview selectHomePageReviewByHomePageReviewId(Long homePageReviewId) {
        return homePageReviewMapper.selectHomePageReviewByHomePageReviewId(homePageReviewId);
    }

    /**
     * 查询审核状态记录列表
     *
     * @param homePageReview 审核状态记录
     * @return 审核状态记录
     */
    @Override
    public List<HomePageReview> selectHomePageReviewList(HomePageReview homePageReview) {
        return homePageReviewMapper.selectHomePageReviewList(homePageReview);
    }

    /**
     * 新增审核状态记录
     *
     * @param homePageReview 审核状态记录
     * @return 结果
     */
    @Override
    public int insertHomePageReview(HomePageReview homePageReview) {
        return homePageReviewMapper.insertHomePageReview(homePageReview);
    }

    /**
     * 修改审核状态记录
     *
     * @param homePageReview 审核状态记录
     * @return 结果
     */
    @Override
    public int updateHomePageReview(HomePageReview homePageReview) {
        return homePageReviewMapper.updateHomePageReview(homePageReview);
    }

    /**
     * 批量删除审核状态记录
     *
     * @param homePageReviewIds 需要删除的审核状态记录主键
     * @return 结果
     */
    @Override
    public int deleteHomePageReviewByHomePageReviewIds(String homePageReviewIds) {
        return homePageReviewMapper.deleteHomePageReviewByHomePageReviewIds(Convert.toStrArray(homePageReviewIds));
    }

    /**
     * 删除审核状态记录信息
     *
     * @param homePageReviewId 审核状态记录主键
     * @return 结果
     */
    @Override
    public int deleteHomePageReviewByHomePageReviewId(Long homePageReviewId) {
        return homePageReviewMapper.deleteHomePageReviewByHomePageReviewId(homePageReviewId);
    }

    @Override
    @Transactional
    public void updateHomePageReviewRemark(String admissionNo, String medicalHomePageId, String reviewRemark) {
        HomePageReview queryReview = new HomePageReview();
        queryReview.setAdmissionNo(admissionNo);
        queryReview.setMedicalHomePageId(Long.parseLong(medicalHomePageId));
        List<HomePageReview> homePageReviews = homePageReviewMapper.selectHomePageReviewList(queryReview);
        if (!ListUtil.isListEmpty(homePageReviews)) {
            HomePageReview homePageReview = homePageReviews.get(0);
            //记录审阅历史
            HomePageReviewHis homePageReviewHis = new HomePageReviewHis();
            BeanUtils.copyProperties(homePageReviews, homePageReviewHis);
            homePageReviewHisMapper.insertHomePageReviewHis(homePageReviewHis);
            //修改审阅备注
            homePageReview.setReviewReason(reviewRemark);
            homePageReviewMapper.updateHomePageReview(homePageReview);
        } else {
            //不存在新增审阅
            HomePageReview homePageReview = new HomePageReview();
            homePageReview.setAdmissionNo(admissionNo);
            homePageReview.setMedicalHomePageId(Long.parseLong(medicalHomePageId));
            homePageReview.setReviewReason(reviewRemark);
            homePageReview.setCreateDate(new Date());
            homePageReview.setFlowApplyStaff(BusiConstants.COMMON_STAFF_ID);
            homePageReviewMapper.insertHomePageReview(homePageReview);
        }
    }

    @Override
    public HomePageReview queryHomepageReviewRemark(String admissionNo, String medicalHomePageId) {
        HomePageReview queryReview = new HomePageReview();
        queryReview.setAdmissionNo(admissionNo);
        queryReview.setMedicalHomePageId(Long.parseLong(medicalHomePageId));
        List<HomePageReview> homePageReviews = homePageReviewMapper.selectHomePageReviewList(queryReview);
        if (!ListUtil.isListEmpty(homePageReviews)) {
            HomePageReview homePageReview = homePageReviews.get(0);
            return homePageReview;
        } else {
            return null;
        }
    }
}
