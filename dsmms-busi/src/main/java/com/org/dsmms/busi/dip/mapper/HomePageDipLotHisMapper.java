package com.org.dsmms.busi.dip.mapper;

import com.org.dsmms.busi.dip.domain.HomePageDipLotHis;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 病历DIP分组结果历史Mapper接口
 *
 * @author Captain
 * @date 2023-03-19
 */
public interface HomePageDipLotHisMapper {
    /**
     * 查询病历DIP分组结果历史
     *
     * @param homePageDipLotHisId 病历DIP分组结果历史主键
     * @return 病历DIP分组结果历史
     */
    public HomePageDipLotHis selectHomePageDipLotHisByHomePageDipLotHisId(Long homePageDipLotHisId);

    /**
     * 查询病历DIP分组结果历史列表
     *
     * @param homePageDipLotHis 病历DIP分组结果历史
     * @return 病历DIP分组结果历史集合
     */
    public List<HomePageDipLotHis> selectHomePageDipLotHisList(HomePageDipLotHis homePageDipLotHis);

    /**
     * 新增病历DIP分组结果历史
     *
     * @param homePageDipLotHis 病历DIP分组结果历史
     * @return 结果
     */
    public int insertHomePageDipLotHis(HomePageDipLotHis homePageDipLotHis);

    /**
     * 修改病历DIP分组结果历史
     *
     * @param homePageDipLotHis 病历DIP分组结果历史
     * @return 结果
     */
    public int updateHomePageDipLotHis(HomePageDipLotHis homePageDipLotHis);

    /**
     * 删除病历DIP分组结果历史
     *
     * @param homePageDipLotHisId 病历DIP分组结果历史主键
     * @return 结果
     */
    public int deleteHomePageDipLotHisByHomePageDipLotHisId(Long homePageDipLotHisId);

    /**
     * 批量删除病历DIP分组结果历史
     *
     * @param homePageDipLotHisIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteHomePageDipLotHisByHomePageDipLotHisIds(String[] homePageDipLotHisIds);

    /**
     * @description:查询历史表
     * @Param : medicalHomepageId
     * @Date: 2023/7/10 15:41
     * @Return: HomePageDipLotHis
     */
    HomePageDipLotHis selectHomePageDipLotHisByHomePageId(@Param("homepageId") long medicalHomepageId);
}
