package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import com.org.dsmms.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.VisitInfoMapper;
import com.org.dsmms.busi.settl.domain.VisitInfo;
import com.org.dsmms.busi.settl.service.IVisitInfoService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 就诊基本信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class VisitInfoServiceImpl implements IVisitInfoService {
    @Autowired
    private VisitInfoMapper visitInfoMapper;

    /**
     * 查询就诊基本信息
     *
     * @param visitInfoId 就诊基本信息主键
     * @return 就诊基本信息
     */
    @Override
    public VisitInfo selectVisitInfoByVisitInfoId(Long visitInfoId) {
        return visitInfoMapper.selectVisitInfoByVisitInfoId(visitInfoId);
    }

    /**
     * 查询就诊基本信息列表
     *
     * @param visitInfo 就诊基本信息
     * @return 就诊基本信息
     */
    @Override
    public List<VisitInfo> selectVisitInfoList(VisitInfo visitInfo) {
        return visitInfoMapper.selectVisitInfoList(visitInfo);
    }

    /**
     * 新增就诊基本信息
     *
     * @param visitInfo 就诊基本信息
     * @return 结果
     */
    @Override
    public int insertVisitInfo(VisitInfo visitInfo) {
        visitInfo.setCreateTime(DateUtils.getNowDate());
        return visitInfoMapper.insertVisitInfo(visitInfo);
    }

    /**
     * 修改就诊基本信息
     *
     * @param visitInfo 就诊基本信息
     * @return 结果
     */
    @Override
    public int updateVisitInfo(VisitInfo visitInfo) {
        visitInfo.setUpdateTime(DateUtils.getNowDate());
        return visitInfoMapper.updateVisitInfo(visitInfo);
    }

    /**
     * 批量删除就诊基本信息
     *
     * @param visitInfoIds 需要删除的就诊基本信息主键
     * @return 结果
     */
    @Override
    public int deleteVisitInfoByVisitInfoIds(String visitInfoIds) {
        return visitInfoMapper.deleteVisitInfoByVisitInfoIds(Convert.toStrArray(visitInfoIds));
    }

    /**
     * 删除就诊基本信息信息
     *
     * @param visitInfoId 就诊基本信息主键
     * @return 结果
     */
    @Override
    public int deleteVisitInfoByVisitInfoId(Long visitInfoId) {
        return visitInfoMapper.deleteVisitInfoByVisitInfoId(visitInfoId);
    }
}
