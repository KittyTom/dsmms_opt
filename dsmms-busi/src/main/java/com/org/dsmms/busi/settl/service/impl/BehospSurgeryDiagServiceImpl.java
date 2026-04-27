package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import com.org.dsmms.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.BehospSurgeryDiagMapper;
import com.org.dsmms.busi.settl.domain.BehospSurgeryDiag;
import com.org.dsmms.busi.settl.service.IBehospSurgeryDiagService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 住院手术记录诊断信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class BehospSurgeryDiagServiceImpl implements IBehospSurgeryDiagService {
    @Autowired
    private BehospSurgeryDiagMapper behospSurgeryDiagMapper;

    /**
     * 查询住院手术记录诊断信息
     *
     * @param behospSurgeryDiagId 住院手术记录诊断信息主键
     * @return 住院手术记录诊断信息
     */
    @Override
    public BehospSurgeryDiag selectBehospSurgeryDiagByBehospSurgeryDiagId(Long behospSurgeryDiagId) {
        return behospSurgeryDiagMapper.selectBehospSurgeryDiagByBehospSurgeryDiagId(behospSurgeryDiagId);
    }

    /**
     * 查询住院手术记录诊断信息列表
     *
     * @param behospSurgeryDiag 住院手术记录诊断信息
     * @return 住院手术记录诊断信息
     */
    @Override
    public List<BehospSurgeryDiag> selectBehospSurgeryDiagList(BehospSurgeryDiag behospSurgeryDiag) {
        return behospSurgeryDiagMapper.selectBehospSurgeryDiagList(behospSurgeryDiag);
    }

    /**
     * 新增住院手术记录诊断信息
     *
     * @param behospSurgeryDiag 住院手术记录诊断信息
     * @return 结果
     */
    @Override
    public int insertBehospSurgeryDiag(BehospSurgeryDiag behospSurgeryDiag) {
        behospSurgeryDiag.setCreateTime(DateUtils.getNowDate());
        return behospSurgeryDiagMapper.insertBehospSurgeryDiag(behospSurgeryDiag);
    }

    /**
     * 修改住院手术记录诊断信息
     *
     * @param behospSurgeryDiag 住院手术记录诊断信息
     * @return 结果
     */
    @Override
    public int updateBehospSurgeryDiag(BehospSurgeryDiag behospSurgeryDiag) {
        behospSurgeryDiag.setUpdateTime(DateUtils.getNowDate());
        return behospSurgeryDiagMapper.updateBehospSurgeryDiag(behospSurgeryDiag);
    }

    /**
     * 批量删除住院手术记录诊断信息
     *
     * @param behospSurgeryDiagIds 需要删除的住院手术记录诊断信息主键
     * @return 结果
     */
    @Override
    public int deleteBehospSurgeryDiagByBehospSurgeryDiagIds(String behospSurgeryDiagIds) {
        return behospSurgeryDiagMapper.deleteBehospSurgeryDiagByBehospSurgeryDiagIds(Convert.toStrArray(behospSurgeryDiagIds));
    }

    /**
     * 删除住院手术记录诊断信息信息
     *
     * @param behospSurgeryDiagId 住院手术记录诊断信息主键
     * @return 结果
     */
    @Override
    public int deleteBehospSurgeryDiagByBehospSurgeryDiagId(Long behospSurgeryDiagId) {
        return behospSurgeryDiagMapper.deleteBehospSurgeryDiagByBehospSurgeryDiagId(behospSurgeryDiagId);
    }
}
