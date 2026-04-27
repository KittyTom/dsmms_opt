package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.VerifAuditBatch;
import com.org.dsmms.busi.homepage.vo.audit.fee.VerifAuditFeeDetailVo;
import com.org.dsmms.busi.homepage.vo.audit.fee.VerifAuditIllFeeDoctorPicVo;
import com.org.dsmms.busi.homepage.vo.audit.fee.VerifAuditIllFeePicVo;
import com.org.dsmms.busi.homepage.vo.audit.fee.VerifAuditIllegalNameFeeListVo;
import com.org.dsmms.busi.homepage.vo.audit.problem.*;
import com.org.dsmms.busi.settl.vo.DateVo;

import java.util.List;
import java.util.Map;

/**
 * 数据编码校验结果Service接口
 *
 * @author Captain
 * @date 2023-06-08
 */
public interface IVerifAuditBatchService {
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
     * 批量删除数据编码校验结果
     *
     * @param verifAuditBatchIds 需要删除的数据编码校验结果主键集合
     * @return 结果
     */
    public int deleteVerifAuditBatchByVerifAuditBatchIds(String verifAuditBatchIds);

    /**
     * 删除数据编码校验结果信息
     *
     * @param verifAuditBatchId 数据编码校验结果主键
     * @return 结果
     */
    public int deleteVerifAuditBatchByVerifAuditBatchId(Long verifAuditBatchId);

    /**
     * @description: 查询审核质控管理综合对象
     * @Param : deptCode
     * @Param : billDate
     * @Param : dischargeDate
     * @Date: 2023/6/19 14:19
     * @Return: VerifAuditCompreVo
     */
    VerifAuditCompreVo selectVerifAuditBatchCompre(String deptCode, String billDate, String dischargeDate, String dateType);

    /**
     * @description: 查询审核问题列表
     * @Param : deptId
     * @Param : billDate
     * @Param : dischargeDate
     * @Param : dateType
     * @Date: 2023/6/19 17:07
     * @Return: VerifAuditCompreVo
     */
    List<VerifAuditProblemListVo> selectVerifProblemList(String deptId, String billDate, String dischargeDate, String dateType);

    /**
     * @description: 查询违规问题分布分析（违规问题）
     * @Param : deptId
     * @Param : billDate
     * @Param : dischargeDate
     * @Param : dateType
     * @Date: 2023/6/19 19:12
     * @Return: VerifAuditProblemDetailVo
     */
    VerifAuditProblemDetailVo selectAuditProblemDetail(String deptId, String billDate, String dischargeDate, String dateType);

    /**
     * @description: 查询违规问题名称列表
     * @Param : deptId
     * @Param : billDate
     * @Param : dischargeDate
     * @Param : dateType
     * @Date: 2023/6/20 11:38
     * @Return: List<VerifAuditIllegalNameListVo>
     */
    List<VerifAuditIllegalNameListVo> selectIllegalNameList(String deptId, String billDate, String dischargeDate, String dateType);

    /**
     * @description: 根据审核结果名称查询病例列表
     * @Param : deptId
     * @Param : billDate
     * @Param : dischargeDate
     * @Param : illegalCode
     * @Param : dateType
     * @Date: 2023/6/20 12:13
     * @Return: List<VerifAuditMedicalList>
     */
    List<VerifAuditMedicalList> selectAuditMedicalList(String deptId, String billDate, String dischargeDate, String illegalCode, String dateType);

    /**
     * @description: 根据id查询审核结果
     * @Param : deptId
     * @Param : billDate
     * @Param : dischargeDate
     * @Param : illegalCode
     * @Param : dateType
     * @Date: 2023/6/20 12:13
     * @Return: List<VerifAuditMedicalList>
     */
    VerifAuditMedicalDetailCalculateVo selectAuditHomepageCalculateDetail(String medicalHomePageId, String admissionNo);

    /**
     * @description:审核用获取所有时间
     * @Param : type
     * @Param : dateName billDate or dischargeDate
     * @Date: 2023/6/21 10:02
     * @Return: DateVo
     */
    DateVo selectAllDate(String type, String dateName);

    /**
     * @description: 查询所有的列表
     * @Param : verifAuditMedicalLists
     * @Date: 2023/6/21 10:26
     * @Return: List<Map < String, String>>
     */
    List<Map<String, String>> queryAllAdmission(List<VerifAuditMedicalList> verifAuditMedicalLists);

    /**
     * @return
     * @description: 查询审核用违规问题趋势图
     * @Param : deptId
     * @Param : s
     * @Param : s1
     * @Param : dateType
     * @Date: 2023/6/25 10:42
     * @Return: List<VerifAuditMedicalList>
     */
    List<VerifAuditIllProblemPicVo> selectIllProblemPic(String deptId, String billDate, String dischargeDate, String dateType);

    /**
     * @description: 查询审核用违规问题排名
     * @Param : deptId
     * @Param : s
     * @Param : s1
     * @Param : dateType
     * @Date: 2023/6/25 11:00
     * @Return: List<VerifAuditIllFeeDoctorPicVo>
     */
    List<VerifAuditIllDoctorPicVo> selectIllDoctorPic(String deptId, String billDate, String dischargeDate, String dateType);

    /**
     * @description: 违规费用分布分析详情查询
     * @Param : deptId
     * @Param : s
     * @Param : s1
     * @Param : dateType
     * @Date: 2023/6/28 14:52
     * @Return: VerifAuditFeeDetailVo
     */
    VerifAuditFeeDetailVo selectAuditFeeDetail(String deptId, String billDate, String dischargeDate, String dateType);

    /**
     * @description:审核用费用趋势图
     * @Param : deptId
     * @Param : s
     * @Param : s1
     * @Param : dateType
     * @Date: 2023/6/28 15:47
     * @Return: List<VerifAuditIllFeePicVo>
     */
    List<VerifAuditIllFeePicVo> selectIllFeePic(String deptId, String billDate, String dischargeDate, String dateType);

    /**
     * @description:审核用违规费用排名图
     * @Param : deptId
     * @Param : s
     * @Param : s1
     * @Param : dateType
     * @Date: 2023/6/28 15:47
     * @Return: List<VerifAuditIllFeePicVo>
     */
    List<VerifAuditIllFeeDoctorPicVo> selectIllFeeDoctorPic(String deptId, String billDate, String dischargeDate, String dateType);

    /**
     * @description:查询审核违规费用名称列表查询
     * @Param : deptId
     * @Param : s
     * @Param : s1
     * @Param : dateType
     * @Date: 2023/6/28 15:54
     * @Return: List<VerifAuditIllegalNameFeeListVo>
     */
    List<VerifAuditIllegalNameFeeListVo> selectIllegalFeeNameList(String deptId, String billDate, String dischargeDate, String dateType);

    /**
     * @description:查询审核违规费用情况列表
     * @Param : deptId
     * @Param : s
     * @Param : s1
     * @Param : dateType
     * @Date: 2023/6/28 16:38
     * @Return: List<VerifAuditFeeDetailListVo>
     */
    List<VerifAuditFeeListVo> selectVerifFeeList(String deptId, String billDate, String dischargeDate, String dateType);
}
