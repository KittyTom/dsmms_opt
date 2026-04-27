package com.org.dsmms.busi.common.service;

import com.org.dsmms.busi.common.domain.FuncTypeDict;
import com.org.dsmms.busi.common.domain.InsuranceTypeDict;
import com.org.dsmms.busi.common.vo.exc.InsuranceTypeDictExc;
import com.org.dsmms.busi.dip.vo.invoke.OriginGroupData;
import com.org.dsmms.busi.model.homepage.vo.MedicalHomePageVo;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * 险种类型付费方式Service接口
 *
 * @author Captain
 * @date 2022-11-20
 */
public interface IInsuranceTypeDictService {
    /**
     * 查询险种类型付费方式
     *
     * @param insuranceTypeDictId 险种类型付费方式主键
     * @return 险种类型付费方式
     */
    public InsuranceTypeDict selectInsuranceTypeDictByInsuranceTypeDictId(Long insuranceTypeDictId);

    /**
     * 查询险种类型付费方式列表
     *
     * @param insuranceTypeDict 险种类型付费方式
     * @return 险种类型付费方式集合
     */
    public List<InsuranceTypeDict> selectInsuranceTypeDictList(InsuranceTypeDict insuranceTypeDict);

    /**
     * 新增险种类型付费方式
     *
     * @param insuranceTypeDict 险种类型付费方式
     * @return 结果
     */
    public int insertInsuranceTypeDict(InsuranceTypeDict insuranceTypeDict);

    /**
     * 修改险种类型付费方式
     *
     * @param insuranceTypeDict 险种类型付费方式
     * @return 结果
     */
    public int updateInsuranceTypeDict(InsuranceTypeDict insuranceTypeDict);

    /**
     * 批量删除险种类型付费方式
     *
     * @param insuranceTypeDictIds 需要删除的险种类型付费方式主键集合
     * @return 结果
     */
    public int deleteInsuranceTypeDictByInsuranceTypeDictIds(String insuranceTypeDictIds);

    /**
     * 删除险种类型付费方式信息
     *
     * @param insuranceTypeDictId 险种类型付费方式主键
     * @return 结果
     */
    public int deleteInsuranceTypeDictByInsuranceTypeDictId(Long insuranceTypeDictId);

    /**
     * @description:批量添加基金
     * @Param : insuranceTypeDicts
     * @Date: 2023/8/2 17:12
     * @Return: int
     */
    int insertInsuranceTypeDicts(List<InsuranceTypeDict> insuranceTypeDicts);

    /**
     * 通过险种查询基金
     *
     * @description:
     * @Param : null
     * @Date: 2023/8/23 15:33
     * @Return: null
     */
    FuncTypeDict selectInsuranceTypeName(String insuranceTypeName);

    /**
     * 根据配置范围查询险种类型付费方式列表
     *
     * @param rangeType 配置范围类型
     * @return 险种类型付费方式集合
     */
    public List<InsuranceTypeDict> getInsuranceTypeDictListByType(String rangeType);

    List<InsuranceTypeDictExc> expectRemark(List<InsuranceTypeDict> insuranceTypeDicts);

    /**
     * @description:导入险种/付费方式
     * @Param : url
     * @Date: 2023/7/20 14:08
     * @Return: void
     */
    void uploadInsuranceTypeDict(String url);

    InsuranceTypeDict isExists(List<InsuranceTypeDict> insuranceTypeCodes, Long aLong);

    /**
     * @description:获取险种配置
     * @Param : null
     * @Date: 2023/9/14 15:28
     * @Return: null
     */
    InsuranceTypeDict selectInsuranceTypeByName(String insuranceTypeName);

    /**
     * @description:通过险种结果方式,和是否本地医保查询基金
     * @Param : insuranceTypeCode
     * @Param : medicalHomePageVo
     * @Date: 2023/8/23 15:29
     * @Return: FuncTypeDict
     */
    FuncTypeDict selectFuncByInsurAndUns(InsuranceTypeDict insuranceTypeDict, MedicalHomePageVo medicalHomePageVo);

    /**
     * @description:外部调用查询基金
     * @Param : insuranceTypeDict
     * @Param : originGroupData
     * @Date: 2023/9/19 20:07
     * @Return: FuncTypeDict
     */
    FuncTypeDict selectFuncByInsurAndUnsInvokeUse(InsuranceTypeDict insuranceTypeDict, OriginGroupData originGroupData);

    /**
     * @description:导入险种/基金接口新
     * @Param : file
     * @Date: 2023/12/5 21:40
     * @Return: void
     */
    void uploadInsuranceTypeDict2(MultipartFile file);
}
