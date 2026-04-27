package com.org.dsmms.busi.common.service;

import com.org.dsmms.busi.common.domain.LocalDiseaseDict;
import com.org.dsmms.busi.common.vo.exc.LocalDiseaseDictExc;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * 当地分组病种字典Service接口
 *
 * @author Captain
 * @date 2022-11-20
 */
public interface ILocalDiseaseDictService {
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
     * 批量删除当地分组病种字典
     *
     * @param localDiseaseDictIds 需要删除的当地分组病种字典主键集合
     * @return 结果
     */
    public int deleteLocalDiseaseDictByLocalDiseaseDictIds(String localDiseaseDictIds);

    /**
     * 删除当地分组病种字典信息
     *
     * @param localDiseaseDictId 当地分组病种字典主键
     * @return 结果
     */
    public int deleteLocalDiseaseDictByLocalDiseaseDictId(Long localDiseaseDictId);

    int insertLocalDiseaseDicts(List<LocalDiseaseDict> localDiseaseDicts);

    List<LocalDiseaseDict> selectLocalDiseaseDictListByCondition(String yearVersion, String dipDiseCode, String settleCode);

    List<LocalDiseaseDictExc> exceptRemark(List<LocalDiseaseDict> localDiseaseDicts);

    /**
     * @description:当地分组字典导入
     * @Param : url
     * @Date: 2023/7/20 14:00
     * @Return: void
     */
    void uploadLocalDiseaseDict(String url);

    /**
     * @description:获取当地分组
     * @Param : dipDiseCode
     * @Param : settleName
     * @Param : status
     * @Date: 2023/8/2 16:58
     * @Return: LocalDiseaseDict
     */
    LocalDiseaseDict selectLocalDiseaseDictByDataType(String dipDiseCode, String settleName, String status);

    /**
     * @description:获取当地分组更新版
     * @Param : dipDiseCode
     * @Param : settleName
     * @Param : status
     * @Date: 2023/8/2 16:58
     * @Return: LocalDiseaseDict
     */
    LocalDiseaseDict selectLocalDiseaseDictByDataType2(String dipDiseCode, String funcTypeDictCode, String funcTypeDictName, String settleCode, String settleName, String status);

    /**
     * @description:导入当地分组接口
     * @Param : file
     * @Date: 2023/12/5 21:37
     * @Return: void
     */
    void uploadLocalDiseaseDict2(MultipartFile file);
}
