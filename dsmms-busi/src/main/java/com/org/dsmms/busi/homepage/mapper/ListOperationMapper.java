package com.org.dsmms.busi.homepage.mapper;

import java.util.List;

import com.org.dsmms.busi.homepage.domain.ListOperation;
import org.apache.ibatis.annotations.Param;

/**
 * 手术列Mapper接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface ListOperationMapper {
    /**
     * 查询手术列
     *
     * @param listOperationId 手术列主键
     * @return 手术列
     */
    public ListOperation selectListOperationByListOperationId(Long listOperationId);

    /**
     * 查询手术列列表
     *
     * @param listOperation 手术列
     * @return 手术列集合
     */
    public List<ListOperation> selectListOperationList(ListOperation listOperation);

    /**
     * 新增手术列
     *
     * @param listOperation 手术列
     * @return 结果
     */
    public int insertListOperation(ListOperation listOperation);

    /**
     * 修改手术列
     *
     * @param listOperation 手术列
     * @return 结果
     */
    public int updateListOperation(ListOperation listOperation);

    /**
     * 删除手术列
     *
     * @param listOperationId 手术列主键
     * @return 结果
     */
    public int deleteListOperationByListOperationId(Long listOperationId);

    /**
     * 批量删除手术列
     *
     * @param listOperationIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteListOperationByListOperationIds(String[] listOperationIds);

    List<ListOperation> selectListOperationListByHomePageIdANDAdmissionNo(@Param("admissionNo") String admissionNo);

    void deleteListOperationByAdmissionNo(@Param("admissionNo") String admissionNo);
}
