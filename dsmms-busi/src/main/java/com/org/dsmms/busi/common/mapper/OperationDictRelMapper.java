package com.org.dsmms.busi.common.mapper;

import com.org.dsmms.busi.common.domain.OperationDictRel;

import java.util.List;

/**
 * 手术编码对照关系Mapper接口
 *
 * @author Captain
 * @date 2023-04-25
 */
public interface OperationDictRelMapper {
    /**
     * 查询手术编码对照关系
     *
     * @param operationDictRelId 手术编码对照关系主键
     * @return 手术编码对照关系
     */
    public OperationDictRel selectOperationDictRelByOperationDictRelId(Long operationDictRelId);

    /**
     * 查询手术编码对照关系列表
     *
     * @param operationDictRel 手术编码对照关系
     * @return 手术编码对照关系集合
     */
    public List<OperationDictRel> selectOperationDictRelList(OperationDictRel operationDictRel);

    /**
     * 新增手术编码对照关系
     *
     * @param operationDictRel 手术编码对照关系
     * @return 结果
     */
    public int insertOperationDictRel(OperationDictRel operationDictRel);

    /**
     * 修改手术编码对照关系
     *
     * @param operationDictRel 手术编码对照关系
     * @return 结果
     */
    public int updateOperationDictRel(OperationDictRel operationDictRel);

    /**
     * 删除手术编码对照关系
     *
     * @param operationDictRelId 手术编码对照关系主键
     * @return 结果
     */
    public int deleteOperationDictRelByOperationDictRelId(Long operationDictRelId);

    /**
     * 批量删除手术编码对照关系
     *
     * @param operationDictRelIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteOperationDictRelByOperationDictRelIds(String[] operationDictRelIds);

    List<OperationDictRel> selectByOperCodeList(String[] operCodeList);
}
