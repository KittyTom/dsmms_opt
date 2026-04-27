package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.MedrecordInhospInfoHis;

import java.util.List;

/**
 * 病案首页住院相关信息历史Mapper接口
 *
 * @author Captain
 * @date 2023-05-05
 */
public interface MedrecordInhospInfoHisMapper {
    /**
     * 查询病案首页住院相关信息历史
     *
     * @param medrecordInhospInfoHisId 病案首页住院相关信息历史主键
     * @return 病案首页住院相关信息历史
     */
    public MedrecordInhospInfoHis selectMedrecordInhospInfoHisByMedrecordInhospInfoHisId(Long medrecordInhospInfoHisId);

    /**
     * 查询病案首页住院相关信息历史列表
     *
     * @param medrecordInhospInfoHis 病案首页住院相关信息历史
     * @return 病案首页住院相关信息历史集合
     */
    public List<MedrecordInhospInfoHis> selectMedrecordInhospInfoHisList(MedrecordInhospInfoHis medrecordInhospInfoHis);

    /**
     * 新增病案首页住院相关信息历史
     *
     * @param medrecordInhospInfoHis 病案首页住院相关信息历史
     * @return 结果
     */
    public int insertMedrecordInhospInfoHis(MedrecordInhospInfoHis medrecordInhospInfoHis);

    /**
     * 修改病案首页住院相关信息历史
     *
     * @param medrecordInhospInfoHis 病案首页住院相关信息历史
     * @return 结果
     */
    public int updateMedrecordInhospInfoHis(MedrecordInhospInfoHis medrecordInhospInfoHis);

    /**
     * 删除病案首页住院相关信息历史
     *
     * @param medrecordInhospInfoHisId 病案首页住院相关信息历史主键
     * @return 结果
     */
    public int deleteMedrecordInhospInfoHisByMedrecordInhospInfoHisId(Long medrecordInhospInfoHisId);

    /**
     * 批量删除病案首页住院相关信息历史
     *
     * @param medrecordInhospInfoHisIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMedrecordInhospInfoHisByMedrecordInhospInfoHisIds(String[] medrecordInhospInfoHisIds);
}
