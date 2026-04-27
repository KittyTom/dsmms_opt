package com.org.dsmms.busi.homepage.service;

import com.github.pagehelper.PageInfo;
import com.org.dsmms.busi.homepage.domain.MedicalHomePage;
import com.org.dsmms.busi.homepage.domain.VerifBatch;
import com.org.dsmms.busi.homepage.domain.VerifBatchHis;
import com.org.dsmms.busi.homepage.vo.*;
import com.org.dsmms.busi.settl.vo.SettleMentListOverVo;
import com.org.dsmms.common.core.domain.entity.SysDept;

import java.util.List;
import java.util.Map;

/**
 * 数据校验结果Service接口
 *
 * @author Captain
 * @date 2022-11-17
 */
public interface IVerifBatchService {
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
     * 批量删除数据校验结果
     *
     * @param verifBatchIds 需要删除的数据校验结果主键集合
     * @return 结果
     */
    public int deleteVerifBatchByVerifBatchIds(String verifBatchIds);

    /**
     * 删除数据校验结果信息
     *
     * @param verifBatchId 数据校验结果主键
     * @return 结果
     */
    public int deleteVerifBatchByVerifBatchId(Long verifBatchId);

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
     * 批量删除数据校验结果历史
     *
     * @param verifBatchHisIds 需要删除的数据校验结果历史主键集合
     * @return 结果
     */
    public int deleteVerifBatchHisByVerifBatchHisIds(String verifBatchHisIds);

    /**
     * 删除数据校验结果历史信息
     *
     * @param verifBatchHisId 数据校验结果历史主键
     * @return 结果
     */
    public int deleteVerifBatchHisByVerifBatchHisId(Long verifBatchHisId);

    /**
     * @description: 质控部分统筹统计
     * @Param : sysDept
     * @Param : settleMentListOverVo
     * @Param : time
     * @Date: 2023/7/18 16:13
     * @Return: void
     */
    void selectOverView(SysDept sysDept, SettleMentListOverVo settleMentListOverVo, String time);

    void deleteVerifBatchByObjOtherId(String admissionNo);

    /**
     * @description:进行质控判断接口
     * @Param : medicalHomePage
     * @Date: 2023/7/18 3:16
     * @Return: void
     */
    void dealVerifBatch(MedicalHomePage medicalHomePage);

    //通过清单号查询质控对象
    VerifBatch isEmpty(String admissionNo, List<VerifBatch> verifBatches);

    /**
     * @description:质控结果分析总表查询
     * @Param : deptId
     * @Param : date
     * @Param : type
     * @Param : codeType
     * @Date: 2023/5/6 17:27
     * @Return: HomepageVerifVo
     */
    public HomepageVerifVo selectHomepageVerifVo(String deptId, String date, String type, String codeType);

    /**
     * @description:问题病案汇总列表查询
     * @Param : deptId
     * @Param : date
     * @Param : pageIndex
     * @Param : pageSize
     * @Date: 2023/5/6 17:27
     * @Return: PageInfo<HomepageVerifDetailVo>
     */
    PageInfo<HomepageVerifDetailVo> selectHomepageVerifDetailVo(String deptId, String date, Integer pageIndex, Integer pageSize);

    /**
     * @description:综合数据查询
     * @Param : deptId
     * @Param : date
     * @Date: 2023/5/8 13:51
     * @Return: HomepageVerifVo
     */
    HomepageVerifVo selectHomepageVerif(String deptId, String date);

    /**
     * @description: 科室分布查询接口
     * @Param : deptId
     * @Param : date
     * @Param : codeType
     * @Param : pageIndex
     * @Param : pageSize
     * @Date: 2023/5/6 17:26
     * @Return: PageInfo<HomepageCodeVerifDeptVo>
     */
    PageInfo<HomepageCodeVerifDeptVo> selectHomepageCodeVerifDeptVo(String deptId, String date, String codeType, Integer pageIndex, Integer pageSize);

    /**
     * @description: 问题分布分析接口（超时了）
     * @Param : deptId
     * @Param : date
     * @Param : codeType
     * @Param : pageIndex
     * @Param : pageSize
     * @Date: 2023/5/6 17:25
     * @Return: PageInfo<HomepageProblemAnalyseVo>
     */
    PageInfo<HomepageProblemAnalyseVo> selectHomepageProblemAnalyseVo(String deptId, String date, String codeType, Integer pageIndex, Integer pageSize);

    /**
     * @description:问题分布分析下列表查询
     * @Param : ruleDictNbr
     * @Param : pageIndex
     * @Param : pageSize
     * @Date: 2023/5/6 17:25
     * @Return: PageInfo<HomepageProblemAnalyseRecordVo>
     */
    PageInfo<HomepageProblemAnalyseRecordVo> selectHomepageProblemAnalyseRecordVo(String ruleDictNbr, Integer pageIndex, Integer pageSize, String deptId, String date, String codeType);

    /**
     * @description: 查询问题分布分析接口（无法实现科室、日期的修改）
     * @Param : deptId
     * @Param : date
     * @Param : codeType
     * @Param : pageIndex
     * @Param : pageSize
     * @Date: 2023/5/6 17:24
     * @Return: PageInfo<HomepageProblemAnalyseVo>
     */
    PageInfo<HomepageProblemAnalyseVo> selectHomepageProblemAnalyseVo2(String deptId, String date, String codeType, Integer pageIndex, Integer pageSize);

    /**
     * @description:质控结果分析下问题分布分析3
     * @Param : deptId
     * @Param : date
     * @Param : codeType
     * @Param : pageIndex
     * @Param : pageSize
     * @Date: 2023/7/10 15:30
     * @Return: PageInfo<HomepageProblemAnalyseVo>
     */
    PageInfo<HomepageProblemAnalyseVo> selectHomepageProblemAnalyseVo3(String deptId, String date, String codeType, Integer pageIndex, Integer pageSize);

    /**
     * @description:优化质控总览部分
     * @Param : sysDept
     * @Param : settleMentListOverVo
     * @Param : date
     * @Date: 2023/7/18 16:36
     * @Return: void
     */
    void selectOverView2(SysDept sysDept, SettleMentListOverVo settleMentListOverVo, String unusualFlag,String date);

    /**
     * @description:优化获取问题分布分析下病例列表
     * @Param : ruleDictNbr
     * @Param : pageIndex
     * @Param : pageSize
     * @Param : deptId
     * @Param : date
     * @Param : codeType
     * @Date: 2023/7/19 15:16
     * @Return: PageInfo<HomepageProblemAnalyseRecordVo>
     */
    List<HomepageProblemAnalyseRecordVo> selectHomepageProblemAnalyseRecordVo2(String ruleDictNbr, Integer pageIndex, Integer pageSize, String deptId, String date, String codeType);

    /**
     * @description:转化翻页参数
     * @Param : homepageProblemAnalyseVoPageInfo
     * @Date: 2023/7/28 13:34
     * @Return: List<Map < String, String>>
     */
    List<Map<String, String>> selectAllAdmissionNo(List<HomepageProblemAnalyseRecordVo> homepageProblemAnalyseVoPageInfo);
}
