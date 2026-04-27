package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.VerifCodeBatchDetail;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 数据编码校验结果明细Mapper接口
 *
 * @author Captain
 * @date 2023-04-10
 */
public interface VerifCodeBatchDetailMapper {
    /**
     * 查询数据编码校验结果明细
     *
     * @param verifCodeBatchDetailId 数据编码校验结果明细主键
     * @return 数据编码校验结果明细
     */
    public VerifCodeBatchDetail selectVerifCodeBatchDetailByVerifCodeBatchDetailId(Long verifCodeBatchDetailId);

    /**
     * 查询数据编码校验结果明细列表
     *
     * @param verifCodeBatchDetail 数据编码校验结果明细
     * @return 数据编码校验结果明细集合
     */
    public List<VerifCodeBatchDetail> selectVerifCodeBatchDetailList(VerifCodeBatchDetail verifCodeBatchDetail);

    /**
     * 新增数据编码校验结果明细
     *
     * @param verifCodeBatchDetail 数据编码校验结果明细
     * @return 结果
     */
    public int insertVerifCodeBatchDetail(VerifCodeBatchDetail verifCodeBatchDetail);

    /**
     * 修改数据编码校验结果明细
     *
     * @param verifCodeBatchDetail 数据编码校验结果明细
     * @return 结果
     */
    public int updateVerifCodeBatchDetail(VerifCodeBatchDetail verifCodeBatchDetail);

    /**
     * 删除数据编码校验结果明细
     *
     * @param verifCodeBatchDetailId 数据编码校验结果明细主键
     * @return 结果
     */
    public int deleteVerifCodeBatchDetailByVerifCodeBatchDetailId(Long verifCodeBatchDetailId);

    /**
     * 批量删除数据编码校验结果明细
     *
     * @param verifCodeBatchDetailIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteVerifCodeBatchDetailByVerifCodeBatchDetailIds(String[] verifCodeBatchDetailIds);

    /**
     * @description:编码部分问题分布分析整表
     * @Param :
     * @Date: 2023/5/6 17:43
     * @Return: List<Map < String, String>>
     */
    List<Map<String, Object>> selectCodeProblemAnalyse();

    /**
     * @description:
     * @Param : date
     * @Param : dateNew
     * @Param : deptCode
     * @Param : deptName
     * @Date: 2023/7/10 16:45
     * @Return: List<Map < String, Object>>
     */
    List<Map<String, Object>> selectCodeProblemAnalyse2(@Param("date") String date, @Param("dateNew") String dateNew, @Param("deptCode") String deptCode, @Param("deptName") String deptName);
}
