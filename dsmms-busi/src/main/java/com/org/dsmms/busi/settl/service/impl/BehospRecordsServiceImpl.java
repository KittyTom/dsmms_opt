package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import com.org.dsmms.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.BehospRecordsMapper;
import com.org.dsmms.busi.settl.domain.BehospRecords;
import com.org.dsmms.busi.settl.service.IBehospRecordsService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 入院记录信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class BehospRecordsServiceImpl implements IBehospRecordsService {
    @Autowired
    private BehospRecordsMapper behospRecordsMapper;

    /**
     * 查询入院记录信息
     *
     * @param behospRecordsId 入院记录信息主键
     * @return 入院记录信息
     */
    @Override
    public BehospRecords selectBehospRecordsByBehospRecordsId(Long behospRecordsId) {
        return behospRecordsMapper.selectBehospRecordsByBehospRecordsId(behospRecordsId);
    }

    /**
     * 查询入院记录信息列表
     *
     * @param behospRecords 入院记录信息
     * @return 入院记录信息
     */
    @Override
    public List<BehospRecords> selectBehospRecordsList(BehospRecords behospRecords) {
        return behospRecordsMapper.selectBehospRecordsList(behospRecords);
    }

    /**
     * 新增入院记录信息
     *
     * @param behospRecords 入院记录信息
     * @return 结果
     */
    @Override
    public int insertBehospRecords(BehospRecords behospRecords) {
        behospRecords.setCreateTime(DateUtils.getNowDate());
        return behospRecordsMapper.insertBehospRecords(behospRecords);
    }

    /**
     * 修改入院记录信息
     *
     * @param behospRecords 入院记录信息
     * @return 结果
     */
    @Override
    public int updateBehospRecords(BehospRecords behospRecords) {
        behospRecords.setUpdateTime(DateUtils.getNowDate());
        return behospRecordsMapper.updateBehospRecords(behospRecords);
    }

    /**
     * 批量删除入院记录信息
     *
     * @param behospRecordsIds 需要删除的入院记录信息主键
     * @return 结果
     */
    @Override
    public int deleteBehospRecordsByBehospRecordsIds(String behospRecordsIds) {
        return behospRecordsMapper.deleteBehospRecordsByBehospRecordsIds(Convert.toStrArray(behospRecordsIds));
    }

    /**
     * 删除入院记录信息信息
     *
     * @param behospRecordsId 入院记录信息主键
     * @return 结果
     */
    @Override
    public int deleteBehospRecordsByBehospRecordsId(Long behospRecordsId) {
        return behospRecordsMapper.deleteBehospRecordsByBehospRecordsId(behospRecordsId);
    }
}
