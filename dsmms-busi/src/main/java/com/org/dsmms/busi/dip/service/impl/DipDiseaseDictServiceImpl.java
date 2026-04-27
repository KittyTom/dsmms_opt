package com.org.dsmms.busi.dip.service.impl;

import com.org.dsmms.busi.dip.domain.DipDiseaseDict;
import com.org.dsmms.busi.dip.mapper.DipDiseaseDictMapper;
import com.org.dsmms.busi.dip.service.IDipDiseaseDictService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * DIP病种库配置信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-13
 */
@Service
public class DipDiseaseDictServiceImpl implements IDipDiseaseDictService {
    @Autowired
    private DipDiseaseDictMapper dipDiseaseDictMapper;

    /**
     * 查询DIP病种库配置信息
     *
     * @param dipDiseaseDictId DIP病种库配置信息主键
     * @return DIP病种库配置信息
     */
    @Override
    public DipDiseaseDict selectDipDiseaseDictByDipDiseaseDictId(Long dipDiseaseDictId) {
        return dipDiseaseDictMapper.selectDipDiseaseDictByDipDiseaseDictId(dipDiseaseDictId);
    }

    /**
     * 查询DIP病种库配置信息列表
     *
     * @param dipDiseaseDict DIP病种库配置信息
     * @return DIP病种库配置信息
     */
    @Override
    public List<DipDiseaseDict> selectDipDiseaseDictList(DipDiseaseDict dipDiseaseDict) {
        return dipDiseaseDictMapper.selectDipDiseaseDictList(dipDiseaseDict);
    }

    /**
     * 新增DIP病种库配置信息
     *
     * @param dipDiseaseDict DIP病种库配置信息
     * @return 结果
     */
    @Override
    public int insertDipDiseaseDict(DipDiseaseDict dipDiseaseDict) {
        return dipDiseaseDictMapper.insertDipDiseaseDict(dipDiseaseDict);
    }

    /**
     * 修改DIP病种库配置信息
     *
     * @param dipDiseaseDict DIP病种库配置信息
     * @return 结果
     */
    @Override
    public int updateDipDiseaseDict(DipDiseaseDict dipDiseaseDict) {
        return dipDiseaseDictMapper.updateDipDiseaseDict(dipDiseaseDict);
    }

    /**
     * 批量删除DIP病种库配置信息
     *
     * @param dipDiseaseDictIds 需要删除的DIP病种库配置信息主键
     * @return 结果
     */
    @Override
    public int deleteDipDiseaseDictByDipDiseaseDictIds(String dipDiseaseDictIds) {
        return dipDiseaseDictMapper.deleteDipDiseaseDictByDipDiseaseDictIds(Convert.toStrArray(dipDiseaseDictIds));
    }

    /**
     * 删除DIP病种库配置信息信息
     *
     * @param dipDiseaseDictId DIP病种库配置信息主键
     * @return 结果
     */
    @Override
    public int deleteDipDiseaseDictByDipDiseaseDictId(Long dipDiseaseDictId) {
        return dipDiseaseDictMapper.deleteDipDiseaseDictByDipDiseaseDictId(dipDiseaseDictId);
    }
}
