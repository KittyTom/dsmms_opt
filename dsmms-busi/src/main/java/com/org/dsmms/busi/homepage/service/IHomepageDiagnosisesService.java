package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.HomepageDiagnosises;
import com.org.dsmms.busi.homepage.domain.MedicalHomePage;
import com.org.dsmms.busi.model.homepage.vo.HomePageDiagExtdVo;

import java.util.List;

/**
 * 病案首页诊断信息Service接口
 *
 * @author Captain
 * @date 2023-09-05
 */
public interface IHomepageDiagnosisesService {
    /**
     * 查询病案首页诊断信息
     *
     * @param homepageDiagnosisId 病案首页诊断信息主键
     * @return 病案首页诊断信息
     */
    public HomepageDiagnosises selectHomepageDiagnosisesByHomepageDiagnosisId(Long homepageDiagnosisId);

    /**
     * 查询病案首页诊断信息列表
     *
     * @param homepageDiagnosises 病案首页诊断信息
     * @return 病案首页诊断信息集合
     */
    public List<HomepageDiagnosises> selectHomepageDiagnosisesList(HomepageDiagnosises homepageDiagnosises);

    /**
     * 新增病案首页诊断信息
     *
     * @param homepageDiagnosises 病案首页诊断信息
     * @return 结果
     */
    public int insertHomepageDiagnosises(HomepageDiagnosises homepageDiagnosises);

    /**
     * 修改病案首页诊断信息
     *
     * @param homepageDiagnosises 病案首页诊断信息
     * @return 结果
     */
    public int updateHomepageDiagnosises(HomepageDiagnosises homepageDiagnosises);

    /**
     * 批量删除病案首页诊断信息
     *
     * @param homepageDiagnosisIds 需要删除的病案首页诊断信息主键集合
     * @return 结果
     */
    public int deleteHomepageDiagnosisesByHomepageDiagnosisIds(String homepageDiagnosisIds);

    /**
     * 删除病案首页诊断信息信息
     *
     * @param homepageDiagnosisId 病案首页诊断信息主键
     * @return 结果
     */
    public int deleteHomepageDiagnosisesByHomepageDiagnosisId(Long homepageDiagnosisId);

    /**
     * @description:获取诊断数据
     * @Param : admissionNo
     * @Date: 2023/10/17 15:29
     * @Return: List<HomePageDiagExtdVo>
     */
    List<HomePageDiagExtdVo> getHomePageDiagExtdVo(String admissionNo);

    /**
     * @description:修改诊断数据
     * @Param : homePageDiagExtdVos
     * @Param : medicalHomePage
     * @Date: 2023/10/17 15:46
     * @Return: void
     */
    void updateHomepageDiagnosisesVo(List<HomePageDiagExtdVo> homePageDiagExtdVos, MedicalHomePage medicalHomePage);

    /**
     * @description:删除诊断信息
     * @Param : admissionNo
     * @Date: 2023/10/20 15:07
     * @Return: void
     */
    void deleteHomepageDiagnosisByAdmissionNo(String admissionNo);
}
