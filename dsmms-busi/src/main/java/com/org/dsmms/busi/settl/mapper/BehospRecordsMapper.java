package com.org.dsmms.busi.settl.mapper;

import java.util.List;

import com.org.dsmms.busi.settl.domain.BehospRecords;

/**
 * 入院记录信息Mapper接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface BehospRecordsMapper {
    /**
     * 查询入院记录信息
     *
     * @param behospRecordsId 入院记录信息主键
     * @return 入院记录信息
     */
    public BehospRecords selectBehospRecordsByBehospRecordsId(Long behospRecordsId);

    /**
     * 查询入院记录信息列表
     *
     * @param behospRecords 入院记录信息
     * @return 入院记录信息集合
     */
    public List<BehospRecords> selectBehospRecordsList(BehospRecords behospRecords);

    /**
     * 新增入院记录信息
     *
     * @param behospRecords 入院记录信息
     * @return 结果
     */
    public int insertBehospRecords(BehospRecords behospRecords);

    /**
     * 修改入院记录信息
     *
     * @param behospRecords 入院记录信息
     * @return 结果
     */
    public int updateBehospRecords(BehospRecords behospRecords);

    /**
     * 删除入院记录信息
     *
     * @param behospRecordsId 入院记录信息主键
     * @return 结果
     */
    public int deleteBehospRecordsByBehospRecordsId(Long behospRecordsId);

    /**
     * 批量删除入院记录信息
     *
     * @param behospRecordsIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBehospRecordsByBehospRecordsIds(String[] behospRecordsIds);
}
