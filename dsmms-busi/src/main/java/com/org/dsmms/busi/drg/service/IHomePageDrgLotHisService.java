package com.org.dsmms.busi.drg.service;

import com.org.dsmms.busi.drg.domain.HomePageDrgLotHis;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 病历DRG分组结果历史Service接口
 *
 * @author Captain
 * @date 2023-03-19
 */
public interface IHomePageDrgLotHisService {
    /**
     * 查询病历DRG分组结果历史
     *
     * @param homePageDrgLotHisId 病历DRG分组结果历史主键
     * @return 病历DRG分组结果历史
     */
    public HomePageDrgLotHis selectHomePageDrgLotHisByHomePageDrgLotHisId(Long homePageDrgLotHisId);

    /**
     * 查询病历DRG分组结果历史列表
     *
     * @param homePageDrgLotHis 病历DRG分组结果历史
     * @return 病历DRG分组结果历史集合
     */
    public List<HomePageDrgLotHis> selectHomePageDrgLotHisList(HomePageDrgLotHis homePageDrgLotHis);

    /**
     * 新增病历DRG分组结果历史
     *
     * @param homePageDrgLotHis 病历DRG分组结果历史
     * @return 结果
     */
    public int insertHomePageDrgLotHis(HomePageDrgLotHis homePageDrgLotHis);

    /**
     * 修改病历DRG分组结果历史
     *
     * @param homePageDrgLotHis 病历DRG分组结果历史
     * @return 结果
     */
    public int updateHomePageDrgLotHis(HomePageDrgLotHis homePageDrgLotHis);

    /**
     * 批量删除病历DRG分组结果历史
     *
     * @param homePageDrgLotHisIds 需要删除的病历DRG分组结果历史主键集合
     * @return 结果
     */
    public int deleteHomePageDrgLotHisByHomePageDrgLotHisIds(String homePageDrgLotHisIds);

    /**
     * 删除病历DRG分组结果历史信息
     *
     * @param homePageDrgLotHisId 病历DRG分组结果历史主键
     * @return 结果
     */
    public int deleteHomePageDrgLotHisByHomePageDrgLotHisId(Long homePageDrgLotHisId);

    HomePageDrgLotHis selectByMedicalHomePageId(@Param("medicalHomepageId") long medicalHomepageId);
}
