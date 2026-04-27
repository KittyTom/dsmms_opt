package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.MedrecordInhospInfo;

import java.util.List;

/**
 * 病案首页住院相关信息Mapper接口
 *
 * @author Captain
 * @date 2023-05-05
 */
public interface MedrecordInhospInfoMapper {
    /**
     * 查询病案首页住院相关信息
     *
     * @param medrecordInhospInfoId 病案首页住院相关信息主键
     * @return 病案首页住院相关信息
     */
    public MedrecordInhospInfo selectMedrecordInhospInfoByMedrecordInhospInfoId(Long medrecordInhospInfoId);

    /**
     * 查询病案首页住院相关信息列表
     *
     * @param medrecordInhospInfo 病案首页住院相关信息
     * @return 病案首页住院相关信息集合
     */
    public List<MedrecordInhospInfo> selectMedrecordInhospInfoList(MedrecordInhospInfo medrecordInhospInfo);

    /**
     * 新增病案首页住院相关信息
     *
     * @param medrecordInhospInfo 病案首页住院相关信息
     * @return 结果
     */
    public int insertMedrecordInhospInfo(MedrecordInhospInfo medrecordInhospInfo);

    /**
     * 修改病案首页住院相关信息
     *
     * @param medrecordInhospInfo 病案首页住院相关信息
     * @return 结果
     */
    public int updateMedrecordInhospInfo(MedrecordInhospInfo medrecordInhospInfo);

    /**
     * 删除病案首页住院相关信息
     *
     * @param medrecordInhospInfoId 病案首页住院相关信息主键
     * @return 结果
     */
    public int deleteMedrecordInhospInfoByMedrecordInhospInfoId(Long medrecordInhospInfoId);

    /**
     * 批量删除病案首页住院相关信息
     *
     * @param medrecordInhospInfoIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMedrecordInhospInfoByMedrecordInhospInfoIds(String[] medrecordInhospInfoIds);

    /**
     * @description:删除住院信息通过清单流水号
     * @Param : admissionNo
     * @Date: 2023/10/14 23:54
     * @Return: void
     */
    void deleteMedrecordInhospInfoByAdmissionNo(String admissionNo);
}
