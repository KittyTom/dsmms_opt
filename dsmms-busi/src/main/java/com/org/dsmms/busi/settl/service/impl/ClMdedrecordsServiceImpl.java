package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import com.org.dsmms.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.ClMdedrecordsMapper;
import com.org.dsmms.busi.settl.domain.ClMdedrecords;
import com.org.dsmms.busi.settl.service.IClMdedrecordsService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 门诊病历记录Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class ClMdedrecordsServiceImpl implements IClMdedrecordsService {
    @Autowired
    private ClMdedrecordsMapper clMdedrecordsMapper;

    /**
     * 查询门诊病历记录
     *
     * @param clMdedrecordsId 门诊病历记录主键
     * @return 门诊病历记录
     */
    @Override
    public ClMdedrecords selectClMdedrecordsByClMdedrecordsId(Long clMdedrecordsId) {
        return clMdedrecordsMapper.selectClMdedrecordsByClMdedrecordsId(clMdedrecordsId);
    }

    /**
     * 查询门诊病历记录列表
     *
     * @param clMdedrecords 门诊病历记录
     * @return 门诊病历记录
     */
    @Override
    public List<ClMdedrecords> selectClMdedrecordsList(ClMdedrecords clMdedrecords) {
        return clMdedrecordsMapper.selectClMdedrecordsList(clMdedrecords);
    }

    /**
     * 新增门诊病历记录
     *
     * @param clMdedrecords 门诊病历记录
     * @return 结果
     */
    @Override
    public int insertClMdedrecords(ClMdedrecords clMdedrecords) {
        clMdedrecords.setCreateTime(DateUtils.getNowDate());
        return clMdedrecordsMapper.insertClMdedrecords(clMdedrecords);
    }

    /**
     * 修改门诊病历记录
     *
     * @param clMdedrecords 门诊病历记录
     * @return 结果
     */
    @Override
    public int updateClMdedrecords(ClMdedrecords clMdedrecords) {
        clMdedrecords.setUpdateTime(DateUtils.getNowDate());
        return clMdedrecordsMapper.updateClMdedrecords(clMdedrecords);
    }

    /**
     * 批量删除门诊病历记录
     *
     * @param clMdedrecordsIds 需要删除的门诊病历记录主键
     * @return 结果
     */
    @Override
    public int deleteClMdedrecordsByClMdedrecordsIds(String clMdedrecordsIds) {
        return clMdedrecordsMapper.deleteClMdedrecordsByClMdedrecordsIds(Convert.toStrArray(clMdedrecordsIds));
    }

    /**
     * 删除门诊病历记录信息
     *
     * @param clMdedrecordsId 门诊病历记录主键
     * @return 结果
     */
    @Override
    public int deleteClMdedrecordsByClMdedrecordsId(Long clMdedrecordsId) {
        return clMdedrecordsMapper.deleteClMdedrecordsByClMdedrecordsId(clMdedrecordsId);
    }
}
