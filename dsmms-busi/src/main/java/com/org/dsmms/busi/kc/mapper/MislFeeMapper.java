package com.org.dsmms.busi.kc.mapper;

import com.org.dsmms.busi.kc.domain.MislFee;

import java.util.List;

/**
 * 参保人员住院费用信息Mapper接口
 *
 * @author Captain
 * @date 2022-11-08
 */
public interface MislFeeMapper {
    /**
     * 查询参保人员住院费用信息
     *
     * @param mislFeeId 参保人员住院费用信息主键
     * @return 参保人员住院费用信息
     */
    public MislFee selectMislFeeByMislFeeId(Long mislFeeId);

    /**
     * 查询参保人员住院费用信息列表
     *
     * @param mislFee 参保人员住院费用信息
     * @return 参保人员住院费用信息集合
     */
    public List<MislFee> selectMislFeeList(MislFee mislFee);

    /**
     * 新增参保人员住院费用信息
     *
     * @param mislFee 参保人员住院费用信息
     * @return 结果
     */
    public int insertMislFee(MislFee mislFee);

    /**
     * 修改参保人员住院费用信息
     *
     * @param mislFee 参保人员住院费用信息
     * @return 结果
     */
    public int updateMislFee(MislFee mislFee);

    /**
     * 删除参保人员住院费用信息
     *
     * @param mislFeeId 参保人员住院费用信息主键
     * @return 结果
     */
    public int deleteMislFeeByMislFeeId(Long mislFeeId);

    /**
     * 批量删除参保人员住院费用信息
     *
     * @param mislFeeIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMislFeeByMislFeeIds(String[] mislFeeIds);
}
