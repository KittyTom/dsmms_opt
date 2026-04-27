package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.MedrecordPathology;
import com.org.dsmms.busi.homepage.mapper.MedrecordPathologyMapper;
import com.org.dsmms.busi.homepage.service.IMedrecordPathologyService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 病案首页病理信息Service业务层处理
 *
 * @author Captain
 * @date 2023-03-26
 */
@Service
public class MedrecordPathologyServiceImpl implements IMedrecordPathologyService {
    @Autowired
    private MedrecordPathologyMapper medrecordPathologyMapper;

    /**
     * 查询病案首页病理信息
     *
     * @param medrecordPathologyId 病案首页病理信息主键
     * @return 病案首页病理信息
     */
    @Override
    public MedrecordPathology selectMedrecordPathologyByMedrecordPathologyId(Long medrecordPathologyId) {
        return medrecordPathologyMapper.selectMedrecordPathologyByMedrecordPathologyId(medrecordPathologyId);
    }

    /**
     * 查询病案首页病理信息列表
     *
     * @param medrecordPathology 病案首页病理信息
     * @return 病案首页病理信息
     */
    @Override
    public List<MedrecordPathology> selectMedrecordPathologyList(MedrecordPathology medrecordPathology) {
        return medrecordPathologyMapper.selectMedrecordPathologyList(medrecordPathology);
    }

    /**
     * 新增病案首页病理信息
     *
     * @param medrecordPathology 病案首页病理信息
     * @return 结果
     */
    @Override
    public int insertMedrecordPathology(MedrecordPathology medrecordPathology) {
        return medrecordPathologyMapper.insertMedrecordPathology(medrecordPathology);
    }

    /**
     * 修改病案首页病理信息
     *
     * @param medrecordPathology 病案首页病理信息
     * @return 结果
     */
    @Override
    public int updateMedrecordPathology(MedrecordPathology medrecordPathology) {
        return medrecordPathologyMapper.updateMedrecordPathology(medrecordPathology);
    }

    /**
     * 批量删除病案首页病理信息
     *
     * @param medrecordPathologyIds 需要删除的病案首页病理信息主键
     * @return 结果
     */
    @Override
    public int deleteMedrecordPathologyByMedrecordPathologyIds(String medrecordPathologyIds) {
        return medrecordPathologyMapper.deleteMedrecordPathologyByMedrecordPathologyIds(Convert.toStrArray(medrecordPathologyIds));
    }

    /**
     * 删除病案首页病理信息信息
     *
     * @param medrecordPathologyId 病案首页病理信息主键
     * @return 结果
     */
    @Override
    public int deleteMedrecordPathologyByMedrecordPathologyId(Long medrecordPathologyId) {
        return medrecordPathologyMapper.deleteMedrecordPathologyByMedrecordPathologyId(medrecordPathologyId);
    }
}
