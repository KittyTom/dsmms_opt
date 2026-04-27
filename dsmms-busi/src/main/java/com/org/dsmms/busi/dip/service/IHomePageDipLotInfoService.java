package com.org.dsmms.busi.dip.service;

import com.org.dsmms.busi.dip.domain.HomePageDipLotHis;
import com.org.dsmms.busi.dip.domain.HomePageDipLotInfo;
import com.org.dsmms.busi.dip.vo.invoke.OriginGroupData;
import com.org.dsmms.busi.drg.domain.HomePageDrgLotHis;
import com.org.dsmms.busi.drg.domain.HomePageDrgLotInfo;
import com.org.dsmms.busi.homepage.vo.SimulatedListVo;
import com.org.dsmms.busi.homepage.vo.exc.HomepageListDetailBasicsVoExc;
import com.org.dsmms.busi.homepage.vo.exc.SettlementListDetailVoExc;
import com.org.dsmms.busi.model.homepage.vo.HomePageDiagExtdVo;
import com.org.dsmms.busi.settl.vo.SettleMentListOverVo;
import com.org.dsmms.busi.settl.vo.exc.ListOperationVoExc1;
import com.org.dsmms.common.core.domain.entity.SysDept;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * 病历DIP分组结果Service接口
 *
 * @author Captain
 * @date 2022-11-13
 */
public interface IHomePageDipLotInfoService {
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
     * 批量删除病历DIP分组结果
     *
     * @param homePageDipLotIds 需要删除的病历DIP分组结果主键集合
     * @return 结果
     */
    public int deleteHomePageDipLotInfoByHomePageDipLotIds(String homePageDipLotIds);

    /**
     * 删除病历DIP分组结果信息
     *
     * @param homePageDipLotId 病历DIP分组结果主键
     * @return 结果
     */
    public int deleteHomePageDipLotInfoByHomePageDipLotId(Long homePageDipLotId);

    /**
     * @description:查询规则详情接口
     * @Param : medicalHomePageId
     * @Param : homePageDipLotId
     * @Param : admissionNo
     * @Date: 2023/10/17 9:51
     * @Return: HomePageDipLotInfo
     */
    HomePageDipLotInfo queryByCondition(String medicalHomePageId, String homePageDipLotId, String admissionNo);

    /**
     * @description:dip部分统筹统计
     * @Param : sysDept
     * @Param : settleMentListOverVo
     * @Param : time
     * @Date: 2023/7/18 16:11
     * @Return: void
     */
    void selectOverView(SysDept sysDept, SettleMentListOverVo settleMentListOverVo, String time);

    /**
     * @description:替换分组结果位置，方便统计
     * @Param : homePageDrgLotInfo
     * @Date: 2023/7/18 15:37
     * @Return: HomePageDipLotInfo
     */
    HomePageDipLotInfo copyDRG(HomePageDrgLotInfo homePageDrgLotInfo);

    HomePageDipLotInfo isExist(List<HomePageDipLotInfo> allHomePageDipLotInfos, String admissionNo);

    /**
     * @description:清单首页用分组结果
     * @Param : settlementListDetailVoExc
     * @Date: 2023/10/1 22:47
     * @Return: HomePageDipLotInfo
     */
    HomePageDipLotInfo tranSettleMentToMedicalHomePage(SettlementListDetailVoExc settlementListDetailVoExc);

    void deleteHomePageDipLotInfoByAdmission(String admissionNo);

    /**
     * @description:添加统筹基金信息
     * @Param : homePageDipLotInfo
     * @Date: 2023/10/17 10:41
     * @Return: void
     */
    void addIncomes(HomePageDipLotInfo homePageDipLotInfo);

    /**
     * @description:进行重新分组的计算
     * @Param : medicalHomePageId
     * @Param : admissionNo
     * @Date: 2023/7/18 3:17
     * @Return: void
     */
    void dealDipDrgResult(String medicalHomePageId, String admissionNo, Integer medicalType);

    BigDecimal calculateFeeRatio(HomePageDipLotInfo homePageDipLotInfo);

    void insertDipDrgSysBusiJob();

    HomePageDipLotHis copyDRGHis(HomePageDrgLotHis homePageDrgLotHis);

    /**
     * @description:查找模拟入组分析列表
     * @Param : type
     * @Date: 2023/7/17 19:10
     * @Return: List<SimulatedListVo>
     */
    List<SimulatedListVo> querySimulatedList(String type);

    /**
     * @description: 国临版替换为医保版本的接口
     * @Param : homePageDiagExtdVo  诊断列表
     * @Param : listOperations  手术列表
     * @Return: Map<String, List>  两个列表，对应诊断（diag）和手术（oper）
     */
    Map<String, List> dealDiagAndOperToYB(List<HomePageDiagExtdVo> homePageDiagExtdVos, List<ListOperationVoExc1> listOperations);

    /**
     * @description:病案首页用实时计算分组结果，但不保存
     * @Param : homepageListDetailBasicsVoExc
     * @Date: 2023/4/26 15:33
     * @Return: HomePageDipLotInfo
     */
    HomePageDipLotInfo tranHomepageListDetailBasics(HomepageListDetailBasicsVoExc homepageListDetailBasicsVoExc);

    /**
     * @description:优化版本模拟入组接口
     * @Param : type
     * @Date: 2023/7/18 15:40
     * @Return: List<SimulatedListVo>
     */
    List<SimulatedListVo> querySimulatedList2(String type);

    /**
     * @description:优化dip分组结果配置
     * @Param : homePageDipLotInfos
     * @Param : settleMentListOverVo
     * @Date: 2023/7/18 16:26
     * @Return: void
     */
    void selectOverView2(List<HomePageDipLotInfo> homePageDipLotInfos, SettleMentListOverVo settleMentListOverVo);

    /**
     * @description: 计算统筹信息
     * @Param : homePageDipLotInfo
     * @Param : originGroupData
     * @Date: 2023/10/25 11:36
     * @Return: void
     */
    void addIncomesInvokeUse(HomePageDipLotInfo homePageDipLotInfo, OriginGroupData originGroupData);

    /**
     * @description:
     * @Param : type
     * @Date: 2024/1/8 17:06
     * @Return: List<SimulatedListVo>
     */
    List<SimulatedListVo> querySimulatedList3(String type);
}
