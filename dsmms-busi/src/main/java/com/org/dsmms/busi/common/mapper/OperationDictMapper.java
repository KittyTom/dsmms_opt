package com.org.dsmms.busi.common.mapper;

import java.util.List;

import com.org.dsmms.busi.common.domain.OperationDict;
import org.apache.ibatis.annotations.Param;

/**
 * 手术编码对照Mapper接口
 *
 * @author Captain
 * @date 2022-11-19
 */
public interface OperationDictMapper {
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
     * 删除手术编码对照
     *
     * @param operationDictId 手术编码对照主键
     * @return 结果
     */
    public int deleteOperationDictByOperationDictId(Long operationDictId);

    /**
     * 批量删除手术编码对照
     *
     * @param operationDictIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteOperationDictByOperationDictIds(String[] operationDictIds);

    List<OperationDict> selectByCodeAndName(@Param("operationCode") String code,@Param("operationName") String name);

    void updateOperationDictByCodeAndName(@Param("operationCode") String operationCode, @Param("operationName") String operationName);

    List<OperationDict>  selectByOperCodeList(String[] operCodeList);
}
