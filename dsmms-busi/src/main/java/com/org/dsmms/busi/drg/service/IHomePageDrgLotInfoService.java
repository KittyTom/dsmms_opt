package com.org.dsmms.busi.drg.service;

import com.org.dsmms.busi.dip.vo.invoke.OriginGroupData;
import com.org.dsmms.busi.drg.domain.HomePageDrgLotInfo;
import com.org.dsmms.busi.settl.vo.SettleMentListOverVo;
import com.org.dsmms.common.core.domain.entity.SysDept;

import java.util.List;

/**
 * 病历DRG分组结果Service接口
 *
 * @author Captain
 * @date 2022-12-29
 */
public interface IHomePageDrgLotInfoService {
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
     * 批量删除病历DRG分组结果
     *
     * @param homePageDrgLotInfoIds 需要删除的病历DRG分组结果主键集合
     * @return 结果
     */
    public int deleteHomePageDrgLotInfoByHomePageDrgLotInfoIds(String homePageDrgLotInfoIds);

    /**
     * 删除病历DRG分组结果信息
     *
     * @param homePageDrgLotInfoId 病历DRG分组结果主键
     * @return 结果
     */
    public int deleteHomePageDrgLotInfoByHomePageDrgLotInfoId(Long homePageDrgLotInfoId);

    void selectOverView(SysDept sysDept, SettleMentListOverVo settleMentListOverVo, String time);

    HomePageDrgLotInfo isExist(List<HomePageDrgLotInfo> allHomePageDrgLotInfos, String admissionNo);

    void deleteHomePageDrgLotInfoByAdmission(String admissionNo);

    void addIncomes(HomePageDrgLotInfo homePageDrgLotInfo);

    /**
     * @description: drg部分统计总览优化
     * @Param : homePageDrgLotInfos
     * @Param : settleMentListOverVo
     * @Date: 2023/7/18 16:29
     * @Return: void
     */
    void selectOverView2(List<HomePageDrgLotInfo> homePageDrgLotInfos, SettleMentListOverVo settleMentListOverVo);
/*计算统筹信息外部调用*/
    void addIncomesInvokeUse(HomePageDrgLotInfo homePageDrgLotInfo, OriginGroupData originGroupData);
}
