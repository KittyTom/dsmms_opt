package com.org.dsmms.busi.common.service.impl;

import com.org.dsmms.busi.common.domain.GrouperDict;
import com.org.dsmms.busi.common.domain.GrouperDictVo;
import com.org.dsmms.busi.common.domain.SettleDict;
import com.org.dsmms.busi.common.domain.SettleGrouperRel;
import com.org.dsmms.busi.common.mapper.GrouperDictMapper;
import com.org.dsmms.busi.common.service.IGrouperDictService;
import com.org.dsmms.busi.common.service.ISettleDictService;
import com.org.dsmms.busi.common.service.ISettleGrouperRelService;
import com.org.dsmms.busi.common.vo.exc.GrouperDictExcVo;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * 分组器Service业务层处理
 *
 * @author Captain
 * @date 2022-11-20
 */
@Service
public class GrouperDictServiceImpl implements IGrouperDictService {
    @Autowired
    private GrouperDictMapper grouperDictMapper;
    @Autowired
    private ISettleGrouperRelService settleGrouperRelService;
    @Autowired
    private ISettleDictService settleDictService;

    /**
     * 查询分组器
     *
     * @param grouperDictId 分组器主键
     * @return 分组器
     */
    @Override
    public GrouperDict selectGrouperDictByGrouperDictId(Long grouperDictId) {
        return grouperDictMapper.selectGrouperDictByGrouperDictId(grouperDictId);
    }

    /**
     * 查询分组器列表
     *
     * @param grouperDict 分组器
     * @return 分组器
     */
    @Override
    public List<GrouperDictVo> selectGrouperDictList(GrouperDict grouperDict) {
        return grouperDictMapper.selectGrouperDictListVo(grouperDict);
    }

    /**
     * 新增分组器
     *
     * @param grouperDict 分组器
     * @return 结果
     */
    @Override
    public int insertGrouperDict(GrouperDict grouperDict) {

        return grouperDictMapper.insertGrouperDict(grouperDict);
    }

    /**
     * 修改分组器
     *
     * @param grouperDict 分组器
     * @return 结果
     */
    @Override
    public int updateGrouperDict(GrouperDict grouperDict) {
        return grouperDictMapper.updateGrouperDict(grouperDict);
    }

    /**
     * 批量删除分组器
     *
     * @param grouperDictIds 需要删除的分组器主键
     * @return 结果
     */
    @Override
    public int deleteGrouperDictByGrouperDictIds(String grouperDictIds) {
        String[] strings = Convert.toStrArray(grouperDictIds);
        for (int i = 0; i < strings.length; i++) {
            settleGrouperRelService.deleteSettleGrouperRelByGroupeId(Long.parseLong(strings[i]));
        }
        return grouperDictMapper.deleteGrouperDictByGrouperDictIds(strings);
    }

    /**
     * 删除分组器信息
     *
     * @param grouperDictId 分组器主键
     * @return 结果
     */
    @Override
    public int deleteGrouperDictByGrouperDictId(Long grouperDictId) {
        return grouperDictMapper.deleteGrouperDictByGrouperDictId(grouperDictId);
    }

    @Override
    public List<GrouperDictExcVo> expectRemark(List<GrouperDictVo> grouperDictVos) {
        List<GrouperDictExcVo> grouperDictExcVos = new ArrayList<>();
        if (grouperDictVos.size() > 0) {
            for (GrouperDictVo grouperDictVo : grouperDictVos) {
                GrouperDictExcVo grouperDictExcVo = new GrouperDictExcVo();
                BeanUtils.copyProperties(grouperDictVo, grouperDictExcVo);
                grouperDictExcVos.add(grouperDictExcVo);
            }
        }
        return grouperDictExcVos;
    }

    @Override
    public void updateGrouperDictStatus(Long groupDictId, Integer status) {
        grouperDictMapper.updateGrouperDictStatus(groupDictId, status);

    }

    @Override
    @Transactional
    public void insertGrouperDictVo(GrouperDictVo grouperDictVo) {
        dealGroupNameAndSettleId(grouperDictVo);
        GrouperDict grouperDict = new GrouperDict();
        BeanUtils.copyProperties(grouperDictVo, grouperDict);
        insertGrouperDict(grouperDict);
        settleGrouperRelService.insertSettleGrouperRel(new SettleGrouperRel(grouperDictVo.getSettleId(), grouperDict.getGrouperDictId()));
    }

    @Override
    @Transactional
    public void deleteGrouperDictByGrouperDictVo(Long groupDictId) {
        deleteGrouperDictByGrouperDictId(groupDictId);
        SettleGrouperRel settleGrouperRel = new SettleGrouperRel();
        settleGrouperRel.setGrouperDictId(groupDictId);
        settleGrouperRelService.deleteSettleGrouperRelByGroupeId(groupDictId);
    }

    @Override
    @Transactional
    public void updateGrouperDictVo(GrouperDictVo grouperDictVo) {
        GrouperDict grouperDict = new GrouperDict();
        BeanUtils.copyProperties(grouperDictVo, grouperDict);
        updateGrouperDict(grouperDict);
        settleGrouperRelService.deleteSettleGrouperRelByGroupeId(grouperDictVo.getGrouperDictId());
        settleGrouperRelService.insertSettleGrouperRel(new SettleGrouperRel(grouperDictVo.getSettleId(), grouperDictVo.getGrouperDictId()));

    }

    private void dealGroupNameAndSettleId(GrouperDictVo grouperDictVo) {
        String grouperDictCode = grouperDictVo.getGrouperDictCode();
        if ("1".equals(grouperDictCode)) {
            grouperDictVo.setGrouperDictName("DRG国标分组器");
        } else if ("2".equals(grouperDictCode)) {
            grouperDictVo.setGrouperDictName("DRG当地分组器");
        } else if ("3".equals(grouperDictCode)) {
            grouperDictVo.setGrouperDictName("DIP国标分组器");
        } else if ("4".equals(grouperDictCode)) {
            grouperDictVo.setGrouperDictName("DIP当地分组器");
        }
        String settleCode = grouperDictVo.getSettleCode();
        SettleDict settleDict = new SettleDict();
        settleDict.setSettleCode(settleCode);
        List<SettleDict> settleDicts = settleDictService.selectSettleDictList(settleDict);
        // todo 这里应该会查出来很多条不是一条，需要注意
        if (settleDicts.size() > 0) {
            grouperDictVo.setSettleId(settleDicts.get(0).getSettleDictId());
        }
    }

}
