package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.VerifBatch;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 数据校验结果Mapper接口
 *
 * @author Captain
 * @date 2022-11-17
 */
public interface VerifBatchMapper {
    /**
     * 查询数据校验结果
     *
     * @param verifBatchId 数据校验结果主键
     * @return 数据校验结果
     */
    public VerifBatch selectVerifBatchByVerifBatchId(Long verifBatchId);

    /**
     * 查询数据校验结果列表
     *
     * @param verifBatch 数据校验结果
     * @return 数据校验结果集合
     */
    public List<VerifBatch> selectVerifBatchList(VerifBatch verifBatch);

    /**
     * 新增数据校验结果
     *
     * @param verifBatch 数据校验结果
     * @return 结果
     */
    public int insertVerifBatch(VerifBatch verifBatch);

    /**
     * 修改数据校验结果
     *
     * @param verifBatch 数据校验结果
     * @return 结果
     */
    public int updateVerifBatch(VerifBatch verifBatch);

    /**
     * 删除数据校验结果
     *
     * @param verifBatchId 数据校验结果主键
     * @return 结果
     */
    public int deleteVerifBatchByVerifBatchId(Long verifBatchId);

    /**
     * 批量删除数据校验结果
     *
     * @param verifBatchIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteVerifBatchByVerifBatchIds(String[] verifBatchIds);

    void deleteVerifBatchByObjOtherId(@Param("admissionNo") String admissionNo);

    /**
     * @description: 总览部分质控统计
     * @Param : deptCode
     * @Param : deptName
     * @Param : date
     * @Param :dateNew
     * @Date: 2023/7/18 16:42
     * @Return: List<VerifBatch>
     */
    List<VerifBatch> selectVerifBatchListByMedicalHomepage(@Param("deptCode") String deptCode, @Param("deptName") String deptName, @Param("unusualFlag") String unusualFlag, @Param("date") String date, @Param("dateNew") String dateNew);
}
