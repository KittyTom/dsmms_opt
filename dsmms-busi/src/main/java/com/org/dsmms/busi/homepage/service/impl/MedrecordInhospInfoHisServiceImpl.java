package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.MedrecordInhospInfoHis;
import com.org.dsmms.busi.homepage.mapper.MedrecordInhospInfoHisMapper;
import com.org.dsmms.busi.homepage.service.IMedrecordInhospInfoHisService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 病案首页住院相关信息历史Service业务层处理
 *
 * @author Captain
 * @date 2023-05-05
 */
@Service
public class MedrecordInhospInfoHisServiceImpl implements IMedrecordInhospInfoHisService {
    @Autowired
    private MedrecordInhospInfoHisMapper medrecordInhospInfoHisMapper;

    /**
     * 查询病案首页住院相关信息历史
     *
     * @param medrecordInhospInfoHisId 病案首页住院相关信息历史主键
     * @return 病案首页住院相关信息历史
     */
    @Override
    public MedrecordInhospInfoHis selectMedrecordInhospInfoHisByMedrecordInhospInfoHisId(Long medrecordInhospInfoHisId) {
        return medrecordInhospInfoHisMapper.selectMedrecordInhospInfoHisByMedrecordInhospInfoHisId(medrecordInhospInfoHisId);
    }

    /**
     * 查询病案首页住院相关信息历史列表
     *
     * @param medrecordInhospInfoHis 病案首页住院相关信息历史
     * @return 病案首页住院相关信息历史
     */
    @Override
    public List<MedrecordInhospInfoHis> selectMedrecordInhospInfoHisList(MedrecordInhospInfoHis medrecordInhospInfoHis) {
        return medrecordInhospInfoHisMapper.selectMedrecordInhospInfoHisList(medrecordInhospInfoHis);
    }

    /**
     * 新增病案首页住院相关信息历史
     *
     * @param medrecordInhospInfoHis 病案首页住院相关信息历史
     * @return 结果
     */
    @Override
    public int insertMedrecordInhospInfoHis(MedrecordInhospInfoHis medrecordInhospInfoHis) {
        return medrecordInhospInfoHisMapper.insertMedrecordInhospInfoHis(medrecordInhospInfoHis);
    }

    /**
     * 修改病案首页住院相关信息历史
     *
     * @param medrecordInhospInfoHis 病案首页住院相关信息历史
     * @return 结果
     */
    @Override
    public int updateMedrecordInhospInfoHis(MedrecordInhospInfoHis medrecordInhospInfoHis) {
        return medrecordInhospInfoHisMapper.updateMedrecordInhospInfoHis(medrecordInhospInfoHis);
    }

    /**
     * 批量删除病案首页住院相关信息历史
     *
     * @param medrecordInhospInfoHisIds 需要删除的病案首页住院相关信息历史主键
     * @return 结果
     */
    @Override
    public int deleteMedrecordInhospInfoHisByMedrecordInhospInfoHisIds(String medrecordInhospInfoHisIds) {
        return medrecordInhospInfoHisMapper.deleteMedrecordInhospInfoHisByMedrecordInhospInfoHisIds(Convert.toStrArray(medrecordInhospInfoHisIds));
    }

    /**
     * 删除病案首页住院相关信息历史信息
     *
     * @param medrecordInhospInfoHisId 病案首页住院相关信息历史主键
     * @return 结果
     */
    @Override
    public int deleteMedrecordInhospInfoHisByMedrecordInhospInfoHisId(Long medrecordInhospInfoHisId) {
        return medrecordInhospInfoHisMapper.deleteMedrecordInhospInfoHisByMedrecordInhospInfoHisId(medrecordInhospInfoHisId);
    }
}
