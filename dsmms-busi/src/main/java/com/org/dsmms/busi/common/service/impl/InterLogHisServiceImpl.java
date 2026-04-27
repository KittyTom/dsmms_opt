package com.org.dsmms.busi.common.service.impl;

import com.org.dsmms.busi.common.domain.InterLogHis;
import com.org.dsmms.busi.common.mapper.InterLogHisMapper;
import com.org.dsmms.busi.common.service.IInterLogHisService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 外部系统调用接口日志历史Service业务层处理
 *
 * @author Captain
 * @date 2023-09-19
 */
@Service
public class InterLogHisServiceImpl implements IInterLogHisService {
    @Autowired
    private InterLogHisMapper interLogHisMapper;

    /**
     * 查询外部系统调用接口日志历史
     *
     * @param interLogHisId 外部系统调用接口日志历史主键
     * @return 外部系统调用接口日志历史
     */
    @Override
    public InterLogHis selectInterLogHisByInterLogHisId(Long interLogHisId) {
        return interLogHisMapper.selectInterLogHisByInterLogHisId(interLogHisId);
    }

    /**
     * 查询外部系统调用接口日志历史列表
     *
     * @param interLogHis 外部系统调用接口日志历史
     * @return 外部系统调用接口日志历史
     */
    @Override
    public List<InterLogHis> selectInterLogHisList(InterLogHis interLogHis) {
        return interLogHisMapper.selectInterLogHisList(interLogHis);
    }

    /**
     * 新增外部系统调用接口日志历史
     *
     * @param interLogHis 外部系统调用接口日志历史
     * @return 结果
     */
    @Override
    public int insertInterLogHis(InterLogHis interLogHis) {
        return interLogHisMapper.insertInterLogHis(interLogHis);
    }

    /**
     * 修改外部系统调用接口日志历史
     *
     * @param interLogHis 外部系统调用接口日志历史
     * @return 结果
     */
    @Override
    public int updateInterLogHis(InterLogHis interLogHis) {
        return interLogHisMapper.updateInterLogHis(interLogHis);
    }

    /**
     * 批量删除外部系统调用接口日志历史
     *
     * @param interLogHisIds 需要删除的外部系统调用接口日志历史主键
     * @return 结果
     */
    @Override
    public int deleteInterLogHisByInterLogHisIds(String interLogHisIds) {
        return interLogHisMapper.deleteInterLogHisByInterLogHisIds(Convert.toStrArray(interLogHisIds));
    }

    /**
     * 删除外部系统调用接口日志历史信息
     *
     * @param interLogHisId 外部系统调用接口日志历史主键
     * @return 结果
     */
    @Override
    public int deleteInterLogHisByInterLogHisId(Long interLogHisId) {
        return interLogHisMapper.deleteInterLogHisByInterLogHisId(interLogHisId);
    }
}
