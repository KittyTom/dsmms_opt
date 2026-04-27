package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import com.org.dsmms.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.MdedicalRecordsDiagMapper;
import com.org.dsmms.busi.settl.domain.MdedicalRecordsDiag;
import com.org.dsmms.busi.settl.service.IMdedicalRecordsDiagService;
import com.org.dsmms.common.core.text.Convert;

/**
 * info-病案首页Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class MdedicalRecordsDiagServiceImpl implements IMdedicalRecordsDiagService {
    @Autowired
    private MdedicalRecordsDiagMapper mdedicalRecordsDiagMapper;

    /**
     * 查询info-病案首页
     *
     * @param mdedicalRecordsDiagId info-病案首页主键
     * @return info-病案首页
     */
    @Override
    public MdedicalRecordsDiag selectMdedicalRecordsDiagByMdedicalRecordsDiagId(Long mdedicalRecordsDiagId) {
        return mdedicalRecordsDiagMapper.selectMdedicalRecordsDiagByMdedicalRecordsDiagId(mdedicalRecordsDiagId);
    }

    /**
     * 查询info-病案首页列表
     *
     * @param mdedicalRecordsDiag info-病案首页
     * @return info-病案首页
     */
    @Override
    public List<MdedicalRecordsDiag> selectMdedicalRecordsDiagList(MdedicalRecordsDiag mdedicalRecordsDiag) {
        return mdedicalRecordsDiagMapper.selectMdedicalRecordsDiagList(mdedicalRecordsDiag);
    }

    /**
     * 新增info-病案首页
     *
     * @param mdedicalRecordsDiag info-病案首页
     * @return 结果
     */
    @Override
    public int insertMdedicalRecordsDiag(MdedicalRecordsDiag mdedicalRecordsDiag) {
        mdedicalRecordsDiag.setCreateTime(DateUtils.getNowDate());
        return mdedicalRecordsDiagMapper.insertMdedicalRecordsDiag(mdedicalRecordsDiag);
    }

    /**
     * 修改info-病案首页
     *
     * @param mdedicalRecordsDiag info-病案首页
     * @return 结果
     */
    @Override
    public int updateMdedicalRecordsDiag(MdedicalRecordsDiag mdedicalRecordsDiag) {
        mdedicalRecordsDiag.setUpdateTime(DateUtils.getNowDate());
        return mdedicalRecordsDiagMapper.updateMdedicalRecordsDiag(mdedicalRecordsDiag);
    }

    /**
     * 批量删除info-病案首页
     *
     * @param mdedicalRecordsDiagIds 需要删除的info-病案首页主键
     * @return 结果
     */
    @Override
    public int deleteMdedicalRecordsDiagByMdedicalRecordsDiagIds(String mdedicalRecordsDiagIds) {
        return mdedicalRecordsDiagMapper.deleteMdedicalRecordsDiagByMdedicalRecordsDiagIds(Convert.toStrArray(mdedicalRecordsDiagIds));
    }

    /**
     * 删除info-病案首页信息
     *
     * @param mdedicalRecordsDiagId info-病案首页主键
     * @return 结果
     */
    @Override
    public int deleteMdedicalRecordsDiagByMdedicalRecordsDiagId(Long mdedicalRecordsDiagId) {
        return mdedicalRecordsDiagMapper.deleteMdedicalRecordsDiagByMdedicalRecordsDiagId(mdedicalRecordsDiagId);
    }
}
