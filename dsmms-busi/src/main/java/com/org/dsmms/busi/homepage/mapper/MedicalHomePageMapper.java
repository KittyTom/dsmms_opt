package com.org.dsmms.busi.homepage.mapper;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.org.dsmms.busi.homepage.domain.MedicalHomePage;
import com.org.dsmms.busi.homepage.vo.HomepageCompreVo;
import com.org.dsmms.busi.homepage.vo.HomepageListVo;
import com.org.dsmms.busi.homepage.vo.SettlementListCompreVo;
import com.org.dsmms.busi.settl.domain.DoctorVo;
import com.org.dsmms.busi.settl.domain.StaffVo;
import com.org.dsmms.busi.settl.po.*;
import com.org.dsmms.busi.settl.vo.DoctorGroupVo;
import org.apache.ibatis.annotations.Param;

/**
 * 病案首页加结算主单信息Mapper接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface MedicalHomePageMapper {
    /**
     * 查询病案首页加结算主单信息
     *
     * @param medicalHomePageId 病案首页加结算主单信息主键
     * @return 病案首页加结算主单信息
     */
    public MedicalHomePage selectMedicalHomePageByMedicalHomePageId(Long medicalHomePageId);

    /**
     * 查询病案首页加结算主单信息列表
     *
     * @param medicalHomePage 病案首页加结算主单信息
     * @return 病案首页加结算主单信息集合
     */
    public List<MedicalHomePage> selectMedicalHomePageList(MedicalHomePage medicalHomePage);

    /**
     * 新增病案首页加结算主单信息
     *
     * @param medicalHomePage 病案首页加结算主单信息
     * @return 结果
     */
    public int insertMedicalHomePage(MedicalHomePage medicalHomePage);

    /**
     * 修改病案首页加结算主单信息
     *
     * @param medicalHomePage 病案首页加结算主单信息
     * @return 结果
     */
    public int updateMedicalHomePage(MedicalHomePage medicalHomePage);

    /**
     * 删除病案首页加结算主单信息
     *
     * @param medicalHomePageId 病案首页加结算主单信息主键
     * @return 结果
     */
    public int deleteMedicalHomePageByMedicalHomePageId(Long medicalHomePageId);

    /**
     * 批量删除病案首页加结算主单信息
     *
     * @param medicalHomePageIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMedicalHomePageByMedicalHomePageIds(String[] medicalHomePageIds);

    List<MedicalHomePage> selectByCondition(@Param("imdeptCode") String imdeptCode, @Param("doctorGroupCode") String doctorGroupCode, @Param("hospitalTime") String hospitalTime);

    List<StaffVo> selectCodeStaffs(String yyId);

    List<DoctorVo> selectDoctors(String yyId);

    void updateMedicalHomePageStatus(@Param("admissionId") String admissionId, @Param("status") int status);

    String selectMedicalHomePageIdBymedicalRecordId(@Param("medicalRecordId") String medicalRecordId);

    List<MedicalHomePage> selectMedicalHomePageListCompreUse(MedicalHomePage medicalHomePage);

    List<MedicalHomePage> selectMedicalHomePageListByMouth(@Param("dateMouth") String dateMouth);

    /**
     * @description: 获取指定日期前指定日数据
     * @Param : date
     * @Param : bah
     * @Param : timeRange
     * @Date: 2023/6/18 11:14
     * @Return: List<MedicalHomePage>
     */
    List<MedicalHomePage> selectMedicalHomePageListByRangeTime(@Param("date") String date, @Param("bah") String bah, @Param("num") Integer timeRange);

    /**
     * @description: 查询清单用所有时间
     * @Param :
     * @Date: 2023/7/4 15:36
     * @Return: List<Date>
     */
    List<Date> selectAllBillDate(@Param("medicalType") String medicalType);

    /**
     * @param medicalType
     * @description:清单用查询所有时间
     * @Param :
     * @Date: 2023/7/4 15:39
     * @Return: List<Date>
     */
    List<Date> selectAllDischargeDate(@Param("medicalType") String medicalType);

    /**
     * @description:查询医院预分组部分列表
     * @Param : deptCode
     * @Param : doctorCode
     * @Param : hospitalTime
     * @Param : diagType
     * @Date: 2023/7/5 15:30
     * @Return: List<HomepageCompreVo>
     */
    List<HomepageCompreVo> selectHomapageCompreVoDip(@Param("deptCode") String deptCode, @Param("deptName") String deptName, @Param("doctorCode") String doctorCode, @Param("doctorName") String doctorName, @Param("hospitalTime") Integer hospitalTime, @Param("diagType") String diagType);

    /**
     * @description:查询医院预分组部分列表
     * @Param : deptCode
     * @Param : doctorCode
     * @Param : hospitalTime
     * @Param : diagType
     * @Date: 2023/7/5 15:30
     * @Return: List<HomepageCompreVo>
     */
    List<HomepageCompreVo> selectHomapageCompreVoDrg(@Param("deptCode") String deptCode, @Param("deptName") String deptName, @Param("doctorCode") String doctorCode, @Param("doctorName") String doctorName, @Param("hospitalTime") Integer hospitalTime, @Param("diagType") String diagType);

    /**
     * @description: 查询病案首页列表DIP部分
     * @Param : recordIdOrHospitalizedNo
     * @Param : diagType
     * @Param : deptId
     * @Param : doctorCode
     * @Param : staffCode
     * @Param : groupCode
     * @Param : date
     * @Date: 2023/7/7 14:43
     * @Return: List<HomepageListVo>
     */
    List<HomepageListVo> queryHomepageListDIP(@Param("recordIdOrHospitalizedNo") String recordIdOrHospitalizedNo, @Param("diagType") String diagType, @Param("deptCode") String deptCode, @Param("deptName") String deptName, @Param("doctorCode") String doctorCode, @Param("doctorName") String doctorName, @Param("staffCode") String staffCode, @Param("groupCode") String groupCode, @Param("isLocalMedical") String isLocalMedical, @Param("attrs") String[] problemTypes, @Param("date") String date, @Param("dateNew") String dateNew);

    /**
     * @description:
     * @Param : recordIdOrHospitalizedNo
     * @Param : diagType
     * @Param : s
     * @Param : deptName
     * @Param : doctorCode
     * @Param : staffCode
     * @Param : groupCode
     * @Param : s1
     * @Param : s2
     * @Date: 2023/7/7 15:08
     * @Return: List<HomepageListVo>
     */
    List<HomepageListVo> queryHomepageListDRG(@Param("recordIdOrHospitalizedNo") String recordIdOrHospitalizedNo, @Param("diagType") String diagType, @Param("deptCode") String deptCode, @Param("deptName") String deptName, @Param("doctorCode") String doctorCode, @Param("doctorName") String doctorName, @Param("staffCode") String staffCode, @Param("groupCode") String groupCode, @Param("isLocalMedical") String isLocalMedical, @Param("attrs") String[] problemTypes, @Param("date") String date, @Param("dateNew") String dateNew);

    /**
     * @description: 查询结算清单列表DIP部分
     * @Param : medicalRecordId
     * @Param : admissionNo
     * @Param : focusOnTrack
     * @Param : deptCode
     * @Param : deptName
     * @Param : dipCode
     * @Param : doctorCode
     * @Param : doctorName
     * @Param : staffCode
     * @Param : billDate
     * @Param : billDateNew
     * @Date: 2023/7/7 16:14
     * @Return: List<SettlementListCompreVo>
     */
    List<SettlementListCompreVo> selectSettlementListCompreDip(@Param("medicalRecordId") String medicalRecordId, @Param("admissionNo") String admissionNo, @Param("diagType") String focusOnTrack, @Param("deptCode") String deptCode, @Param("deptName") String deptName, @Param("groupCode") String dipCode, @Param("doctorCode") String doctorCode, @Param("doctorName") String doctorName, @Param("staffCode") String staffCode, @Param("isLocalMedical") String isLocalMedical, @Param("attrs") String[] attrs, @Param("poolOfIncomeChange") String poolOfIncomeChange, @Param("date") String s1, @Param("dateNew") String s2);

    /**
     * @description:查询结算清单列表DRG部分
     * @Param : medicalRecordId
     * @Param : admissionNo
     * @Param : focusOnTrack
     * @Param : s
     * @Param : deptName
     * @Param : dipCode
     * @Param : doctorCode
     * @Param : doctorName
     * @Param : staffCode
     * @Param : s1
     * @Param : s2
     * @Date: 2023/7/7 16:36
     * @Return: List<SettlementListCompreVo>
     */
    List<SettlementListCompreVo> selectSettlementListCompreDrg(@Param("medicalRecordId") String medicalRecordId, @Param("admissionNo") String admissionNo, @Param("diagType") String focusOnTrack, @Param("deptCode") String s, @Param("deptName") String deptName, @Param("groupCode") String dipCode, @Param("doctorCode") String doctorCode, @Param("doctorName") String doctorName, @Param("staffCode") String staffCode, @Param("isLocalMedical") String isLocalMedical, @Param("attrs") String[] attrs, @Param("poolOfIncomeChange") String poolOfIncomeChange, @Param("date") String s1, @Param("dateNew") String s2);

    /**
     * @description:查询清单数量
     * @Param : type
     * @Date: 2023/7/10 16:58
     * @Return: Integer
     */
    Integer selectMedicalHomePageCount(@Param("type") Integer type);

    /**
     * @description: 查询所有清单号用于跳转页码
     * @Param : medicalRecordId
     * @Param : admissionNo
     * @Param : focusOnTrack
     * @Param : deptId
     * @Param : dipCode
     * @Param : doctorCode
     * @Param : doctorName
     * @Param : staffCode
     * @Param : billDate
     * @Param : yyId
     * @Date: 2023/7/11 18:55
     * @Return: List<Map < String, String>>
     */
    List<Map<String, String>> selectAllAdmission(@Param("medicalRecordId") String medicalRecordId, @Param("admissionNo") String admissionNo, @Param("attrs") String[] attrs, @Param("isLocalMedical") String isLocalMedical, @Param("poolOfIncomeChange") String poolOfIncomeChange, @Param("diagType") String focusOnTrack, @Param("deptCode") String deptId, @Param("deptName") String deptName, @Param("groupCode") String dipCode, @Param("doctorCode") String doctorCode, @Param("doctorName") String doctorName, @Param("staffCode") String staffCode, @Param("date") String date, @Param("dateNew") String dateNew);

    /**
     * @description: 查询病案首页列表中所有的的admission
     * @Param : recordIdOrHospitalizedNo
     * @Param : diagType
     * @Param : s
     * @Param : deptName
     * @Param : doctorCode
     * @Param : s1
     * @Param : staffCode
     * @Param : groupCode
     * @Param : s2
     * @Param : s3
     * @Date: 2023/7/13 14:21
     * @Return: List<Map < String, String>>
     */
    List<Map<String, String>> queryListAllAdmission(@Param("recordIdOrHospitalizedNo") String recordIdOrHospitalizedNo, @Param("diagType") String diagType, @Param("attrs") String[] attrs, @Param("deptCode") String deptCode, @Param("deptName") String deptName, @Param("doctorCode") String doctorCode, @Param("doctorName") String doctorName, @Param("staffCode") String staffCode, @Param("groupCode") String groupCode, @Param("date") String date, @Param("dateNew") String dateNew);

    /**
     * @description:查询主单及其dip/drg信息
     * @Param : medicalHomePage
     * @Date: 2023/7/18 14:51
     * @Return: List<MedicalHomePage>
     */
    List<MedicalHomePage> selectMedicalHomePageDRGDIPList(MedicalHomePage medicalHomePage);

    /**
     * @description:查询主单及编码质控、质控信息
     * @Param : medicalHomePage
     * @Date: 2023/7/19 15:19
     * @Return: List<MedicalHomePage>
     */
    List<MedicalHomePage> selectMedicalHomePageVerifCodeVerifList(MedicalHomePage medicalHomePage);

    /**
     * @description:删除主单通过清单流水号
     * @Param : admissionNo
     * @Date: 2023/10/14 23:29
     * @Return: void
     */
    void deleteMedicalHomePageByAdmission(String admissionNo);

    /**
     * @description: 查询 dip部分的分组入组分析
     * @Param : deptCode
     * @Param : doctorGroupCode
     * @Param : doctorCode
     * @Param : unusualFlag
     * @Param : date
     * @Param : dateNew
     * @Date: 2023/11/7 20:31
     * @Return: EntrySettlementDisPo
     */

    List<EntrySettlementDisPo> selectEntrySettlementDisByDip(@Param("deptCode") String deptCode, @Param("doctorGroupCode") String doctorGroupCode, @Param("doctorCode") String doctorCode, @Param("unusualFlag") String unusualFlag, @Param("firstLevelCode") String firstLevelCode, @Param("secondLevelCode") String secondLevelCode, @Param("thirdLevelCode") String thirdLevelCode, @Param("date") String date, @Param("dateNew") String dateNew);

    /**
     * @description: 查询 drg部分的分组入组分析
     * @Param : deptCode
     * @Param : doctorGroupCode
     * @Param : doctorCode
     * @Param : unusualFlag
     * @Param : date
     * @Param : dateNew
     * @Date: 2023/11/7 20:33
     * @Return: EntrySettlementDisPo
     */
    List<EntrySettlementDisPo> selectEntrySettlementDisByDrg(@Param("deptCode") String deptCode, @Param("doctorGroupCode") String doctorGroupCode, @Param("doctorCode") String doctorCode, @Param("unusualFlag") String unusualFlag, @Param("firstLevelCode") String firstLevelCode, @Param("secondLevelCode") String secondLevelCode, @Param("thirdLevelCode") String thirdLevelCode, @Param("date") String date, @Param("dateNew") String dateNew);

    /**
     * @description: 查询 dip部分的入组结算分布
     * @Param : deptCode
     * @Param : doctorGroupCode
     * @Param : doctorCode
     * @Param : unusualFlag
     * @Param : date
     * @Param : dateNew
     * @Date: 2023/11/7 21:49
     * @Return: GroupEntryDisPo
     */
    List<GroupEntryDisPo> selectGroupEntryDisDip(@Param("deptCode") String deptCode, @Param("doctorGroupCode") String doctorGroupCode, @Param("doctorCode") String doctorCode, @Param("unusualFlag") String unusualFlag, @Param("firstLevelCode") String firstLevelCode, @Param("secondLevelCode") String secondLevelCode, @Param("thirdLevelCode") String thirdLevelCode, @Param("date") String date, @Param("dateNew") String dateNew);

    /**
     * @description: 查询 drg部分的入组结算分布
     * @Param : deptCode
     * @Param : doctorGroupCode
     * @Param : doctorCode
     * @Param : unusualFlag
     * @Param : date
     * @Param : dateNew
     * @Date: 2023/11/8 13:10
     * @Return: GroupEntryDisPo
     */
    List<GroupEntryDisPo> selectGroupEntryDisDrg(@Param("deptCode") String deptCode, @Param("doctorGroupCode") String doctorGroupCode, @Param("doctorCode") String doctorCode, @Param("unusualFlag") String unusualFlag, @Param("firstLevelCode") String firstLevelCode, @Param("secondLevelCode") String secondLevelCode, @Param("thirdLevelCode") String thirdLevelCode, @Param("date") String date, @Param("dateNew") String dateNew);

    /**
     * @description: 时间 / 费用消耗指数DIP
     * @Param : deptCode
     * @Param : doctorCode
     * @Param : s
     * @Param : s1
     * @Date: 2023/11/10 14:39
     * @Return: List<PerformanceDisPo>
     */
    List<PerformanceDisPo> selectPerformanceDisDip(@Param("deptCode") String deptCode, @Param("doctorCode") String doctorCode, @Param("date") String date, @Param("dateNew") String dateNew);

    /**
     * @description:时间 / 费用消耗指数DIP
     * @Param : deptCode
     * @Param : doctorCode
     * @Param : s
     * @Param : s1
     * @Date: 2023/11/10 14:40
     * @Return: List<PerformanceDisPo>
     */
    List<PerformanceDisPo> selectPerformanceDisDrg(@Param("deptCode") String deptCode, @Param("doctorCode") String doctorCode, @Param("date") String date, @Param("dateNew") String dateNew);

    /**
     * @description: 获取所有的主诊组编码
     * @Param : yyId
     * @Date: 2023/11/13 15:43
     * @Return: List<DoctorGroupVo>
     */
    List<DoctorGroupVo> selectDoctorGroups(@Param("yyId") String yyId);

    /**
     * @description:查询多维报表分析DIP
     * @Param : deptCode
     * @Param : doctorGroupCode
     * @Param : doctorCode
     * @Param : unusualFlag
     * @Param : diagTypes
     * @Param : date
     * @Param : dateName
     * @Param : dateType
     * @Date: 2023/11/15 14:12
     * @Return: List<ReportListPo>
     */
    List<ReportListPo> selectReportListsDip(@Param("deptCode") String deptCode, @Param("doctorGroupCode") String doctorGroupCode, @Param("doctorCode") String doctorCode, @Param("unusualFlag") String unusualFlag, @Param("diagTypes") String[] diagTypes, @Param("date") String date, @Param("dateNew") String dateNew, @Param("dateName") String dateName, @Param("dateType") String dateType);

    /**
     * @description: 查询多维报表分析DRG
     * @Param : deptCode
     * @Param : doctorGroupCode
     * @Param : doctorCode
     * @Param : unusualFlag
     * @Param : diagTypes
     * @Param : date
     * @Param : dateName
     * @Param : dateType
     * @Date: 2023/11/15 14:12
     * @Return: List<ReportListPo>
     */
    List<ReportListPo> selectReportListsDRG(@Param("deptCode") String deptCode, @Param("doctorGroupCode") String doctorGroupCode, @Param("doctorCode") String doctorCode, @Param("unusualFlag") String unusualFlag, @Param("diagTypes") String[] diagTypes, @Param("date") String date, @Param("dateNew") String dateNew, @Param("dateName") String dateName, @Param("dateType") String dateType);

    /**
     * @description:
     * @Param : deptCode
     * @Param : doctorCode
     * @Param : date
     * @Param : dateNew
     * @Date: 2023/11/21 15:50
     * @Return: List<AveCostAndPo>
     */
    List<AveCostAndPo> selectAveCostAndVoDip(@Param("deptCode") String deptCode, @Param("doctorCode") String doctorCode, @Param("date") String date, @Param("dateNew") String dateNew);

    /**
     * @description:
     * @Param : deptCode
     * @Param : doctorCode
     * @Param : date
     * @Param : dateNew
     * @Date: 2023/11/21 15:51
     * @Return: List<AveCostAndPo>
     */
    List<AveCostAndPo> selectAveCostAndVoDrg(@Param("deptCode") String deptCode, @Param("doctorCode") String doctorCode, @Param("date") String date, @Param("dateNew") String dateNew);

    /**
     * @description: 获取指定时间范围DIP总数
     * @Param : date
     * @Param : date
     * @Date: 2023/12/28 10:39
     * @Return: Integer
     */
    Integer selectHomePageDipCount(@Param("date") String date, @Param("dateNew") String dateNew);
    /**
     * @description: 获取指定时间范围DRG总数
     * @Param : date
     * @Param : date
     * @Date: 2023/12/28 10:39
     * @Return: Integer
     */
    Integer selectHomePageDrgCount(@Param("date") String date, @Param("dateNew") String dateNew);
}
