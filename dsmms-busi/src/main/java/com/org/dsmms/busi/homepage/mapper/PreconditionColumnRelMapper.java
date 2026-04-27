package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.PreconditionColumnRel;

import java.util.List;

/**
 * 数据校验项目前置条件关联关系Mapper接口
 *
 * @author Captain
 * @date 2022-11-23
 */
public interface PreconditionColumnRelMapper {
    /**
     * 查询数据校验项目前置条件关联关系
     *
     * @param preconditionColumnRelId 数据校验项目前置条件关联关系主键
     * @return 数据校验项目前置条件关联关系
     */
    public PreconditionColumnRel selectPreconditionColumnRelByPreconditionColumnRelId(Long preconditionColumnRelId);

    /**
     * 查询数据校验项目前置条件关联关系列表
     *
     * @param preconditionColumnRel 数据校验项目前置条件关联关系
     * @return 数据校验项目前置条件关联关系集合
     */
    public List<PreconditionColumnRel> selectPreconditionColumnRelList(PreconditionColumnRel preconditionColumnRel);

    /**
     * 新增数据校验项目前置条件关联关系
     *
     * @param preconditionColumnRel 数据校验项目前置条件关联关系
     * @return 结果
     */
    public int insertPreconditionColumnRel(PreconditionColumnRel preconditionColumnRel);

    /**
     * 修改数据校验项目前置条件关联关系
     *
     * @param preconditionColumnRel 数据校验项目前置条件关联关系
     * @return 结果
     */
    public int updatePreconditionColumnRel(PreconditionColumnRel preconditionColumnRel);

    /**
     * 删除数据校验项目前置条件关联关系
     *
     * @param preconditionColumnRelId 数据校验项目前置条件关联关系主键
     * @return 结果
     */
    public int deletePreconditionColumnRelByPreconditionColumnRelId(Long preconditionColumnRelId);

    /**
     * 批量删除数据校验项目前置条件关联关系
     *
     * @param preconditionColumnRelIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deletePreconditionColumnRelByPreconditionColumnRelIds(String[] preconditionColumnRelIds);
}
