package com.org.dsmms.busi.common.service.impl;

import com.org.dsmms.busi.common.domain.InterLogData;
import com.org.dsmms.busi.common.mapper.InterLogDataMapper;
import com.org.dsmms.busi.common.service.IInterLogDataService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 外部系统调用接口日志入参出参Service业务层处理
 *
 * @author Captain
 * @date 2023-09-19
 */
@Service
public class InterLogDataServiceImpl implements IInterLogDataService {
    @Autowired
    private InterLogDataMapper interLogDataMapper;

    /**
     * 查询外部系统调用接口日志入参出参
     *
     * @param interLogId 外部系统调用接口日志入参出参主键
     * @return 外部系统调用接口日志入参出参
     */
    @Override
    public InterLogData selectInterLogDataByInterLogId(Long interLogId) {
        return interLogDataMapper.selectInterLogDataByInterLogId(interLogId);
    }

    /**
     * 查询外部系统调用接口日志入参出参列表
     *
     * @param interLogData 外部系统调用接口日志入参出参
     * @return 外部系统调用接口日志入参出参
     */
    @Override
    public List<InterLogData> selectInterLogDataList(InterLogData interLogData) {
        return interLogDataMapper.selectInterLogDataList(interLogData);
    }

    /**
     * 新增外部系统调用接口日志入参出参
     *
     * @param interLogData 外部系统调用接口日志入参出参
     * @return 结果
     */
    @Override
    public int insertInterLogData(InterLogData interLogData) {
        return interLogDataMapper.insertInterLogData(interLogData);
    }

    /**
     * 修改外部系统调用接口日志入参出参
     *
     * @param interLogData 外部系统调用接口日志入参出参
     * @return 结果
     */
    @Override
    public int updateInterLogData(InterLogData interLogData) {
        return interLogDataMapper.updateInterLogData(interLogData);
    }

    /**
     * 批量删除外部系统调用接口日志入参出参
     *
     * @param interLogIds 需要删除的外部系统调用接口日志入参出参主键
     * @return 结果
     */
    @Override
    public int deleteInterLogDataByInterLogIds(String interLogIds) {
        return interLogDataMapper.deleteInterLogDataByInterLogIds(Convert.toStrArray(interLogIds));
    }

    /**
     * 删除外部系统调用接口日志入参出参信息
     *
     * @param interLogId 外部系统调用接口日志入参出参主键
     * @return 结果
     */
    @Override
    public int deleteInterLogDataByInterLogId(Long interLogId) {
        return interLogDataMapper.deleteInterLogDataByInterLogId(interLogId);
    }
}
