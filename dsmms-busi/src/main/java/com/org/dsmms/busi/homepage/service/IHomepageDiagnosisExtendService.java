package com.org.dsmms.busi.homepage.service;

import java.util.List;

import com.org.dsmms.busi.homepage.domain.HomepageDiagnosisExtend;
import com.org.dsmms.busi.homepage.domain.MedicalHomePage;
import com.org.dsmms.busi.homepage.vo.SettlementListDetailVo;
import com.org.dsmms.busi.homepage.vo.audit.problem.VerifAuditMedicalDetailBasicsVo;
import com.org.dsmms.busi.model.homepage.vo.HomePageDiagExtdVo;

/**
 * 病案首页诊断信息扩展Service接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface IHomepageDiagnosisExtendService {
    /**
     * 查询病案首页诊断信息扩展
     *
     * @param homepageDiagnosisExtendId 病案首页诊断信息扩展主键
     * @return 病案首页诊断信息扩展
     */
    public HomepageDiagnosisExtend selectHomepageDiagnosisExtendByHomepageDiagnosisExtendId(Long homepageDiagnosisExtendId);

    /**
     * 查询病案首页诊断信息扩展列表
     *
     * @param homepageDiagnosisExtend 病案首页诊断信息扩展
     * @return 病案首页诊断信息扩展集合
     */
    public List<HomepageDiagnosisExtend> selectHomepageDiagnosisExtendList(HomepageDiagnosisExtend homepageDiagnosisExtend);

    /**
     * 新增病案首页诊断信息扩展
     *
     * @param homepageDiagnosisExtend 病案首页诊断信息扩展
     * @return 结果
     */
    public int insertHomepageDiagnosisExtend(HomepageDiagnosisExtend homepageDiagnosisExtend);

    /**
     * 修改病案首页诊断信息扩展
     *
     * @param homepageDiagnosisExtend 病案首页诊断信息扩展
     * @return 结果
     */
    public int updateHomepageDiagnosisExtend(HomepageDiagnosisExtend homepageDiagnosisExtend);

    /**
     * 批量删除病案首页诊断信息扩展
     *
     * @param homepageDiagnosisExtendIds 需要删除的病案首页诊断信息扩展主键集合
     * @return 结果
     */
    public int deleteHomepageDiagnosisExtendByHomepageDiagnosisExtendIds(String homepageDiagnosisExtendIds);

    /**
     * 删除病案首页诊断信息扩展信息
     *
     * @param homepageDiagnosisExtendId 病案首页诊断信息扩展主键
     * @return 结果
     */
    public int deleteHomepageDiagnosisExtendByHomepageDiagnosisExtendId(Long homepageDiagnosisExtendId);

    List<HomepageDiagnosisExtend> selectHomepageDiagnosisExtendListByHomePageIdANDAdmissionNo(String admissionNo);

    /**
     * @description: 删除更新前的主要和手术数据
     * @Param : admissionNo
     * @Date: 2023/7/4 14:59
     * @Return: void
     */
    void deleteHomepageDiagnosisExtendByAdmission(String admissionNo);

    /**
     * @description:校验诊断信息
     * @Param : homepageDiagnosisExtend
     * @Date: 2023/10/17 15:48
     * @Return: void
     */
    void checkHomepageDiagnosisExtend(HomepageDiagnosisExtend homepageDiagnosisExtend);

    /**
     * @description: 转移中西医信息位置
     * @Param : homePageDiagExtdVos
     * @Date: 2023/5/10 14:39
     * @Return: List<HomePageDiagExtdVo>
     */
    List<HomePageDiagExtdVo> dealOutPatient(List<HomePageDiagExtdVo> homePageDiagExtdVos, SettlementListDetailVo settlementListDetailVo);

    /**
     * @description: 转移中西医信息位置
     * @Param : homePageDiagExtdVos
     * @Date: 2023/5/10 14:39
     * @Return: List<HomePageDiagExtdVo>
     */
    List<HomePageDiagExtdVo> dealOutPatientAuditUse(List<HomePageDiagExtdVo> homePageDiagExtdVos, VerifAuditMedicalDetailBasicsVo verifAuditMedicalDetailBasicsVo);

    /**
     * @description:检查主要诊断数量
     * @Param : diags
     * @Param : medicalHomePage
     * @Date: 2023/10/17 15:49
     * @Return: void
     */
    public void dealMainDiagCount(List<HomePageDiagExtdVo> diags, MedicalHomePage medicalHomePage);

}
