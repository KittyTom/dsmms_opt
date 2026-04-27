package com.org.dsmms.busi.dip.service.impl;

import com.org.dsmms.busi.dip.domain.HomePageDipLotHis;
import com.org.dsmms.busi.dip.mapper.HomePageDipLotHisMapper;
import com.org.dsmms.busi.dip.service.IHomePageDipLotHisService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 病历DIP分组结果历史Service业务层处理
 *
 * @author Captain
 * @date 2023-03-19
 */
@Service
public class HomePageDipLotHisServiceImpl implements IHomePageDipLotHisService {
    @Autowired
    private HomePageDipLotHisMapper homePageDipLotHisMapper;

    /**
     * 查询病历DIP分组结果历史
     *
     * @param homePageDipLotHisId 病历DIP分组结果历史主键
     * @return 病历DIP分组结果历史
     */
    @Override
    public HomePageDipLotHis selectHomePageDipLotHisByHomePageDipLotHisId(Long homePageDipLotHisId) {
        return homePageDipLotHisMapper.selectHomePageDipLotHisByHomePageDipLotHisId(homePageDipLotHisId);
    }

    /**
     * 查询病历DIP分组结果历史列表
     *
     * @param homePageDipLotHis 病历DIP分组结果历史
     * @return 病历DIP分组结果历史
     */
    @Override
    public List<HomePageDipLotHis> selectHomePageDipLotHisList(HomePageDipLotHis homePageDipLotHis) {
        return homePageDipLotHisMapper.selectHomePageDipLotHisList(homePageDipLotHis);
    }

    /**
     * 新增病历DIP分组结果历史
     *
     * @param homePageDipLotHis 病历DIP分组结果历史
     * @return 结果
     */
    @Override
    public int insertHomePageDipLotHis(HomePageDipLotHis homePageDipLotHis) {
        return homePageDipLotHisMapper.insertHomePageDipLotHis(homePageDipLotHis);
    }

    /**
     * 修改病历DIP分组结果历史
     *
     * @param homePageDipLotHis 病历DIP分组结果历史
     * @return 结果
     */
    @Override
    public int updateHomePageDipLotHis(HomePageDipLotHis homePageDipLotHis) {
        return homePageDipLotHisMapper.updateHomePageDipLotHis(homePageDipLotHis);
    }

    /**
     * 批量删除病历DIP分组结果历史
     *
     * @param homePageDipLotHisIds 需要删除的病历DIP分组结果历史主键
     * @return 结果
     */
    @Override
    public int deleteHomePageDipLotHisByHomePageDipLotHisIds(String homePageDipLotHisIds) {
        return homePageDipLotHisMapper.deleteHomePageDipLotHisByHomePageDipLotHisIds(Convert.toStrArray(homePageDipLotHisIds));
    }

    /**
     * 删除病历DIP分组结果历史信息
     *
     * @param homePageDipLotHisId 病历DIP分组结果历史主键
     * @return 结果
     */
    @Override
    public int deleteHomePageDipLotHisByHomePageDipLotHisId(Long homePageDipLotHisId) {
        return homePageDipLotHisMapper.deleteHomePageDipLotHisByHomePageDipLotHisId(homePageDipLotHisId);
    }

    @Override
    public HomePageDipLotHis selectByMedicalHomePageId(long medicalHomepageId) {
        return homePageDipLotHisMapper.selectHomePageDipLotHisByHomePageId(medicalHomepageId);
    }
}
