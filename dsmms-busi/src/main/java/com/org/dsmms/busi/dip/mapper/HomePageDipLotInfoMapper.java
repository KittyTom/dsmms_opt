package com.org.dsmms.busi.dip.mapper;

import com.org.dsmms.busi.dip.domain.HomePageDipLotInfo;
import com.org.dsmms.busi.homepage.po.SimulatedPo;
import org.apache.ibatis.annotations.Param;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

/**
 * 病历DIP分组结果Mapper接口
 *
 * @author Captain
 * @date 2022-11-13
 */
public interface HomePageDipLotInfoMapper {
    /**
     * 查询病历DIP分组结果
     *
     * @param homePageDipLotId 病历DIP分组结果主键
     * @return 病历DIP分组结果
     */
    public HomePageDipLotInfo selectHomePageDipLotInfoByHomePageDipLotId(Long homePageDipLotId);

    /**
     * 查询病历DIP分组结果列表
     *
     * @param homePageDipLotInfo 病历DIP分组结果
     * @return 病历DIP分组结果集合
     */
    public List<HomePageDipLotInfo> selectHomePageDipLotInfoList(HomePageDipLotInfo homePageDipLotInfo);

    /**
     * 新增病历DIP分组结果
     *
     * @param homePageDipLotInfo 病历DIP分组结果
     * @return 结果
     */
    public int insertHomePageDipLotInfo(HomePageDipLotInfo homePageDipLotInfo);

    /**
     * 修改病历DIP分组结果
     *
     * @param homePageDipLotInfo 病历DIP分组结果
     * @return 结果
     */
    public int updateHomePageDipLotInfo(HomePageDipLotInfo homePageDipLotInfo);

    /**
     * 删除病历DIP分组结果
     *
     * @param homePageDipLotId 病历DIP分组结果主键
     * @return 结果
     */
    public int deleteHomePageDipLotInfoByHomePageDipLotId(Long homePageDipLotId);

    /**
     * 批量删除病历DIP分组结果
     *
     * @param homePageDipLotIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteHomePageDipLotInfoByHomePageDipLotIds(String[] homePageDipLotIds);

    public HomePageDipLotInfo selectByMedicalHomePageId(@Param("MedicalHomePageId") Long MedicalHomePageId);

    HomePageDipLotInfo selectBySerialNo(@Param("serialNo") String serialNo);

    void deleteHomePageDipLotInfoByAdmission(@Param("admission") String admissionNo);

    /**
     * @description:
     * @Param :
     * @Date: 2024/1/8 17:08
     * @Return: List<SimulatedPo>
     */
    List<SimulatedPo> selectSimulatePo();
}
