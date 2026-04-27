package com.org.dsmms.busi.common.mapper;

import com.org.dsmms.busi.common.domain.SysJobBusi;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 异步调度执行业务数据Mapper接口
 *
 * @author Captain
 * @date 2023-03-02
 */
public interface SysJobBusiMapper {
    /**
     * 查询异步调度执行业务数据
     *
     * @param sysJobBusiId 异步调度执行业务数据主键
     * @return 异步调度执行业务数据
     */
    public SysJobBusi selectSysJobBusiBySysJobBusiId(Long sysJobBusiId);

    /**
     * 查询异步调度执行业务数据列表
     *
     * @param sysJobBusi 异步调度执行业务数据
     * @return 异步调度执行业务数据集合
     */
    public List<SysJobBusi> selectSysJobBusiList(SysJobBusi sysJobBusi);

    /**
     * 新增异步调度执行业务数据
     *
     * @param sysJobBusi 异步调度执行业务数据
     * @return 结果
     */
    public int insertSysJobBusi(SysJobBusi sysJobBusi);

    /**
     * 修改异步调度执行业务数据
     *
     * @param sysJobBusi 异步调度执行业务数据
     * @return 结果
     */
    public int updateSysJobBusi(SysJobBusi sysJobBusi);

    /**
     * 删除异步调度执行业务数据
     *
     * @param sysJobBusiId 异步调度执行业务数据主键
     * @return 结果
     */
    public int deleteSysJobBusiBySysJobBusiId(Long sysJobBusiId);

    /**
     * 批量删除异步调度执行业务数据
     *
     * @param sysJobBusiIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSysJobBusiBySysJobBusiIds(String[] sysJobBusiIds);

    /**
     * @description:删除定时人物中的废弃字段
     * @Param : busiCodeGroupDip
     * @Date: 2023/9/10 15:25
     * @Return: void
     */
    void deleteSysJobBusiByBusiCode(@Param("busiCode") String busiCodeGroupDip);
}
