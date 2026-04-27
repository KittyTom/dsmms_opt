package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.VerifCodeBatch;
import com.org.dsmms.busi.homepage.vo.HomepageProblemAnalyseRecordVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 数据编码校验结果Mapper接口
 *
 * @author Captain
 * @date 2023-04-10
 */
public interface VerifCodeBatchMapper {
    /**
     * 查询数据编码校验结果
     *
     * @param verifCodeBatchId 数据编码校验结果主键
     * @return 数据编码校验结果
     */
    public VerifCodeBatch selectVerifCodeBatchByVerifCodeBatchId(Long verifCodeBatchId);

    /**
     * 查询数据编码校验结果列表
     *
     * @param verifCodeBatch 数据编码校验结果
     * @return 数据编码校验结果集合
     */
    public List<VerifCodeBatch> selectVerifCodeBatchList(VerifCodeBatch verifCodeBatch);

    /**
     * 新增数据编码校验结果
     *
     * @param verifCodeBatch 数据编码校验结果
     * @return 结果
     */
    public int insertVerifCodeBatch(VerifCodeBatch verifCodeBatch);

    /**
     * 修改数据编码校验结果
     *
     * @param verifCodeBatch 数据编码校验结果
     * @return 结果
     */
    public int updateVerifCodeBatch(VerifCodeBatch verifCodeBatch);

    /**
     * 删除数据编码校验结果
     *
     * @param verifCodeBatchId 数据编码校验结果主键
     * @return 结果
     */
    public int deleteVerifCodeBatchByVerifCodeBatchId(Long verifCodeBatchId);

    /**
     * 批量删除数据编码校验结果
     *
     * @param verifCodeBatchIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteVerifCodeBatchByVerifCodeBatchIds(String[] verifCodeBatchIds);

    /**
     * @description: 查询指控下病例列表
     * @Param : ruleDictNbr
     * @Param : deptCode
     * @Param : deptName
     * @Param : s
     * @Param : s1
     * @Date: 2023/7/19 16:27
     * @Return: List<HomepageProblemAnalyseRecordVo>
     */
    List<HomepageProblemAnalyseRecordVo> selectVerifCodeBatchByRuleDictNbr(@Param("ruleDictNbr") String ruleDictNbr, @Param("deptCode") String deptCode, @Param("deptName") String deptName, @Param("date") String date, @Param("dateNew") String dateNew);
}
