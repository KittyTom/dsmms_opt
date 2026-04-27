package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import com.org.dsmms.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.BehospRecordsDiagMapper;
import com.org.dsmms.busi.settl.domain.BehospRecordsDiag;
import com.org.dsmms.busi.settl.service.IBehospRecordsDiagService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 入院记录诊断Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class BehospRecordsDiagServiceImpl implements IBehospRecordsDiagService {
    @Autowired
    private BehospRecordsDiagMapper behospRecordsDiagMapper;

    /**
     * 查询入院记录诊断
     *
     * @param behospRecordsDiagId 入院记录诊断主键
     * @return 入院记录诊断
     */
    @Override
    public BehospRecordsDiag selectBehospRecordsDiagByBehospRecordsDiagId(Long behospRecordsDiagId) {
        return behospRecordsDiagMapper.selectBehospRecordsDiagByBehospRecordsDiagId(behospRecordsDiagId);
    }

    /**
     * 查询入院记录诊断列表
     *
     * @param behospRecordsDiag 入院记录诊断
     * @return 入院记录诊断
     */
    @Override
    public List<BehospRecordsDiag> selectBehospRecordsDiagList(BehospRecordsDiag behospRecordsDiag) {
        return behospRecordsDiagMapper.selectBehospRecordsDiagList(behospRecordsDiag);
    }

    /**
     * 新增入院记录诊断
     *
     * @param behospRecordsDiag 入院记录诊断
     * @return 结果
     */
    @Override
    public int insertBehospRecordsDiag(BehospRecordsDiag behospRecordsDiag) {
        behospRecordsDiag.setCreateTime(DateUtils.getNowDate());
        return behospRecordsDiagMapper.insertBehospRecordsDiag(behospRecordsDiag);
    }

    /**
     * 修改入院记录诊断
     *
     * @param behospRecordsDiag 入院记录诊断
     * @return 结果
     */
    @Override
    public int updateBehospRecordsDiag(BehospRecordsDiag behospRecordsDiag) {
        behospRecordsDiag.setUpdateTime(DateUtils.getNowDate());
        return behospRecordsDiagMapper.updateBehospRecordsDiag(behospRecordsDiag);
    }

    /**
     * 批量删除入院记录诊断
     *
     * @param behospRecordsDiagIds 需要删除的入院记录诊断主键
     * @return 结果
     */
    @Override
    public int deleteBehospRecordsDiagByBehospRecordsDiagIds(String behospRecordsDiagIds) {
        return behospRecordsDiagMapper.deleteBehospRecordsDiagByBehospRecordsDiagIds(Convert.toStrArray(behospRecordsDiagIds));
    }

    /**
     * 删除入院记录诊断信息
     *
     * @param behospRecordsDiagId 入院记录诊断主键
     * @return 结果
     */
    @Override
    public int deleteBehospRecordsDiagByBehospRecordsDiagId(Long behospRecordsDiagId) {
        return behospRecordsDiagMapper.deleteBehospRecordsDiagByBehospRecordsDiagId(behospRecordsDiagId);
    }
}
