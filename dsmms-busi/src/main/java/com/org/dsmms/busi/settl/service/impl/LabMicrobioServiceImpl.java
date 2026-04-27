package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import com.org.dsmms.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.LabMicrobioMapper;
import com.org.dsmms.busi.settl.domain.LabMicrobio;
import com.org.dsmms.busi.settl.service.ILabMicrobioService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 微生物检验记录Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class LabMicrobioServiceImpl implements ILabMicrobioService {
    @Autowired
    private LabMicrobioMapper labMicrobioMapper;

    /**
     * 查询微生物检验记录
     *
     * @param labMicrobioId 微生物检验记录主键
     * @return 微生物检验记录
     */
    @Override
    public LabMicrobio selectLabMicrobioByLabMicrobioId(Long labMicrobioId) {
        return labMicrobioMapper.selectLabMicrobioByLabMicrobioId(labMicrobioId);
    }

    /**
     * 查询微生物检验记录列表
     *
     * @param labMicrobio 微生物检验记录
     * @return 微生物检验记录
     */
    @Override
    public List<LabMicrobio> selectLabMicrobioList(LabMicrobio labMicrobio) {
        return labMicrobioMapper.selectLabMicrobioList(labMicrobio);
    }

    /**
     * 新增微生物检验记录
     *
     * @param labMicrobio 微生物检验记录
     * @return 结果
     */
    @Override
    public int insertLabMicrobio(LabMicrobio labMicrobio) {
        labMicrobio.setCreateTime(DateUtils.getNowDate());
        return labMicrobioMapper.insertLabMicrobio(labMicrobio);
    }

    /**
     * 修改微生物检验记录
     *
     * @param labMicrobio 微生物检验记录
     * @return 结果
     */
    @Override
    public int updateLabMicrobio(LabMicrobio labMicrobio) {
        labMicrobio.setUpdateTime(DateUtils.getNowDate());
        return labMicrobioMapper.updateLabMicrobio(labMicrobio);
    }

    /**
     * 批量删除微生物检验记录
     *
     * @param labMicrobioIds 需要删除的微生物检验记录主键
     * @return 结果
     */
    @Override
    public int deleteLabMicrobioByLabMicrobioIds(String labMicrobioIds) {
        return labMicrobioMapper.deleteLabMicrobioByLabMicrobioIds(Convert.toStrArray(labMicrobioIds));
    }

    /**
     * 删除微生物检验记录信息
     *
     * @param labMicrobioId 微生物检验记录主键
     * @return 结果
     */
    @Override
    public int deleteLabMicrobioByLabMicrobioId(Long labMicrobioId) {
        return labMicrobioMapper.deleteLabMicrobioByLabMicrobioId(labMicrobioId);
    }
}
