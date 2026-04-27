package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.VerifBatchHis;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 数据校验结果历史Mapper接口
 *
 * @author Captain
 * @date 2023-03-04
 */
public interface VerifBatchHisMapper {
    /**
     * 查询数据校验结果历史
     *
     * @param verifBatchHisId 数据校验结果历史主键
     * @return 数据校验结果历史
     */
    public VerifBatchHis selectVerifBatchHisByVerifBatchHisId(Long verifBatchHisId);

    /**
     * 查询数据校验结果历史列表
     *
     * @param verifBatchHis 数据校验结果历史
     * @return 数据校验结果历史集合
     */
    public List<VerifBatchHis> selectVerifBatchHisList(VerifBatchHis verifBatchHis);

    /**
     * 新增数据校验结果历史
     *
     * @param verifBatchHis 数据校验结果历史
     * @return 结果
     */
    public int insertVerifBatchHis(VerifBatchHis verifBatchHis);

    /**
     * 修改数据校验结果历史
     *
     * @param verifBatchHis 数据校验结果历史
     * @return 结果
     */
    public int updateVerifBatchHis(VerifBatchHis verifBatchHis);

    /**
     * 删除数据校验结果历史
     *
     * @param verifBatchHisId 数据校验结果历史主键
     * @return 结果
     */
    public int deleteVerifBatchHisByVerifBatchHisId(Long verifBatchHisId);

    /**
     * 批量删除数据校验结果历史
     *
     * @param verifBatchHisIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteVerifBatchHisByVerifBatchHisIds(String[] verifBatchHisIds);

    void deleteVerifBatchByObjOtherId(@Param("admissionNo") String admissionNo);
}
