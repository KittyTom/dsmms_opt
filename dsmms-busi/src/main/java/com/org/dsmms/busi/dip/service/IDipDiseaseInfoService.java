package com.org.dsmms.busi.dip.service;

import java.util.List;

import com.org.dsmms.busi.dip.domain.DipDiseaseInfo;
import com.org.dsmms.busi.dip.domain.HomePageDipLotInfo;
import com.org.dsmms.busi.dip.vo.invoke.InvokeGroupResult;
import com.org.dsmms.busi.dip.vo.invoke.OriginGroupData;
import com.org.dsmms.busi.model.homepage.vo.MedicalHomePageVo;
import com.org.dsmms.busi.settl.vo.operationAnalysis.DiseaseStructureDisVo;
import io.swagger.models.auth.In;

/**
 * DIP病种配置信息Service接口
 *
 * @author Captain
 * @date 2022-11-11
 */
public interface IDipDiseaseInfoService {
    /**
     * 查询DIP病种配置信息
     *
     * @param dipDiseaseInfoId DIP病种配置信息主键
     * @return DIP病种配置信息
     */
    public DipDiseaseInfo selectDipDiseaseInfoByDipDiseaseInfoId(Long dipDiseaseInfoId);

    /**
     * 查询DIP病种配置信息列表
     *
     * @param dipDiseaseInfo DIP病种配置信息
     * @return DIP病种配置信息集合
     */
    public List<DipDiseaseInfo> selectDipDiseaseInfoList(DipDiseaseInfo dipDiseaseInfo);

    /**
     * 新增DIP病种配置信息
     *
     * @param dipDiseaseInfo DIP病种配置信息
     * @return 结果
     */
    public int insertDipDiseaseInfo(DipDiseaseInfo dipDiseaseInfo);

    /**
     * 修改DIP病种配置信息
     *
     * @param dipDiseaseInfo DIP病种配置信息
     * @return 结果
     */
    public int updateDipDiseaseInfo(DipDiseaseInfo dipDiseaseInfo);

    /**
     * 批量删除DIP病种配置信息
     *
     * @param dipDiseaseInfoIds 需要删除的DIP病种配置信息主键集合
     * @return 结果
     */
    public int deleteDipDiseaseInfoByDipDiseaseInfoIds(String dipDiseaseInfoIds);

    /**
     * 删除DIP病种配置信息信息
     *
     * @param dipDiseaseInfoId DIP病种配置信息主键
     * @return 结果
     */
    public int deleteDipDiseaseInfoByDipDiseaseInfoId(Long dipDiseaseInfoId);

    DipDiseaseInfo judgeByPatientCode(String patientInformationCode);

    /**
     * @description: 计算分组信息保存到数据库
     * @Param : medicalHomePageVo    经过转换的信息对象
     * @Param : type  1000（清单）  2000 病案首页
     * @Date: 2023/4/26 16:26
     * @Return: void
     */
    void judgeByDrgDip(MedicalHomePageVo medicalHomePageVo, Integer type);

    /**
     * @description: 获取dip结果信息
     * @Param : patientInformationCode
     * @Date: 2023/9/19 19:59
     * @Return: DipDiseaseInfo
     */
    DipDiseaseInfo selectDipDiseaseInfoByPatientInfo(String patientInformationCode);

    /**
     * @description:实时计算分组结果
     * @Param : medicalHomePageVo
     * @Param : type
     * @Date: 2023/8/2 16:49
     * @Return: HomePageDipLotInfo
     */
    HomePageDipLotInfo judgeByDrgDipRealTime(MedicalHomePageVo medicalHomePageVo, Integer type);

    /**
     * @description:定时任务接口跑分组
     * @Param : dataKey
     * @Date: 2023/7/14 17:21
     * @Return: void
     */
    void intoDrgDipBymedicalHomePageIdAndAsmission(String dataKey);

    /**
     * @description:外部接口分组调用
     * @Param : originGroupData
     * @Date: 2023/9/19 19:51
     * @Return: InvokeGroupResult
     */
    InvokeGroupResult getGroup(OriginGroupData originGroupData);

    /**
     * @description: 外部接口核心分组逻辑
     * @Param : originGroupData
     * @Date: 2023/9/19 19:55
     * @Return: InvokeGroupResult
     */
    InvokeGroupResult judgeByDrgDipForInvoke(OriginGroupData originGroupData);

    /**
     * @description:获取一级编码
     * @Param : settleType
     * @Date: 2023/11/9 22:33
     * @Return: List<String>
     */
    List<String> selectFirstLevelDirectory(String settleType);

    /**
     * @description:获取二级编码
     * @Param : settleType
     * @Param : firstLevelCode
     * @Date: 2023/11/9 22:40
     * @Return: List<String>
     */
    List<String> selectSecondLevelDirectory(String settleType, String firstLevelCode);

    /**
     * @description:获取三级编码
     * @Param : settleType
     * @Param : secondLevelCode
     * @Date: 2023/11/9 22:40
     * @Return: List<String>
     */
    List<String> selectThirdLevelDirectory(String settleType, String secondLevelCode);

    /**
     * @description:获取病组接口分析视图
     * @Param : unusualFlag
     * @Param : date
     * @Param : dateType
     * @Param : dateName
     * @Param : settleType
     * @Param : firstLevelCode
     * @Param : secondLevelCode
     * @Param : thirdLevelCode
     * @Date: 2023/11/10 11:25
     * @Return: List<DiseaseStructureDisVo>
     */
    List<DiseaseStructureDisVo> selectDiseaseStructureDistribution(String unusualFlag, String date, String dateType, String dateName, String settleType, String firstLevelCode, String secondLevelCode, String thirdLevelCode);
}
