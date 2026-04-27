package com.org.dsmms.busi.common.service.impl;

import com.org.dsmms.busi.common.domain.SysJobBusiHis;
import com.org.dsmms.busi.common.mapper.SysJobBusiHisMapper;
import com.org.dsmms.busi.common.service.ISysJobBusiHisService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 异步调度执行业务数据历史Service业务层处理
 *
 * @author Captain
 * @date 2023-03-02
 */
@Service
public class SysJobBusiHisServiceImpl implements ISysJobBusiHisService {
    @Autowired
    private SysJobBusiHisMapper sysJobBusiHisMapper;

    /**
     * 查询异步调度执行业务数据历史
     *
     * @param sysJobBusiHisId 异步调度执行业务数据历史主键
     * @return 异步调度执行业务数据历史
     */
    @Override
    public SysJobBusiHis selectSysJobBusiHisBySysJobBusiHisId(Long sysJobBusiHisId) {
        return sysJobBusiHisMapper.selectSysJobBusiHisBySysJobBusiHisId(sysJobBusiHisId);
    }

    /**
     * 查询异步调度执行业务数据历史列表
     *
     * @param sysJobBusiHis 异步调度执行业务数据历史
     * @return 异步调度执行业务数据历史
     */
    @Override
    public List<SysJobBusiHis> selectSysJobBusiHisList(SysJobBusiHis sysJobBusiHis) {
        return sysJobBusiHisMapper.selectSysJobBusiHisList(sysJobBusiHis);
    }

    /**
     * 新增异步调度执行业务数据历史
     *
     * @param sysJobBusiHis 异步调度执行业务数据历史
     * @return 结果
     */
    @Override
    public int insertSysJobBusiHis(SysJobBusiHis sysJobBusiHis) {
        return sysJobBusiHisMapper.insertSysJobBusiHis(sysJobBusiHis);
    }

    /**
     * 修改异步调度执行业务数据历史
     *
     * @param sysJobBusiHis 异步调度执行业务数据历史
     * @return 结果
     */
    @Override
    public int updateSysJobBusiHis(SysJobBusiHis sysJobBusiHis) {
        return sysJobBusiHisMapper.updateSysJobBusiHis(sysJobBusiHis);
    }

    /**
     * 批量删除异步调度执行业务数据历史
     *
     * @param sysJobBusiHisIds 需要删除的异步调度执行业务数据历史主键
     * @return 结果
     */
    @Override
    public int deleteSysJobBusiHisBySysJobBusiHisIds(String sysJobBusiHisIds) {
        return sysJobBusiHisMapper.deleteSysJobBusiHisBySysJobBusiHisIds(Convert.toStrArray(sysJobBusiHisIds));
    }

    /**
     * 删除异步调度执行业务数据历史信息
     *
     * @param sysJobBusiHisId 异步调度执行业务数据历史主键
     * @return 结果
     */
    @Override
    public int deleteSysJobBusiHisBySysJobBusiHisId(Long sysJobBusiHisId) {
        return sysJobBusiHisMapper.deleteSysJobBusiHisBySysJobBusiHisId(sysJobBusiHisId);
    }
}
