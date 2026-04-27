package com.org.dsmms.busi.kc.mapper;

import com.org.dsmms.busi.kc.domain.N041Operation;

import java.util.List;

/**
 * 出院（在院）患者手术Mapper接口
 *
 * @author Captain
 * @date 2023-12-03
 */
public interface N041OperationMapper {
    /**
     * 查询出院（在院）患者手术
     *
     * @param n041OperationId 出院（在院）患者手术主键
     * @return 出院（在院）患者手术
     */
    public N041Operation selectN041OperationByN041OperationId(Long n041OperationId);

    /**
     * 查询出院（在院）患者手术列表
     *
     * @param n041Operation 出院（在院）患者手术
     * @return 出院（在院）患者手术集合
     */
    public List<N041Operation> selectN041OperationList(N041Operation n041Operation);

    /**
     * 新增出院（在院）患者手术
     *
     * @param n041Operation 出院（在院）患者手术
     * @return 结果
     */
    public int insertN041Operation(N041Operation n041Operation);

    /**
     * 修改出院（在院）患者手术
     *
     * @param n041Operation 出院（在院）患者手术
     * @return 结果
     */
    public int updateN041Operation(N041Operation n041Operation);

    /**
     * 删除出院（在院）患者手术
     *
     * @param n041OperationId 出院（在院）患者手术主键
     * @return 结果
     */
    public int deleteN041OperationByN041OperationId(Long n041OperationId);

    /**
     * 批量删除出院（在院）患者手术
     *
     * @param n041OperationIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteN041OperationByN041OperationIds(String[] n041OperationIds);
}
