package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import com.org.dsmms.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.DiagInfoMapper;
import com.org.dsmms.busi.settl.domain.DiagInfo;
import com.org.dsmms.busi.settl.service.IDiagInfoService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 诊断记录信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class DiagInfoServiceImpl implements IDiagInfoService {
    @Autowired
    private DiagInfoMapper diagInfoMapper;

    /**
     * 查询诊断记录信息
     *
     * @param diagInfoId 诊断记录信息主键
     * @return 诊断记录信息
     */
    @Override
    public DiagInfo selectDiagInfoByDiagInfoId(Long diagInfoId) {
        return diagInfoMapper.selectDiagInfoByDiagInfoId(diagInfoId);
    }

    /**
     * 查询诊断记录信息列表
     *
     * @param diagInfo 诊断记录信息
     * @return 诊断记录信息
     */
    @Override
    public List<DiagInfo> selectDiagInfoList(DiagInfo diagInfo) {
        return diagInfoMapper.selectDiagInfoList(diagInfo);
    }

    /**
     * 新增诊断记录信息
     *
     * @param diagInfo 诊断记录信息
     * @return 结果
     */
    @Override
    public int insertDiagInfo(DiagInfo diagInfo) {
        diagInfo.setCreateTime(DateUtils.getNowDate());
        return diagInfoMapper.insertDiagInfo(diagInfo);
    }

    /**
     * 修改诊断记录信息
     *
     * @param diagInfo 诊断记录信息
     * @return 结果
     */
    @Override
    public int updateDiagInfo(DiagInfo diagInfo) {
        diagInfo.setUpdateTime(DateUtils.getNowDate());
        return diagInfoMapper.updateDiagInfo(diagInfo);
    }

    /**
     * 批量删除诊断记录信息
     *
     * @param diagInfoIds 需要删除的诊断记录信息主键
     * @return 结果
     */
    @Override
    public int deleteDiagInfoByDiagInfoIds(String diagInfoIds) {
        return diagInfoMapper.deleteDiagInfoByDiagInfoIds(Convert.toStrArray(diagInfoIds));
    }

    /**
     * 删除诊断记录信息信息
     *
     * @param diagInfoId 诊断记录信息主键
     * @return 结果
     */
    @Override
    public int deleteDiagInfoByDiagInfoId(Long diagInfoId) {
        return diagInfoMapper.deleteDiagInfoByDiagInfoId(diagInfoId);
    }
}
