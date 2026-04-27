package com.org.dsmms.busi.drg.mapper;

import com.org.dsmms.busi.drg.domain.HomePageDrgLotHis;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 病历DRG分组结果历史Mapper接口
 *
 * @author Captain
 * @date 2023-03-19
 */
public interface HomePageDrgLotHisMapper {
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
     * 删除病历DRG分组结果历史
     *
     * @param homePageDrgLotHisId 病历DRG分组结果历史主键
     * @return 结果
     */
    public int deleteHomePageDrgLotHisByHomePageDrgLotHisId(Long homePageDrgLotHisId);

    /**
     * 批量删除病历DRG分组结果历史
     *
     * @param homePageDrgLotHisIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteHomePageDrgLotHisByHomePageDrgLotHisIds(String[] homePageDrgLotHisIds);

    HomePageDrgLotHis selectHomePageDrgLotHisByHomepageId(@Param("medicalHomepageId") long medicalHomepageId);
}
