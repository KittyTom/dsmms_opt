package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.VerifAuditBatch;
import com.org.dsmms.busi.homepage.vo.HomepageProblemAnalyseRecordVo;
import org.apache.ibatis.annotations.Param;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 数据编码校验结果Mapper接口
 *
 * @author Captain
 * @date 2023-06-08
 */
public interface VerifAuditBatchMapper {
    /**
     * 查询数据编码校验结果
     *
     * @param verifAuditBatchId 数据编码校验结果主键
     * @return 数据编码校验结果
     */
    public VerifAuditBatch selectVerifAuditBatchByVerifAuditBatchId(Long verifAuditBatchId);

    /**
     * 查询数据编码校验结果列表
     *
     * @param verifAuditBatch 数据编码校验结果
     * @return 数据编码校验结果集合
     */
    public List<VerifAuditBatch> selectVerifAuditBatchList(VerifAuditBatch verifAuditBatch);

    /**
     * 新增数据编码校验结果
     *
     * @param verifAuditBatch 数据编码校验结果
     * @return 结果
     */
    public int insertVerifAuditBatch(VerifAuditBatch verifAuditBatch);

    /**
     * 修改数据编码校验结果
     *
     * @param verifAuditBatch 数据编码校验结果
     * @return 结果
     */
    public int updateVerifAuditBatch(VerifAuditBatch verifAuditBatch);

    /**
     * 删除数据编码校验结果
     *
     * @param verifAuditBatchId 数据编码校验结果主键
     * @return 结果
     */
    public int deleteVerifAuditBatchByVerifAuditBatchId(Long verifAuditBatchId);

    /**
     * 批量删除数据编码校验结果
     *
     * @param verifAuditBatchIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteVerifAuditBatchByVerifAuditBatchIds(String[] verifAuditBatchIds);

    /**
     * @description: 查询审核综合结果
     * @Param : deptCode
     * @Param : billDate
     * @Param : dischargeDate
     * @Date: 2023/6/19 14:30
     * @Return: List<VerifAuditBatch>
     */
    List<VerifAuditBatch> selectVerifAuditBatchListAndDetail(@Param("deptId") String deptId, @Param("billDate") String billDate, @Param("billDateNew") String billDateNew, @Param("dischargeDate") String dischargeDate, @Param("dischargeDateNew") String dischargeDateNew);

    /**
     * @description:查询审核综合dip结果
     * @Param : deptId
     * @Param : s
     * @Param : s1
     * @Param : s2
     * @Param : s3
     * @Param : illegalCode
     * @Date: 2023/6/20 13:37
     * @Return: List<VerifAuditBatch>
     */
    List<VerifAuditBatch> selectVerifAuditBatchListAndDetailAndDip(@Param("deptId") String deptId, @Param("billDate") String billDate, @Param("billDateNew") String billDateNew, @Param("dischargeDate") String dischargeDate, @Param("dischargeDateNew") String dischargeDateNew, @Param("illegalCode") String illegalCode);

    /**
     * @description: DRG部分
     * @Param : deptId
     * @Param : billDate
     * @Param : billDateNew
     * @Param : dischargeDate
     * @Param : dischargeDateNew
     * @Param : illegalCode
     * @Date: 2023/9/8 15:21
     * @Return: List<VerifAuditBatch>
     */
    List<VerifAuditBatch> selectVerifAuditBatchListAndDetailAndDrg(@Param("deptId") String deptId, @Param("billDate") String billDate, @Param("billDateNew") String billDateNew, @Param("dischargeDate") String dischargeDate, @Param("dischargeDateNew") String dischargeDateNew, @Param("illegalCode") String illegalCode);

    /**
     * @description: 获取出院时间集合
     * @Param :
     * @Date: 2023/6/21 10:09
     * @Return: List<Date>
     */
    List<Date> selectDischargeDate();

    /**
     * @description: 获取结算时间集合
     * @Param :
     * @Date: 2023/6/21 10:10
     * @Return: List<Date>
     */
    List<Date> selectBillDate();

    /**
     * @description:
     * @Param : date
     * @Param : dateNew
     * @Param : deptCode
     * @Param : deptName
     * @Date: 2023/9/9 14:32
     * @Return: List<Map < String, Object>>
     */
    List<Map<String, Object>> selectAuditProblemAnalyse(@Param("date") String date, @Param("dateNew") String dateNew, @Param("deptCode") String deptCode, @Param("deptName") String deptName);

    /**
     * @description:
     * @Param : ruleDictNbr
     * @Param : deptCode
     * @Param : deptName
     * @Param : date
     * @Param : dateNew
     * @Date: 2023/9/9 14:40
     * @Return: List<HomepageProblemAnalyseRecordVo>
     */
    List<HomepageProblemAnalyseRecordVo> selectVerifAuditBatchByRuleDictNbr(@Param("ruleDictNbr") String ruleDictNbr, @Param("deptCode") String deptCode, @Param("deptName") String deptName, @Param("date") String date, @Param("dateNew") String dateNew);
}
