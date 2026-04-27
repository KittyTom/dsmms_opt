package com.org.dsmms.busi.common.service;

import java.util.List;
import java.util.Map;

import com.org.dsmms.busi.common.domain.OperationDict;
import com.org.dsmms.busi.common.vo.exc.OperationDictExc;

/**
 * 手术编码对照Service接口
 *
 * @author Captain
 * @date 2022-11-19
 */
public interface IOperationDictService {
    /**
     * 查询手术编码对照
     *
     * @param operationDictId 手术编码对照主键
     * @return 手术编码对照
     */
    public OperationDict selectOperationDictByOperationDictId(Long operationDictId);

    /**
     * 查询手术编码对照列表
     *
     * @param operationDict 手术编码对照
     * @return 手术编码对照集合
     */
    public List<OperationDict> selectOperationDictList(OperationDict operationDict);

    /**
     * 新增手术编码对照
     *
     * @param operationDict 手术编码对照
     * @return 结果
     */
    public int insertOperationDict(OperationDict operationDict);

    /**
     * 修改手术编码对照
     *
     * @param operationDict 手术编码对照
     * @return 结果
     */
    public int updateOperationDict(OperationDict operationDict);

    /**
     * 批量删除手术编码对照
     *
     * @param operationDictIds 需要删除的手术编码对照主键集合
     * @return 结果
     */
    public int deleteOperationDictByOperationDictIds(String operationDictIds);

    /**
     * 删除手术编码对照信息
     *
     * @param operationDictId 手术编码对照主键
     * @return 结果
     */
    public int deleteOperationDictByOperationDictId(Long operationDictId);

    List<OperationDict> queryByCodeAndName(String operCodes);

    void updateOperationDictByCodeAndName(OperationDict operationDict);

    Map<String, Boolean> getBZMap();

    List<OperationDictExc>  expectRemark(List<OperationDict> operationDictList);
}
