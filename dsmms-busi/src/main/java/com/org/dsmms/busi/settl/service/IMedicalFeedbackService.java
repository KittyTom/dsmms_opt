package com.org.dsmms.busi.settl.service;

import com.github.pagehelper.PageInfo;
import com.org.dsmms.busi.settl.domain.MedicalFeedback;
import com.org.dsmms.busi.settl.vo.DateVo;
import com.org.dsmms.busi.settl.vo.MedicalFeedbackVo;
import com.org.dsmms.busi.settl.vo.SettleMentListOverVo;
import com.org.dsmms.busi.settl.vo.SimulatedVo;
import com.org.dsmms.common.core.domain.entity.SysDept;
import org.apache.ibatis.annotations.Param;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * 医保反馈数据信息Service接口
 *
 * @author Captain
 * @date 2022-12-25
 */
public interface IMedicalFeedbackService {
    /**
     * 查询医保反馈数据信息
     *
     * @param medicalFeedbackId 医保反馈数据信息主键
     * @return 医保反馈数据信息
     */
    public MedicalFeedback selectMedicalFeedbackByMedicalFeedbackId(Long medicalFeedbackId);

    /**
     * 查询医保反馈数据信息列表
     *
     * @param medicalFeedback 医保反馈数据信息
     * @return 医保反馈数据信息集合
     */
    public List<MedicalFeedback> selectMedicalFeedbackList(MedicalFeedback medicalFeedback);

    /**
     * 新增医保反馈数据信息
     *
     * @param medicalFeedback 医保反馈数据信息
     * @return 结果
     */
    public int insertMedicalFeedback(MedicalFeedback medicalFeedback);

    /**
     * 修改医保反馈数据信息
     *
     * @param medicalFeedback 医保反馈数据信息
     * @return 结果
     */
    public int updateMedicalFeedback(MedicalFeedback medicalFeedback);

    /**
     * 批量删除医保反馈数据信息
     *
     * @param medicalFeedbackIds 需要删除的医保反馈数据信息主键集合
     * @return 结果
     */
    public int deleteMedicalFeedbackByMedicalFeedbackIds(String medicalFeedbackIds);

    /**
     * 删除医保反馈数据信息信息
     *
     * @param medicalFeedbackId 医保反馈数据信息主键
     * @return 结果
     */
    public int deleteMedicalFeedbackByMedicalFeedbackId(Long medicalFeedbackId);

    List<MedicalFeedback> selectMedicalFeedbackListBeforeDate(String date);

    /**
     * @description:获取模拟结算信息
     * @Param : dateString
     * @Param : type
     * @Date: 2023/8/2 16:14
     * @Return: List<SimulatedVo>
     */
    List<SimulatedVo> getOverPlan(String dateString, String type);

//    void selectOverView(SysDept sysDept, SettleMentListOverVo settleMentListOverVo, String time);

    /**
     * @description: 根据不同的时间类型查询
     * @Param : type
     * @Date: 2023/6/21 9:36
     * @Return: DateVo
     */
    DateVo selectAllDate(String type, String medicalType, String dateType);

    /**
     * @description:去除医保反馈数据的多余字段
     * @Param : medicalFeedbacks
     * @Date: 2023/7/13 16:18
     * @Return: List<MedicalFeedbackVo>
     */
    List<MedicalFeedbackVo> exceptRemark(List<MedicalFeedback> medicalFeedbacks);

    /**
     * @description:医保反馈数据导入接口
     * @Param : url
     * @Date: 2023/7/10 8:34
     * @Return: void
     */
    void uploadMedicalFeedback(String url);

    /**
     * @description: 计算dip/drg统筹费用部分值
     * @Param : settleLevel
     * @Param : totalAmount
     * @Param : AdmissionNo
     * @Date: 2023/7/10 8:35
     * @Return: List<BigDecimal>
     */
    List<BigDecimal> calculateIncome(BigDecimal settleLevel, BigDecimal totalAmount, String AdmissionNo);

    /**
     * @param medicalFeedback
     * @param isSame
     * @param diagType
     * @param diagTypeSim
     * @param date
     * @description:查询医保反馈数据中所有的admission
     * @Param : medicalFeedback
     * @Date: 2023/7/10 9:02
     * @Return: List<Map < String, String>>
     */
    List<Map<String, String>> selectAllAdmission(MedicalFeedback medicalFeedback, String isSame, String diagType, String diagTypeSim, String date);

    List<BigDecimal> calculateIncome1(BigDecimal oldFee, BigDecimal personFee, BigDecimal payLevel);

    PageInfo<SimulatedVo> dealPage(int pageIndex, int pageSize, List<SimulatedVo> simulatedVos);

    /**
     * @description:查询结算清单总览数据
     * @Param : sysDept
     * @Param : settleMentListOverVo
     * @Param : date
     * @Date: 2023/7/17 19:13
     * @Return: void
     */
    void selectAllOverView(SysDept sysDept, SettleMentListOverVo settleMentListOverVo, String unusualFlag, String date);

    /**
     * @description:获取模拟结算分析列表
     * @Param : dateString
     * @Param : type
     * @Date: 2023/7/17 19:13
     * @Return: List<SimulatedVo>
     */
    List<SimulatedVo> getAllOverPlan(String dateString, String unusualFlag, String poolOfIncomeChange, String type);


    /**
     * @description:计算获取过去的时间
     * @Param : date
     * @Date: 2023/7/18 14:12
     * @Return: String
     */
    String calculateLastDate(String date);

    String setDateCurrentMouth(String date);

    /**
     * @description:医保反馈数据列表查询
     * @Param : date
     * @Param : dateNew
     * @Date: 2023/7/7 22:52
     * @Return: List<MedicalFeedbackVo>
     */
    List<MedicalFeedbackVo> selectMedicalFeedbackListVo(String date, String dateNew, String diagType, String diagTypeSim, String isSame, Integer pageIndex, Integer pageSize);

    /**
     * @description:
     * @Param :settleLevel
     * @Param :totalAmount
     * @Param :fundedIncomeAmount
     * @Date:2023/10/17 11:21
     * @Return:List<BigDecimal>
     */

    List<BigDecimal> calculateIncomeInvokeUse(BigDecimal settleLevel, BigDecimal totalAmount, BigDecimal fundedIncomeAmount);

    /**
     * @description:医保反馈数据导入-新
     * @Param : file
     * @Date: 2023/12/5 21:48
     * @Return: void
     */
    void uploadMedicalFeedback2(MultipartFile file);
}
