package com.org.dsmms.busi.settl.mapper;

import com.org.dsmms.busi.settl.domain.MedicalFeedback;
import com.org.dsmms.busi.settl.vo.MedicalFeedbackVo;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 医保反馈数据信息Mapper接口
 *
 * @author Captain
 * @date 2022-12-25
 */
public interface MedicalFeedbackMapper {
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
     * 删除医保反馈数据信息
     *
     * @param medicalFeedbackId 医保反馈数据信息主键
     * @return 结果
     */
    public int deleteMedicalFeedbackByMedicalFeedbackId(Long medicalFeedbackId);

    /**
     * 批量删除医保反馈数据信息
     *
     * @param medicalFeedbackIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMedicalFeedbackByMedicalFeedbackIds(String[] medicalFeedbackIds);

    List<MedicalFeedback> selectMedicalFeedbackListDateYear(@Param("date") String date);

    List<MedicalFeedback> selectMedicalFeedbackListDateMouth(@Param("date") String date);

    List<MedicalFeedback> selectDoctorName(List<String> admissionNos);

    /**
     * @description:查询医保反馈数据中所有的结算时间
     * @Param :
     * @Date: 2023/7/13 16:57
     * @Return: List<Date>
     */
    List<Date> selectAllBIllDate();
    /**
     * @description:查询医保反馈数据中所有的出院时间
     * @Param :
     * @Date: 2023/7/13 16:57
     * @Return: List<Date>
     */
    List<Date> selectAllDischargeDate();

    /**
     *
     * @param diagType
     * @param diagTypeSim
     * @param date
     * @param dateNew
     * @description: 查询医保反馈数据包含medicalHomepageId和dischargeDate
     * @Param :
     * @Date: 2023/7/7 22:29
     * @Return: List<MedicalFeedback>
     */
    List<MedicalFeedback> selectMedicalFeedbackListAndHomePageId(@Param("diagType") String diagType, @Param("diagTypeSim") String diagTypeSim, @Param("date") String date, @Param("dateNew") String dateNew);

    /**
     * @description:查询医保反馈数据列表dip
     * @Param : date
     * @Param : dateNew
     * @Date: 2023/7/7 23:02
     * @Return: List<MedicalFeedbackVo>
     */
    List<MedicalFeedbackVo> selectMedicalFeedbackListVoDip(@Param("date") String date, @Param("dateNew") String dateNew, @Param("diagType") String diagType, @Param("diagTypeSim") String diagTypeSim);

    /**
     * @description:查询医保反馈列表drg
     * @Param : date
     * @Param : dateNew
     * @Date: 2023/7/7 23:03
     * @Return: List<MedicalFeedbackVo>
     */
    List<MedicalFeedbackVo> selectMedicalFeedbackListVoDrg(@Param("date") String date, @Param("dateNew") String dateNew, @Param("diagType") String diagType, @Param("diagTypeSim") String diagTypeSim);
}
