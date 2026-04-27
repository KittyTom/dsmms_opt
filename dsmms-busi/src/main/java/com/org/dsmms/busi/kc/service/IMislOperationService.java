package com.org.dsmms.busi.kc.service;

import com.org.dsmms.busi.kc.domain.MislOperation;

import java.util.List;

/**
 * 参保人员住院操作信息Service接口
 *
 * @author Captain
 * @date 2022-11-08
 */
public interface IMislOperationService {
    /**
     * 查询参保人员住院操作信息
     *
     * @param mislOperationId 参保人员住院操作信息主键
     * @return 参保人员住院操作信息
     */
    public MislOperation selectMislOperationByMislOperationId(Long mislOperationId);

    /**
     * 查询参保人员住院操作信息列表
     *
     * @param mislOperation 参保人员住院操作信息
     * @return 参保人员住院操作信息集合
     */
    public List<MislOperation> selectMislOperationList(MislOperation mislOperation);

    /**
     * 新增参保人员住院操作信息
     *
     * @param mislOperation 参保人员住院操作信息
     * @return 结果
     */
    public int insertMislOperation(MislOperation mislOperation);

    /**
     * 修改参保人员住院操作信息
     *
     * @param mislOperation 参保人员住院操作信息
     * @return 结果
     */
    public int updateMislOperation(MislOperation mislOperation);

    /**
     * 批量删除参保人员住院操作信息
     *
     * @param mislOperationIds 需要删除的参保人员住院操作信息主键集合
     * @return 结果
     */
    public int deleteMislOperationByMislOperationIds(String mislOperationIds);

    /**
     * 删除参保人员住院操作信息信息
     *
     * @param mislOperationId 参保人员住院操作信息主键
     * @return 结果
     */
    public int deleteMislOperationByMislOperationId(Long mislOperationId);
}
