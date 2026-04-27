package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.VerifAuditConfigDict;

import java.util.List;

/**
 * 质控校验基础数据配置Mapper接口
 *
 * @author Captain
 * @date 2023-06-08
 */
public interface VerifAuditConfigDictMapper {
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
     * 删除质控校验基础数据配置
     *
     * @param verifAuditConfigDictId 质控校验基础数据配置主键
     * @return 结果
     */
    public int deleteVerifAuditConfigDictByVerifAuditConfigDictId(Long verifAuditConfigDictId);

    /**
     * 批量删除质控校验基础数据配置
     *
     * @param verifAuditConfigDictIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteVerifAuditConfigDictByVerifAuditConfigDictIds(String[] verifAuditConfigDictIds);

    /**
     * @description: 范围查找对应的值域范围
     * @Param : rangeCodes
     * @Date: 2023/6/13 16:34
     * @Return: List<VerifAuditConfigDict>
     */
    List<VerifAuditConfigDict> selectVerifAuditConfigDictListByRangeCodes(List<String> rangeCodes);
}
