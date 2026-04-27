package com.org.dsmms.busi.common.mapper;

import com.org.dsmms.busi.common.domain.LocalDiseaseDict;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 当地分组病种字典Mapper接口
 *
 * @author Captain
 * @date 2022-11-20
 */
public interface LocalDiseaseDictMapper {
    /**
     * 查询当地分组病种字典
     *
     * @param localDiseaseDictId 当地分组病种字典主键
     * @return 当地分组病种字典
     */
    public LocalDiseaseDict selectLocalDiseaseDictByLocalDiseaseDictId(Long localDiseaseDictId);

    /**
     * 查询当地分组病种字典列表
     *
     * @param localDiseaseDict 当地分组病种字典
     * @return 当地分组病种字典集合
     */
    public List<LocalDiseaseDict> selectLocalDiseaseDictList(LocalDiseaseDict localDiseaseDict);

    /**
     * 新增当地分组病种字典
     *
     * @param localDiseaseDict 当地分组病种字典
     * @return 结果
     */
    public int insertLocalDiseaseDict(LocalDiseaseDict localDiseaseDict);

    /**
     * 修改当地分组病种字典
     *
     * @param localDiseaseDict 当地分组病种字典
     * @return 结果
     */
    public int updateLocalDiseaseDict(LocalDiseaseDict localDiseaseDict);

    /**
     * 删除当地分组病种字典
     *
     * @param localDiseaseDictId 当地分组病种字典主键
     * @return 结果
     */
    public int deleteLocalDiseaseDictByLocalDiseaseDictId(Long localDiseaseDictId);

    /**
     * 批量删除当地分组病种字典
     *
     * @param localDiseaseDictIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteLocalDiseaseDictByLocalDiseaseDictIds(String[] localDiseaseDictIds);

    int insertLocalDiseaseDicts(List<LocalDiseaseDict> localDiseaseDicts);

    List<LocalDiseaseDict> selectLocalDiseaseDictListByCondition(@Param("year") String yearVersion, @Param("dipDiseCode") String dipDiseCode, @Param("settleCode") String settleCode);

    /**
     * @description:查询当地分组的所有时间
     * @Param :
     * @Date: 2023/7/14 15:08
     * @Return: List<Date>
     */
    List<String> selectAllDate();
}
