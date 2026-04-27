package com.org.dsmms.busi.dip.mapper;

import java.util.List;

import com.org.dsmms.busi.dip.domain.DipDiseaseInfo;
import org.apache.ibatis.annotations.Param;

/**
 * DIP病种配置信息Mapper接口
 *
 * @author Captain
 * @date 2022-11-11
 */
public interface DipDiseaseInfoMapper {
    /**
     * 查询DIP病种配置信息
     *
     * @param dipDiseaseInfoId DIP病种配置信息主键
     * @return DIP病种配置信息
     */
    public DipDiseaseInfo selectDipDiseaseInfoByDipDiseaseInfoId(Long dipDiseaseInfoId);

    /**
     * 查询DIP病种配置信息列表
     *
     * @param dipDiseaseInfo DIP病种配置信息
     * @return DIP病种配置信息集合
     */
    public List<DipDiseaseInfo> selectDipDiseaseInfoList(DipDiseaseInfo dipDiseaseInfo);

    /**
     * 新增DIP病种配置信息
     *
     * @param dipDiseaseInfo DIP病种配置信息
     * @return 结果
     */
    public int insertDipDiseaseInfo(DipDiseaseInfo dipDiseaseInfo);

    /**
     * 修改DIP病种配置信息
     *
     * @param dipDiseaseInfo DIP病种配置信息
     * @return 结果
     */
    public int updateDipDiseaseInfo(DipDiseaseInfo dipDiseaseInfo);

    /**
     * 删除DIP病种配置信息
     *
     * @param dipDiseaseInfoId DIP病种配置信息主键
     * @return 结果
     */
    public int deleteDipDiseaseInfoByDipDiseaseInfoId(Long dipDiseaseInfoId);

    /**
     * 批量删除DIP病种配置信息
     *
     * @param dipDiseaseInfoIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDipDiseaseInfoByDipDiseaseInfoIds(String[] dipDiseaseInfoIds);

    List<DipDiseaseInfo> selectDipDiseaseInfoByDiagCode(@Param("diagCode") String diagCode);

    /**
     * @description: 获取一级编码
     * @Param :
     * @Date: 2023/11/9 22:36
     * @Return: List<String>
     */
    List<String> selectFirstLevelDirectory();

    /**
     * @description: 获取二级编码
     * @Param : firstLevelCode
     * @Date: 2023/11/9 22:41
     * @Return: List<String>
     */
    List<String> selectSecondLevelDirectory(@Param("firstLevelCode") String firstLevelCode);

    /**
     * @description:获取三级编码
     * @Param : secondLevelCode
     * @Date: 2023/11/9 22:42
     * @Return: List<String>
     */
    List<String> selectThirdLevelDirectory(@Param("secondLevelCode") String secondLevelCode);
}
