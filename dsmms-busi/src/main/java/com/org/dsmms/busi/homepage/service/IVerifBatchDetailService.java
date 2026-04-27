package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.MedicalHomePage;
import com.org.dsmms.busi.homepage.domain.VerifBatchDetail;
import com.org.dsmms.busi.homepage.domain.VerifBatchDetailHis;
import com.org.dsmms.busi.homepage.vo.HomepageProblemAnalyseRecordVo;

import java.util.List;
import java.util.Map;

/**
 * 数据校验规则明细信息Service接口
 *
 * @author Captain
 * @date 2022-11-17
 */
public interface IVerifBatchDetailService {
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
     * 批量删除数据校验规则明细信息
     *
     * @param verifBatchDetailIds 需要删除的数据校验规则明细信息主键集合
     * @return 结果
     */
    public int deleteVerifBatchDetailByVerifBatchDetailIds(String verifBatchDetailIds);

    /**
     * 删除数据校验规则明细信息信息
     *
     * @param verifBatchDetailId 数据校验规则明细信息主键
     * @return 结果
     */
    public int deleteVerifBatchDetailByVerifBatchDetailId(Long verifBatchDetailId);

    /**
     * 查询数据校验规则明细信息历史
     *
     * @param verifBatchDetailHisId 数据校验规则明细信息历史主键
     * @return 数据校验规则明细信息历史
     */
    public VerifBatchDetailHis selectVerifBatchDetailHisByVerifBatchDetailHisId(Long verifBatchDetailHisId);

    /**
     * 查询数据校验规则明细信息历史列表
     *
     * @param verifBatchDetailHis 数据校验规则明细信息历史
     * @return 数据校验规则明细信息历史集合
     */
    public List<VerifBatchDetailHis> selectVerifBatchDetailHisList(VerifBatchDetailHis verifBatchDetailHis);

    /**
     * 新增数据校验规则明细信息历史
     *
     * @param verifBatchDetailHis 数据校验规则明细信息历史
     * @return 结果
     */
    public int insertVerifBatchDetailHis(VerifBatchDetailHis verifBatchDetailHis);

    /**
     * 修改数据校验规则明细信息历史
     *
     * @param verifBatchDetailHis 数据校验规则明细信息历史
     * @return 结果
     */
    public int updateVerifBatchDetailHis(VerifBatchDetailHis verifBatchDetailHis);

    /**
     * 批量删除数据校验规则明细信息历史
     *
     * @param verifBatchDetailHisIds 需要删除的数据校验规则明细信息历史主键集合
     * @return 结果
     */
    public int deleteVerifBatchDetailHisByVerifBatchDetailHisIds(String verifBatchDetailHisIds);

    /**
     * 删除数据校验规则明细信息历史信息
     *
     * @param verifBatchDetailHisId 数据校验规则明细信息历史主键
     * @return 结果
     */
    public int deleteVerifBatchDetailHisByVerifBatchDetailHisId(Long verifBatchDetailHisId);

    void deleteVerifBatchDetailByVerifBatchId(Long verifBatchId);

    /**
     * 区分编码问题和非编码问题
     *
     * @param verifBatchDetails
     * @return
     */
    public Map<String, List<VerifBatchDetail>> divideVerifBatchDetailByCode(List<VerifBatchDetail> verifBatchDetails);

    /**
     * @param unCodeList
     * @param codeList
     * @param admissionNo
     * @description: 判断是编码问题还是非编码问题
     * @Param : verifBatchDetails
     * @Date: 2023/5/5 15:21
     * @Return: Map<String, Boolean>
     */
    Map<String, Boolean> judgeCodeUnCode(List<String> unCodeList, List<String> codeList, String admissionNo);

    //通过规则提示信息查询质控清单
    List<HomepageProblemAnalyseRecordVo> selectVerifBatchByRuleDictNbr(String ruleDictNbr,String deptCode,String deptName,String date,String dateNew);

    /**
     * @return
     * @description:查询整表问题分析
     * @Param :
     * @Date: 2023/5/6 17:37
     * @Return: List<Map < String, String>>
     */
    List<Map<String, Object>> selectUnCodeProblemAnalyse();

    /**
     * @description:查询问题分布分析非编码部分
     * @Param : date
     * @Param : dateNew
     * @Param : deptName
     * @Date: 2023/7/10 16:39
     * @Return: List<Map < String, Object>>
     */
    List<Map<String, Object>> selectUnCodeProblemAnalyse2(String date, String dateNew, String deptCode, String deptName);

    /**
     * @description:判断病例为编码还是非编码病例
     * @Param : medicalHomePages
     * @Date: 2023/7/19 15:45
     * @Return: Map<String, Boolean>
     * @param medicalHomePages
     */
    Map<String, Boolean> judgeCodeUnCode2(MedicalHomePage medicalHomePages);
}
