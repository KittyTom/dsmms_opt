package com.org.dsmms.busi.homepage.mapper;

import java.util.List;

import com.org.dsmms.busi.homepage.domain.HomepageDiagnosisExtend;
import io.swagger.annotations.ApiModelProperty;
import org.apache.ibatis.annotations.Param;

/**
 * 病案首页诊断信息扩展Mapper接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface HomepageDiagnosisExtendMapper {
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
     * 删除病案首页诊断信息扩展
     *
     * @param homepageDiagnosisExtendId 病案首页诊断信息扩展主键
     * @return 结果
     */
    public int deleteHomepageDiagnosisExtendByHomepageDiagnosisExtendId(Long homepageDiagnosisExtendId);

    /**
     * 批量删除病案首页诊断信息扩展
     *
     * @param homepageDiagnosisExtendIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteHomepageDiagnosisExtendByHomepageDiagnosisExtendIds(String[] homepageDiagnosisExtendIds);


    List<HomepageDiagnosisExtend> selectHomepageDiagnosisExtendByHomePageIdANDAdmissionNo(@Param("admissionNo") String admissionNo);

    /**
     * @description: 通过admission删除所有的诊断信息
     * @Param : admissionNo
     * @Date: 2023/5/22 10:51
     * @Return: void
     */
    void deleteHomepageDiagnosisExtendByAdmission(@Param("admissionNo") String admissionNo);
}
