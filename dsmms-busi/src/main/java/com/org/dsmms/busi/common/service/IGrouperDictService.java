package com.org.dsmms.busi.common.service;

import com.org.dsmms.busi.common.domain.GrouperDict;
import com.org.dsmms.busi.common.domain.GrouperDictVo;
import com.org.dsmms.busi.common.vo.exc.GrouperDictExcVo;

import java.util.List;

/**
 * 分组器Service接口
 *
 * @author Captain
 * @date 2022-11-20
 */
public interface IGrouperDictService {
    /**
     * 查询分组器
     *
     * @param grouperDictId 分组器主键
     * @return 分组器
     */
    public GrouperDict selectGrouperDictByGrouperDictId(Long grouperDictId);

    /**
     * 查询分组器列表
     *
     * @param grouperDict 分组器
     * @return 分组器集合
     */
    public List<GrouperDictVo> selectGrouperDictList(GrouperDict grouperDict);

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
     * 批量删除分组器
     *
     * @param grouperDictIds 需要删除的分组器主键集合
     * @return 结果
     */
    public int deleteGrouperDictByGrouperDictIds(String grouperDictIds);

    /**
     * 删除分组器信息
     *
     * @param grouperDictId 分组器主键
     * @return 结果
     */
    public int deleteGrouperDictByGrouperDictId(Long grouperDictId);

    List<GrouperDictExcVo> expectRemark(List<GrouperDictVo> grouperDictVos);

    void updateGrouperDictStatus(Long groupDictId, Integer status);

    void insertGrouperDictVo(GrouperDictVo grouperDictVo);

    void deleteGrouperDictByGrouperDictVo(Long groupDictId);

    void updateGrouperDictVo(GrouperDictVo grouperDictVo);
}
