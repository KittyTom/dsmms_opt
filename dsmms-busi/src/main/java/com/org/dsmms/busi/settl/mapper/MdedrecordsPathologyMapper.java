package com.org.dsmms.busi.settl.mapper;

import java.util.List;

import com.org.dsmms.busi.settl.domain.MdedrecordsPathology;

/**
 * 病案首页病理信息Mapper接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface MdedrecordsPathologyMapper {
    /**
     * 查询病案首页病理信息
     *
     * @param mdedrecordsPathologyId 病案首页病理信息主键
     * @return 病案首页病理信息
     */
    public MdedrecordsPathology selectMdedrecordsPathologyByMdedrecordsPathologyId(Long mdedrecordsPathologyId);

    /**
     * 查询病案首页病理信息列表
     *
     * @param mdedrecordsPathology 病案首页病理信息
     * @return 病案首页病理信息集合
     */
    public List<MdedrecordsPathology> selectMdedrecordsPathologyList(MdedrecordsPathology mdedrecordsPathology);

    /**
     * 新增病案首页病理信息
     *
     * @param mdedrecordsPathology 病案首页病理信息
     * @return 结果
     */
    public int insertMdedrecordsPathology(MdedrecordsPathology mdedrecordsPathology);

    /**
     * 修改病案首页病理信息
     *
     * @param mdedrecordsPathology 病案首页病理信息
     * @return 结果
     */
    public int updateMdedrecordsPathology(MdedrecordsPathology mdedrecordsPathology);

    /**
     * 删除病案首页病理信息
     *
     * @param mdedrecordsPathologyId 病案首页病理信息主键
     * @return 结果
     */
    public int deleteMdedrecordsPathologyByMdedrecordsPathologyId(Long mdedrecordsPathologyId);

    /**
     * 批量删除病案首页病理信息
     *
     * @param mdedrecordsPathologyIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMdedrecordsPathologyByMdedrecordsPathologyIds(String[] mdedrecordsPathologyIds);
}
