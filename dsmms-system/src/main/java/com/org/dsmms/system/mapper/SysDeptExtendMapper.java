package com.org.dsmms.system.mapper;

import com.org.dsmms.common.core.domain.entity.SysDeptExtend;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 部门扩展信息Mapper接口
 *
 * @author Captain
 * @date 2022-12-31
 */
public interface SysDeptExtendMapper {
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
     * 删除部门扩展信息
     *
     * @param sysDeptExtendId 部门扩展信息主键
     * @return 结果
     */
    public int deleteSysDeptExtendBySysDeptExtendId(Long sysDeptExtendId);

    /**
     * 批量删除部门扩展信息
     *
     * @param sysDeptExtendIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSysDeptExtendBySysDeptExtendIds(String[] sysDeptExtendIds);

    void deleteSysDeptExtendBySysDeptId(@Param("deptId") Long deptId);

    void deleteSysDeptExtendBySysDeptVoExtendIds(List<Long> collect);
}
