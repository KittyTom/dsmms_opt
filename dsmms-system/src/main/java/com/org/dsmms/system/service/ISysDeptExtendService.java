package com.org.dsmms.system.service;

import com.org.dsmms.common.core.domain.entity.SysDeptExtend;

import java.util.List;

/**
 * 部门扩展信息Service接口
 *
 * @author Captain
 * @date 2022-12-31
 */
public interface ISysDeptExtendService {
    /**
     * 查询部门扩展信息
     *
     * @param sysDeptExtendId 部门扩展信息主键
     * @return 部门扩展信息
     */
    public SysDeptExtend selectSysDeptExtendBySysDeptExtendId(Long sysDeptExtendId);

    /**
     * 查询部门扩展信息列表
     *
     * @param sysDeptExtend 部门扩展信息
     * @return 部门扩展信息集合
     */
    public List<SysDeptExtend> selectSysDeptExtendList(SysDeptExtend sysDeptExtend);

    /**
     * 新增部门扩展信息
     *
     * @param sysDeptExtend 部门扩展信息
     * @return 结果
     */
    public int insertSysDeptExtend(SysDeptExtend sysDeptExtend);

    /**
     * 修改部门扩展信息
     *
     * @param sysDeptExtend 部门扩展信息
     * @return 结果
     */
    public int updateSysDeptExtend(SysDeptExtend sysDeptExtend);

    /**
     * 批量删除部门扩展信息
     *
     * @param sysDeptExtendIds 需要删除的部门扩展信息主键集合
     * @return 结果
     */
    public int deleteSysDeptExtendBySysDeptExtendIds(String sysDeptExtendIds);

    /**
     * 删除部门扩展信息信息
     *
     * @param sysDeptExtendId 部门扩展信息主键
     * @return 结果
     */
    public int deleteSysDeptExtendBySysDeptExtendId(Long sysDeptExtendId);

    void deleteSysDeptExtendBySysDeptId(Long deptId);
}
