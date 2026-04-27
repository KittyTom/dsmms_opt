package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.VerifBatchDetail;
import com.org.dsmms.busi.homepage.vo.HomepageProblemAnalyseRecordVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 数据校验规则明细信息Mapper接口
 *
 * @author Captain
 * @date 2022-11-17
 */
public interface VerifBatchDetailMapper {
    /**
     * 查询数据校验规则明细信息
     *
     * @param verifBatchDetailId 数据校验规则明细信息主键
     * @return 数据校验规则明细信息
     */
    public VerifBatchDetail selectVerifBatchDetailByVerifBatchDetailId(Long verifBatchDetailId);

    /**
     * 查询数据校验规则明细信息列表
     *
     * @param verifBatchDetail 数据校验规则明细信息
     * @return 数据校验规则明细信息集合
     */
    public List<VerifBatchDetail> selectVerifBatchDetailList(VerifBatchDetail verifBatchDetail);

    /**
     * 新增数据校验规则明细信息
     *
     * @param verifBatchDetail 数据校验规则明细信息
     * @return 结果
     */
    public int insertVerifBatchDetail(VerifBatchDetail verifBatchDetail);

    /**
     * 修改数据校验规则明细信息
     *
     * @param verifBatchDetail 数据校验规则明细信息
     * @return 结果
     */
    public int updateVerifBatchDetail(VerifBatchDetail verifBatchDetail);

    /**
     * 删除数据校验规则明细信息
     *
     * @param verifBatchDetailId 数据校验规则明细信息主键
     * @return 结果
     */
    public int deleteVerifBatchDetailByVerifBatchDetailId(Long verifBatchDetailId);

    /**
     * 批量删除数据校验规则明细信息
     *
     * @param verifBatchDetailIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteVerifBatchDetailByVerifBatchDetailIds(String[] verifBatchDetailIds);

    void deleteVerifBatchDetailByVerifBatchId(@Param("verifBatchId") Long verifBatchId);

    /**
     * @description: 通过ruleDictNbr筛选
     * @Param : ruleDictNbr
     * @Date: 2023/7/19 16:08
     * @Return: List<VerifBatch>
     */
    List<HomepageProblemAnalyseRecordVo> selectVerifBatchByRuleDictNbr(@Param("ruleDictNbr") String ruleDictNbr, @Param("deptCode") String deptCode, @Param("deptName") String deptName, @Param("date") String date, @Param("dateNew") String dateNew );

    /**
     * @description:统计问题分布分析接口
     * @Param :
     * @Date: 2023/7/10 16:25
     * @Return: List<Map < String, Object>>
     */
    List<Map<String, Object>> selectUnCodeProblemAnalyse();

    /**
     * @description: 查询列表分布分析部分
     * @Param : date
     * @Param : dateNew
     * @Param : deptName
     * @Date: 2023/7/10 16:42
     * @Return: List<Map < String, Object>>
     */
    List<Map<String, Object>> selectUnCodeProblemAnalyse2(@Param("date") String date, @Param("dateNew") String dateNew, @Param("deptCode") String deptCode, @Param("deptName") String deptName);
}
