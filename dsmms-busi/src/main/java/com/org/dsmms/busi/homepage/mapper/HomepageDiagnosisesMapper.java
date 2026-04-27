package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.HomepageDiagnosises;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 病案首页诊断信息Mapper接口
 *
 * @author Captain
 * @date 2023-09-05
 */
public interface HomepageDiagnosisesMapper {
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
     * 删除病案首页诊断信息
     *
     * @param homepageDiagnosisId 病案首页诊断信息主键
     * @return 结果
     */
    public int deleteHomepageDiagnosisesByHomepageDiagnosisId(Long homepageDiagnosisId);

    /**
     * 批量删除病案首页诊断信息
     *
     * @param homepageDiagnosisIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteHomepageDiagnosisesByHomepageDiagnosisIds(String[] homepageDiagnosisIds);

    /**
     * @description:删除原有诊断信息
     * @Param : admissionNo
     * @Date: 2023/10/20 14:54
     * @Return: void
     */
    void deleteHomepageDiagnosisesByAdmissionNo(@Param("admissionNo") String admissionNo);
}
