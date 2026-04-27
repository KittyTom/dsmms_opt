package com.org.dsmms.busi.homepage.service.impl;


import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.homepage.domain.ListFeeExt;
import com.org.dsmms.busi.homepage.mapper.ListFeeMapper;
import com.org.dsmms.busi.homepage.service.IListFeeExtService;
import com.org.dsmms.busi.homepage.service.IListFeeService;
import com.org.dsmms.busi.homepage.domain.ListFee;
import com.org.dsmms.busi.homepage.vo.SettlementListDetailVo;
import com.org.dsmms.busi.model.homepage.vo.ListFeeVo;
import com.org.dsmms.busi.settl.vo.PayByFoundVo;
import com.org.dsmms.common.core.text.Convert;
import com.org.dsmms.common.utils.html.EscapeUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import static com.org.dsmms.busi.BusiConstants.FEE_PLAN_SETTL_REL;

/**
 * 收费明细Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class ListFeeServiceImpl implements IListFeeService {
    @Autowired
    private ListFeeMapper listFeeMapper;
    @Autowired
    private IListFeeExtService listFeeExtService;

    /**
     * 查询收费明细
     *
     * @param listFeeId 收费明细主键
     * @return 收费明细
     */
    @Override
    public ListFee selectListFeeByListFeeId(Long listFeeId) {
        return listFeeMapper.selectListFeeByListFeeId(listFeeId);
    }

    /**
     * 查询收费明细列表
     *
     * @param listFee 收费明细
     * @return 收费明细
     */
    @Override
    public List<ListFee> selectListFeeList(ListFee listFee) {
        return listFeeMapper.selectListFeeList(listFee);
    }

    /**
     * 新增收费明细
     *
     * @param listFee 收费明细
     * @return 结果
     */
    @Override
    public int insertListFee(ListFee listFee) {
        return listFeeMapper.insertListFee(listFee);
    }

    /**
     * 修改收费明细
     *
     * @param listFee 收费明细
     * @return 结果
     */
    @Override
    public int updateListFee(ListFee listFee) {
        return listFeeMapper.updateListFee(listFee);
    }

    /**
     * 批量删除收费明细
     *
     * @param listFeeIds 需要删除的收费明细主键
     * @return 结果
     */
    @Override
    public int deleteListFeeByListFeeIds(String listFeeIds) {
        return listFeeMapper.deleteListFeeByListFeeIds(Convert.toStrArray(listFeeIds));
    }

    /**
     * 删除收费明细信息
     *
     * @param listFeeId 收费明细主键
     * @return 结果
     */
    @Override
    public int deleteListFeeByListFeeId(Long listFeeId) {
        return listFeeMapper.deleteListFeeByListFeeId(listFeeId);
    }

    @Override
    @Transactional
    public void updateListFeeAndExt(SettlementListDetailVo settlementListDetailVo) {
        List<ListFeeVo> listFees = settlementListDetailVo.getListFees();
        for (ListFeeVo listFeeVo : listFees) {
            ListFee listFee = new ListFee();
            BeanUtils.copyProperties(listFeeVo, listFee);
            this.updateListFee(listFee);
            ListFeeExt listFeeExt = listFee.getListFeeExt();
            listFeeExtService.updateListFeeExt(listFeeExt);
        }

    }

    @Override
    public void deleteListFeeByAdmission(String admissionNo) {
        listFeeMapper.deleteListFeeByAdmission(admissionNo);
    }

    //将费用中基金部分分离
    @Override
    public List<PayByFoundVo> dealListFeeToPayByFoundVo(List<ListFeeVo> listFeeVos) {
        List<PayByFoundVo> list = new ArrayList<>();
        Iterator<ListFeeVo> iterator = listFeeVos.iterator();
        Set<String> planSettle = FEE_PLAN_SETTL_REL.keySet();
        while (iterator.hasNext()) {
            ListFeeVo listFeeVo = iterator.next();
            if (BusiConstants.LIST_FEE_TYPE_40010001.get(3).equals(listFeeVo.getItemId()) || BusiConstants.LIST_FEE_TYPE_40020001.get(3).equals(listFeeVo.getItemId()) || BusiConstants.LIST_FEE_TYPE_40030001.get(3).equals(listFeeVo.getItemId()) || BusiConstants.LIST_FEE_TYPE_40040001.get(3).equals(listFeeVo.getItemId())) {
                PayByFoundVo payByFoundVo = new PayByFoundVo();
                BeanUtils.copyProperties(listFeeVo, payByFoundVo);
                payByFoundVo.setFundPayType("personalMethod");
                list.add(payByFoundVo);
                iterator.remove();
            } else if (BusiConstants.LIST_FEE_TYPE_30070001.equals(listFeeVo.getItemId()) || BusiConstants.LIST_FEE_TYPE_30060001.get(3).equals(listFeeVo.getItemId()) || BusiConstants.LIST_FEE_TYPE_30050001.get(3).equals(listFeeVo.getItemId()) || BusiConstants.LIST_FEE_TYPE_30040001.get(3).equals(listFeeVo.getItemId()) || BusiConstants.LIST_FEE_TYPE_30030001.get(3).equals(listFeeVo.getItemId())) {
                PayByFoundVo payByFoundVo = new PayByFoundVo();
                BeanUtils.copyProperties(listFeeVo, payByFoundVo);
                payByFoundVo.setFundPayType("elseMethod");
                list.add(payByFoundVo);
                iterator.remove();
            } else if (BusiConstants.LIST_FEE_TYPE_30010001.get(3).equals(listFeeVo.getItemId())) {
                PayByFoundVo payByFoundVo = new PayByFoundVo();
                BeanUtils.copyProperties(listFeeVo, payByFoundVo);
                payByFoundVo.setFundPayType("medicalInsuranceMethod");
                list.add(payByFoundVo);
                iterator.remove();
            } else if (planSettle.contains(listFeeVo.getItemId())) {
                PayByFoundVo payByFoundVo = new PayByFoundVo();
                BeanUtils.copyProperties(listFeeVo, payByFoundVo);
                payByFoundVo.setFundPayType("FJ");
                list.add(payByFoundVo);
                iterator.remove();
            }

        }
        return list;
    }

    @Override
    public BigDecimal queryFee(String itemType, String admissionNo) {
        BigDecimal cost = new BigDecimal(-1);
        ListFee listFee1 = new ListFee();
        listFee1.setItemId(itemType);
        listFee1.setAdmissionNo(admissionNo);
        List<ListFee> listFeess = selectListFeeList(listFee1);
        if (listFeess.size() > 0) {
            cost = listFeess.get(0).getCosts();
            if (cost != null) {
                cost = listFeess.get(0).getCosts();
            }
        }
        return cost;
    }

    @Override
    public ListFee selectListFeeByItemId(String admissionNo, String itemId) {
        //获取到住院总费用
        ListFee listFee1 = new ListFee();
        listFee1.setItemId(itemId);
        listFee1.setAdmissionNo(admissionNo);
        List<ListFee> listFeess = listFeeMapper.selectListFeeList(listFee1);
        if (listFeess.size() == 0) {
            listFee1.setItemId("69");
            listFeess = listFeeMapper.selectListFeeList(listFee1);
        }
        if (listFeess.size() > 0) {
            return listFeess.get(0);
        } else {
            throw new RuntimeException("总费用获取失败");
        }
    }
}
