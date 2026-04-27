package com.org.dsmms.busi.common.service.impl;

import com.org.dsmms.busi.common.domain.InterLogDataHis;
import com.org.dsmms.busi.common.mapper.InterLogDataHisMapper;
import com.org.dsmms.busi.common.service.IInterLogDataHisService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 外部系统调用接口日志入参出参历史Service业务层处理
 *
 * @author Captain
 * @date 2023-09-19
 */
@Service
public class InterLogDataHisServiceImpl implements IInterLogDataHisService {
    @Autowired
    private InterLogDataHisMapper interLogDataHisMapper;

    /**
     * 查询外部系统调用接口日志入参出参历史
     *
     * @param interLogHisId 外部系统调用接口日志入参出参历史主键
     * @return 外部系统调用接口日志入参出参历史
     */
    @Override
    public InterLogDataHis selectInterLogDataHisByInterLogHisId(Long interLogHisId) {
        return interLogDataHisMapper.selectInterLogDataHisByInterLogHisId(interLogHisId);
    }

    /**
     * 查询外部系统调用接口日志入参出参历史列表
     *
     * @param interLogDataHis 外部系统调用接口日志入参出参历史
     * @return 外部系统调用接口日志入参出参历史
     */
    @Override
    public List<InterLogDataHis> selectInterLogDataHisList(InterLogDataHis interLogDataHis) {
        return interLogDataHisMapper.selectInterLogDataHisList(interLogDataHis);
    }

    /**
     * 新增外部系统调用接口日志入参出参历史
     *
     * @param interLogDataHis 外部系统调用接口日志入参出参历史
     * @return 结果
     */
    @Override
    public int insertInterLogDataHis(InterLogDataHis interLogDataHis) {
        return interLogDataHisMapper.insertInterLogDataHis(interLogDataHis);
    }

    /**
     * 修改外部系统调用接口日志入参出参历史
     *
     * @param interLogDataHis 外部系统调用接口日志入参出参历史
     * @return 结果
     */
    @Override
    public int updateInterLogDataHis(InterLogDataHis interLogDataHis) {
        return interLogDataHisMapper.updateInterLogDataHis(interLogDataHis);
    }

    /**
     * 批量删除外部系统调用接口日志入参出参历史
     *
     * @param interLogHisIds 需要删除的外部系统调用接口日志入参出参历史主键
     * @return 结果
     */
    @Override
    public int deleteInterLogDataHisByInterLogHisIds(String interLogHisIds) {
        return interLogDataHisMapper.deleteInterLogDataHisByInterLogHisIds(Convert.toStrArray(interLogHisIds));
    }

    /**
     * 删除外部系统调用接口日志入参出参历史信息
     *
     * @param interLogHisId 外部系统调用接口日志入参出参历史主键
     * @return 结果
     */
    @Override
    public int deleteInterLogDataHisByInterLogHisId(Long interLogHisId) {
        return interLogDataHisMapper.deleteInterLogDataHisByInterLogHisId(interLogHisId);
    }
}
