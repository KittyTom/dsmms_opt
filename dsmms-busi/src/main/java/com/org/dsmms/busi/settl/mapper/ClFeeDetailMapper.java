package com.org.dsmms.busi.settl.mapper;

import java.util.List;

import com.org.dsmms.busi.settl.domain.ClFeeDetail;

/**
 * 门诊收费记录信息Mapper接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface ClFeeDetailMapper {
    /**
     * 查询门诊收费记录信息
     *
     * @param clFeeDetailId 门诊收费记录信息主键
     * @return 门诊收费记录信息
     */
    public ClFeeDetail selectClFeeDetailByClFeeDetailId(Long clFeeDetailId);

    /**
     * 查询门诊收费记录信息列表
     *
     * @param clFeeDetail 门诊收费记录信息
     * @return 门诊收费记录信息集合
     */
    public List<ClFeeDetail> selectClFeeDetailList(ClFeeDetail clFeeDetail);

    /**
     * 新增门诊收费记录信息
     *
     * @param clFeeDetail 门诊收费记录信息
     * @return 结果
     */
    public int insertClFeeDetail(ClFeeDetail clFeeDetail);

    /**
     * 修改门诊收费记录信息
     *
     * @param clFeeDetail 门诊收费记录信息
     * @return 结果
     */
    public int updateClFeeDetail(ClFeeDetail clFeeDetail);

    /**
     * 删除门诊收费记录信息
     *
     * @param clFeeDetailId 门诊收费记录信息主键
     * @return 结果
     */
    public int deleteClFeeDetailByClFeeDetailId(Long clFeeDetailId);

    /**
     * 批量删除门诊收费记录信息
     *
     * @param clFeeDetailIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteClFeeDetailByClFeeDetailIds(String[] clFeeDetailIds);
}
