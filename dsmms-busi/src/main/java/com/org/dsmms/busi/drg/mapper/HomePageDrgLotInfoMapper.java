package com.org.dsmms.busi.drg.mapper;

import com.org.dsmms.busi.drg.domain.HomePageDrgLotInfo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 病历DRG分组结果Mapper接口
 *
 * @author Captain
 * @date 2022-12-29
 */
public interface HomePageDrgLotInfoMapper {
    /**
     * 查询病历DRG分组结果
     *
     * @param homePageDrgLotInfoId 病历DRG分组结果主键
     * @return 病历DRG分组结果
     */
    public HomePageDrgLotInfo selectHomePageDrgLotInfoByHomePageDrgLotInfoId(Long homePageDrgLotInfoId);

    /**
     * 查询病历DRG分组结果列表
     *
     * @param homePageDrgLotInfo 病历DRG分组结果
     * @return 病历DRG分组结果集合
     */
    public List<HomePageDrgLotInfo> selectHomePageDrgLotInfoList(HomePageDrgLotInfo homePageDrgLotInfo);

    /**
     * 新增病历DRG分组结果
     *
     * @param homePageDrgLotInfo 病历DRG分组结果
     * @return 结果
     */
    public int insertHomePageDrgLotInfo(HomePageDrgLotInfo homePageDrgLotInfo);

    /**
     * 修改病历DRG分组结果
     *
     * @param homePageDrgLotInfo 病历DRG分组结果
     * @return 结果
     */
    public int updateHomePageDrgLotInfo(HomePageDrgLotInfo homePageDrgLotInfo);

    /**
     * 删除病历DRG分组结果
     *
     * @param homePageDrgLotInfoId 病历DRG分组结果主键
     * @return 结果
     */
    public int deleteHomePageDrgLotInfoByHomePageDrgLotInfoId(Long homePageDrgLotInfoId);

    /**
     * 批量删除病历DRG分组结果
     *
     * @param homePageDrgLotInfoIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteHomePageDrgLotInfoByHomePageDrgLotInfoIds(String[] homePageDrgLotInfoIds);

    void deleteHomePageDrgLotInfoByAdmission(@Param("admission") String admissionNo);
}
