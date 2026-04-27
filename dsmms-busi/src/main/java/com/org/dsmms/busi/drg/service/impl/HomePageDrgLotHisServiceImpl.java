package com.org.dsmms.busi.drg.service.impl;

import com.org.dsmms.busi.drg.domain.HomePageDrgLotHis;
import com.org.dsmms.busi.drg.mapper.HomePageDrgLotHisMapper;
import com.org.dsmms.busi.drg.service.IHomePageDrgLotHisService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 病历DRG分组结果历史Service业务层处理
 *
 * @author Captain
 * @date 2023-03-19
 */
@Service
public class HomePageDrgLotHisServiceImpl implements IHomePageDrgLotHisService {
    @Autowired
    private HomePageDrgLotHisMapper homePageDrgLotHisMapper;

    /**
     * 查询病历DRG分组结果历史
     *
     * @param homePageDrgLotHisId 病历DRG分组结果历史主键
     * @return 病历DRG分组结果历史
     */
    @Override
    public HomePageDrgLotHis selectHomePageDrgLotHisByHomePageDrgLotHisId(Long homePageDrgLotHisId) {
        return homePageDrgLotHisMapper.selectHomePageDrgLotHisByHomePageDrgLotHisId(homePageDrgLotHisId);
    }

    /**
     * 查询病历DRG分组结果历史列表
     *
     * @param homePageDrgLotHis 病历DRG分组结果历史
     * @return 病历DRG分组结果历史
     */
    @Override
    public List<HomePageDrgLotHis> selectHomePageDrgLotHisList(HomePageDrgLotHis homePageDrgLotHis) {
        return homePageDrgLotHisMapper.selectHomePageDrgLotHisList(homePageDrgLotHis);
    }

    /**
     * 新增病历DRG分组结果历史
     *
     * @param homePageDrgLotHis 病历DRG分组结果历史
     * @return 结果
     */
    @Override
    public int insertHomePageDrgLotHis(HomePageDrgLotHis homePageDrgLotHis) {
        return homePageDrgLotHisMapper.insertHomePageDrgLotHis(homePageDrgLotHis);
    }

    /**
     * 修改病历DRG分组结果历史
     *
     * @param homePageDrgLotHis 病历DRG分组结果历史
     * @return 结果
     */
    @Override
    public int updateHomePageDrgLotHis(HomePageDrgLotHis homePageDrgLotHis) {
        return homePageDrgLotHisMapper.updateHomePageDrgLotHis(homePageDrgLotHis);
    }

    /**
     * 批量删除病历DRG分组结果历史
     *
     * @param homePageDrgLotHisIds 需要删除的病历DRG分组结果历史主键
     * @return 结果
     */
    @Override
    public int deleteHomePageDrgLotHisByHomePageDrgLotHisIds(String homePageDrgLotHisIds) {
        return homePageDrgLotHisMapper.deleteHomePageDrgLotHisByHomePageDrgLotHisIds(Convert.toStrArray(homePageDrgLotHisIds));
    }

    /**
     * 删除病历DRG分组结果历史信息
     *
     * @param homePageDrgLotHisId 病历DRG分组结果历史主键
     * @return 结果
     */
    @Override
    public int deleteHomePageDrgLotHisByHomePageDrgLotHisId(Long homePageDrgLotHisId) {
        return homePageDrgLotHisMapper.deleteHomePageDrgLotHisByHomePageDrgLotHisId(homePageDrgLotHisId);
    }

    @Override
    public HomePageDrgLotHis selectByMedicalHomePageId(long medicalHomepageId) {
        return homePageDrgLotHisMapper.selectHomePageDrgLotHisByHomepageId(medicalHomepageId);
    }
}
