package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.VerifAuditConfigDict;

import java.util.List;

/**
 * 质控校验基础数据配置Service接口
 *
 * @author Captain
 * @date 2023-06-08
 */
public interface IVerifAuditConfigDictService {
    /**
     * 查询质控校验基础数据配置
     *
     * @param verifAuditConfigDictId 质控校验基础数据配置主键
     * @return 质控校验基础数据配置
     */
    public VerifAuditConfigDict selectVerifAuditConfigDictByVerifAuditConfigDictId(Long verifAuditConfigDictId);

    /**
     * 查询质控校验基础数据配置列表
     *
     * @param verifAuditConfigDict 质控校验基础数据配置
     * @return 质控校验基础数据配置集合
     */
    public List<VerifAuditConfigDict> selectVerifAuditConfigDictList(VerifAuditConfigDict verifAuditConfigDict);

    /**
     * 新增质控校验基础数据配置
     *
     * @param verifAuditConfigDict 质控校验基础数据配置
     * @return 结果
     */
    public int insertVerifAuditConfigDict(VerifAuditConfigDict verifAuditConfigDict);

    /**
     * 修改质控校验基础数据配置
     *
     * @param verifAuditConfigDict 质控校验基础数据配置
     * @return 结果
     */
    public int updateVerifAuditConfigDict(VerifAuditConfigDict verifAuditConfigDict);

    /**
     * 批量删除质控校验基础数据配置
     *
     * @param verifAuditConfigDictIds 需要删除的质控校验基础数据配置主键集合
     * @return 结果
     */
    public int deleteVerifAuditConfigDictByVerifAuditConfigDictIds(String verifAuditConfigDictIds);

    /**
     * 删除质控校验基础数据配置信息
     *
     * @param verifAuditConfigDictId 质控校验基础数据配置主键
     * @return 结果
     */
    public int deleteVerifAuditConfigDictByVerifAuditConfigDictId(Long verifAuditConfigDictId);

    /**
     * @description: 通过范围查找对应的值域
     * @Param : rangeCodes
     * @Date: 2023/6/13 16:33
     * @Return: List<VerifAuditConfigDict>
     */
    List<VerifAuditConfigDict> selectVerifAuditConfigDictListByRangeCodes(List<String> rangeCodes);
}
