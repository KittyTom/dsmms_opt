package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import com.org.dsmms.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.ClMdedrecordsDiagMapper;
import com.org.dsmms.busi.settl.domain.ClMdedrecordsDiag;
import com.org.dsmms.busi.settl.service.IClMdedrecordsDiagService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 门诊病历记录诊断Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class ClMdedrecordsDiagServiceImpl implements IClMdedrecordsDiagService {
    @Autowired
    private ClMdedrecordsDiagMapper clMdedrecordsDiagMapper;

    /**
     * 查询门诊病历记录诊断
     *
     * @param clMdedrecordsDiagId 门诊病历记录诊断主键
     * @return 门诊病历记录诊断
     */
    @Override
    public ClMdedrecordsDiag selectClMdedrecordsDiagByClMdedrecordsDiagId(Long clMdedrecordsDiagId) {
        return clMdedrecordsDiagMapper.selectClMdedrecordsDiagByClMdedrecordsDiagId(clMdedrecordsDiagId);
    }

    /**
     * 查询门诊病历记录诊断列表
     *
     * @param clMdedrecordsDiag 门诊病历记录诊断
     * @return 门诊病历记录诊断
     */
    @Override
    public List<ClMdedrecordsDiag> selectClMdedrecordsDiagList(ClMdedrecordsDiag clMdedrecordsDiag) {
        return clMdedrecordsDiagMapper.selectClMdedrecordsDiagList(clMdedrecordsDiag);
    }

    /**
     * 新增门诊病历记录诊断
     *
     * @param clMdedrecordsDiag 门诊病历记录诊断
     * @return 结果
     */
    @Override
    public int insertClMdedrecordsDiag(ClMdedrecordsDiag clMdedrecordsDiag) {
        clMdedrecordsDiag.setCreateTime(DateUtils.getNowDate());
        return clMdedrecordsDiagMapper.insertClMdedrecordsDiag(clMdedrecordsDiag);
    }

    /**
     * 修改门诊病历记录诊断
     *
     * @param clMdedrecordsDiag 门诊病历记录诊断
     * @return 结果
     */
    @Override
    public int updateClMdedrecordsDiag(ClMdedrecordsDiag clMdedrecordsDiag) {
        clMdedrecordsDiag.setUpdateTime(DateUtils.getNowDate());
        return clMdedrecordsDiagMapper.updateClMdedrecordsDiag(clMdedrecordsDiag);
    }

    /**
     * 批量删除门诊病历记录诊断
     *
     * @param clMdedrecordsDiagIds 需要删除的门诊病历记录诊断主键
     * @return 结果
     */
    @Override
    public int deleteClMdedrecordsDiagByClMdedrecordsDiagIds(String clMdedrecordsDiagIds) {
        return clMdedrecordsDiagMapper.deleteClMdedrecordsDiagByClMdedrecordsDiagIds(Convert.toStrArray(clMdedrecordsDiagIds));
    }

    /**
     * 删除门诊病历记录诊断信息
     *
     * @param clMdedrecordsDiagId 门诊病历记录诊断主键
     * @return 结果
     */
    @Override
    public int deleteClMdedrecordsDiagByClMdedrecordsDiagId(Long clMdedrecordsDiagId) {
        return clMdedrecordsDiagMapper.deleteClMdedrecordsDiagByClMdedrecordsDiagId(clMdedrecordsDiagId);
    }
}
