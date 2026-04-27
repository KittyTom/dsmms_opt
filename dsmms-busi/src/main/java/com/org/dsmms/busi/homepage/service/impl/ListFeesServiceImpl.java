package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.ListFee;
import com.org.dsmms.busi.homepage.domain.ListFeeExt;
import com.org.dsmms.busi.homepage.domain.ListFees;
import com.org.dsmms.busi.homepage.mapper.ListFeesMapper;
import com.org.dsmms.busi.homepage.service.IListFeesService;
import com.org.dsmms.busi.model.homepage.vo.ListFeeVo;
import com.org.dsmms.common.core.text.Convert;
import com.org.dsmms.common.utils.ListUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 费用明细Service业务层处理
 *
 * @author Captain
 * @date 2023-09-05
 */
@Service
public class ListFeesServiceImpl implements IListFeesService {
    @Autowired
    private ListFeesMapper listFeesMapper;

    /**
     * 查询费用明细
     *
     * @param listFeeId 费用明细主键
     * @return 费用明细
     */
    @Override
    public ListFees selectListFeesByListFeeId(Long listFeeId) {
        return listFeesMapper.selectListFeesByListFeeId(listFeeId);
    }

    /**
     * 查询费用明细列表
     *
     * @param listFees 费用明细
     * @return 费用明细
     */
    @Override
    public List<ListFees> selectListFeesList(ListFees listFees) {
        return listFeesMapper.selectListFeesList(listFees);
    }

    /**
     * 新增费用明细
     *
     * @param listFees 费用明细
     * @return 结果
     */
    @Override
    public int insertListFees(ListFees listFees) {
        return listFeesMapper.insertListFees(listFees);
    }

    /**
     * 修改费用明细
     *
     * @param listFees 费用明细
     * @return 结果
     */
    @Override
    public int updateListFees(ListFees listFees) {
        return listFeesMapper.updateListFees(listFees);
    }

    /**
     * 批量删除费用明细
     *
     * @param listFeeIds 需要删除的费用明细主键
     * @return 结果
     */
    @Override
    public int deleteListFeesByListFeeIds(String listFeeIds) {
        return listFeesMapper.deleteListFeesByListFeeIds(Convert.toStrArray(listFeeIds));
    }

    /**
     * 删除费用明细信息
     *
     * @param listFeeId 费用明细主键
     * @return 结果
     */
    @Override
    public int deleteListFeesByListFeeId(Long listFeeId) {
        return listFeesMapper.deleteListFeesByListFeeId(listFeeId);
    }

    @Override
    public ListFees selectListFeesByItemType(String admissionNo, String itemType) {
        ListFees queryFee = new ListFees();
        queryFee.setItemId(itemType);
        List<ListFees> listFees = listFeesMapper.selectListFeesList(queryFee);
        if (!ListUtil.isListEmpty(listFees)) {
            return listFees.get(0);
        }
        return null;
    }

    @Override
    public ListFees getTotalAmount(String admissionNo) {
        return this.selectListFeesByItemType(admissionNo, "10010001");
    }

    @Override
    public Map<String, ListFees> selectListFeesByItemTypes(String admissionNo, List<String> itemTypes) {
        List<ListFees> listFeess = listFeesMapper.selectListFeesListByItemTypes(admissionNo, itemTypes);
        Map<String, ListFees> resultMap = new HashMap<>();
        for (ListFees listFees : listFeess) {
            resultMap.put(listFees.getItemId(), listFees);
        }
        return resultMap;
    }

    @Override
    public List<ListFeeVo> getListFeeVo(String admissionNo) {
        ListFees queryListFees = new ListFees();
        queryListFees.setAdmissionNo(admissionNo);
        List<ListFees> listFees = this.selectListFeesList(queryListFees);
        List<ListFeeVo> listFeeVos = listFees.stream().map((model) -> {
            ListFeeVo listFeeVo = new ListFeeVo();        //添加listFeeExt信息
            BeanUtils.copyProperties(model, listFeeVo);
            listFeeVo.setCosts(model.getCosts());
            return listFeeVo;
        }).collect(Collectors.toList());
        return listFeeVos;
    }

    @Override
    public void deleteListFeesByAdmissionNo(String admissionNo) {
        listFeesMapper.deleteListFeesByAdmissionNo(admissionNo);
    }
}
