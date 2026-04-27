package com.org.dsmms.busi.settl.mapper;

import java.util.List;

import com.org.dsmms.busi.settl.domain.BehospFeeDetail;

/**
 * 住院收费记录信息Mapper接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface BehospFeeDetailMapper {
    /**
     * 查询住院收费记录信息
     *
     * @param behospFeeDetailId 住院收费记录信息主键
     * @return 住院收费记录信息
     */
    public BehospFeeDetail selectBehospFeeDetailByBehospFeeDetailId(Long behospFeeDetailId);

    /**
     * 查询住院收费记录信息列表
     *
     * @param behospFeeDetail 住院收费记录信息
     * @return 住院收费记录信息集合
     */
    public List<BehospFeeDetail> selectBehospFeeDetailList(BehospFeeDetail behospFeeDetail);

    /**
     * 新增住院收费记录信息
     *
     * @param behospFeeDetail 住院收费记录信息
     * @return 结果
     */
    public int insertBehospFeeDetail(BehospFeeDetail behospFeeDetail);

    /**
     * 修改住院收费记录信息
     *
     * @param behospFeeDetail 住院收费记录信息
     * @return 结果
     */
    public int updateBehospFeeDetail(BehospFeeDetail behospFeeDetail);

    /**
     * 删除住院收费记录信息
     *
     * @param behospFeeDetailId 住院收费记录信息主键
     * @return 结果
     */
    public int deleteBehospFeeDetailByBehospFeeDetailId(Long behospFeeDetailId);

    /**
     * 批量删除住院收费记录信息
     *
     * @param behospFeeDetailIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBehospFeeDetailByBehospFeeDetailIds(String[] behospFeeDetailIds);
}
