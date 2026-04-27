package com.org.dsmms.busi.common.mapper;

import com.org.dsmms.busi.common.domain.GrouperDict;
import com.org.dsmms.busi.common.domain.GrouperDictVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 分组器Mapper接口
 *
 * @author Captain
 * @date 2022-11-20
 */
public interface GrouperDictMapper {
    /**
     * 查询分组器
     *
     * @param grouperDictId 分组器主键
     * @return 分组器
     */
    public GrouperDict selectGrouperDictByGrouperDictId(@Param("grouperDictId") Long grouperDictId);

    /**
     * 查询分组器列表
     *
     * @param grouperDict 分组器
     * @return 分组器集合
     */
    public List<GrouperDict> selectGrouperDictList(GrouperDict grouperDict);

    /**
     * 新增分组器
     *
     * @param grouperDict 分组器
     * @return 结果
     */
    public int insertGrouperDict(GrouperDict grouperDict);

    /**
     * 修改分组器
     *
     * @param grouperDict 分组器
     * @return 结果
     */
    public int updateGrouperDict(GrouperDict grouperDict);

    /**
     * 删除分组器
     *
     * @param grouperDictId 分组器主键
     * @return 结果
     */
    public int deleteGrouperDictByGrouperDictId(Long grouperDictId);

    /**
     * 批量删除分组器
     *
     * @param grouperDictIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteGrouperDictByGrouperDictIds(String[] grouperDictIds);

    List<GrouperDictVo> selectGrouperDictListVo(GrouperDict grouperDict);

    void updateGrouperDictStatus(@Param("groupDictId") Long groupDictId, @Param("status") Integer status);
}
