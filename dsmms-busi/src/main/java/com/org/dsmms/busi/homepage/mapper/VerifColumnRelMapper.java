package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.VerifColumnRel;

import java.util.List;

/**
 * 数据校验项目关联关系Mapper接口
 *
 * @author Captain
 * @date 2022-11-23
 */
public interface VerifColumnRelMapper {
    /**
     * 查询数据校验项目关联关系
     *
     * @param verifColumnRelId 数据校验项目关联关系主键
     * @return 数据校验项目关联关系
     */
    public VerifColumnRel selectVerifColumnRelByVerifColumnRelId(Long verifColumnRelId);

    /**
     * 查询数据校验项目关联关系列表
     *
     * @param verifColumnRel 数据校验项目关联关系
     * @return 数据校验项目关联关系集合
     */
    public List<VerifColumnRel> selectVerifColumnRelList(VerifColumnRel verifColumnRel);

    /**
     * 新增数据校验项目关联关系
     *
     * @param verifColumnRel 数据校验项目关联关系
     * @return 结果
     */
    public int insertVerifColumnRel(VerifColumnRel verifColumnRel);

    /**
     * 修改数据校验项目关联关系
     *
     * @param verifColumnRel 数据校验项目关联关系
     * @return 结果
     */
    public int updateVerifColumnRel(VerifColumnRel verifColumnRel);

    /**
     * 删除数据校验项目关联关系
     *
     * @param verifColumnRelId 数据校验项目关联关系主键
     * @return 结果
     */
    public int deleteVerifColumnRelByVerifColumnRelId(Long verifColumnRelId);

    /**
     * 批量删除数据校验项目关联关系
     *
     * @param verifColumnRelIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteVerifColumnRelByVerifColumnRelIds(String[] verifColumnRelIds);
}
