package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.MedrecordPathology;

import java.util.List;

/**
 * 病案首页病理信息Service接口
 *
 * @author Captain
 * @date 2023-03-26
 */
public interface IMedrecordPathologyService {
    /**
     * 查询病案首页病理信息
     *
     * @param medrecordPathologyId 病案首页病理信息主键
     * @return 病案首页病理信息
     */
    public MedrecordPathology selectMedrecordPathologyByMedrecordPathologyId(Long medrecordPathologyId);

    /**
     * 查询病案首页病理信息列表
     *
     * @param medrecordPathology 病案首页病理信息
     * @return 病案首页病理信息集合
     */
    public List<MedrecordPathology> selectMedrecordPathologyList(MedrecordPathology medrecordPathology);

    /**
     * 新增病案首页病理信息
     *
     * @param medrecordPathology 病案首页病理信息
     * @return 结果
     */
    public int insertMedrecordPathology(MedrecordPathology medrecordPathology);

    /**
     * 修改病案首页病理信息
     *
     * @param medrecordPathology 病案首页病理信息
     * @return 结果
     */
    public int updateMedrecordPathology(MedrecordPathology medrecordPathology);

    /**
     * 批量删除病案首页病理信息
     *
     * @param medrecordPathologyIds 需要删除的病案首页病理信息主键集合
     * @return 结果
     */
    public int deleteMedrecordPathologyByMedrecordPathologyIds(String medrecordPathologyIds);

    /**
     * 删除病案首页病理信息信息
     *
     * @param medrecordPathologyId 病案首页病理信息主键
     * @return 结果
     */
    public int deleteMedrecordPathologyByMedrecordPathologyId(Long medrecordPathologyId);
}
