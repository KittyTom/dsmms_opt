package com.org.dsmms.busi.homepage.service.impl;

import java.util.List;

import com.org.dsmms.busi.homepage.domain.MedicalHomePage;
import com.org.dsmms.busi.homepage.mapper.ListOperationDetailMapper;
import com.org.dsmms.busi.homepage.service.IListOperationDetailService;
import com.org.dsmms.busi.homepage.domain.ListOperationDetail;
import com.org.dsmms.common.core.text.Convert;
import com.org.dsmms.common.utils.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


/**
 * 手术明细Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class ListOperationDetailServiceImpl implements IListOperationDetailService {
    @Autowired
    private ListOperationDetailMapper listOperationDetailMapper;

    /**
     * 查询手术明细
     *
     * @param listOperationDetailId 手术明细主键
     * @return 手术明细
     */
    @Override
    public ListOperationDetail selectListOperationDetailByListOperationDetailId(Long listOperationDetailId) {
        return listOperationDetailMapper.selectListOperationDetailByListOperationDetailId(listOperationDetailId);
    }

    /**
     * 查询手术明细列表
     *
     * @param listOperationDetail 手术明细
     * @return 手术明细
     */
    @Override
    public List<ListOperationDetail> selectListOperationDetailList(ListOperationDetail listOperationDetail) {
        return listOperationDetailMapper.selectListOperationDetailList(listOperationDetail);
    }

    /**
     * 新增手术明细
     *
     * @param listOperationDetail 手术明细
     * @return 结果
     */
    @Override
    public int insertListOperationDetail(ListOperationDetail listOperationDetail) {
        return listOperationDetailMapper.insertListOperationDetail(listOperationDetail);
    }

    /**
     * 修改手术明细
     *
     * @param listOperationDetail 手术明细
     * @return 结果
     */
    @Override
    public int updateListOperationDetail(ListOperationDetail listOperationDetail) {
        return listOperationDetailMapper.updateListOperationDetail(listOperationDetail);
    }

    /**
     * 批量删除手术明细
     *
     * @param listOperationDetailIds 需要删除的手术明细主键
     * @return 结果
     */
    @Override
    public int deleteListOperationDetailByListOperationDetailIds(String listOperationDetailIds) {
        return listOperationDetailMapper.deleteListOperationDetailByListOperationDetailIds(Convert.toStrArray(listOperationDetailIds));
    }

    /**
     * 删除手术明细信息
     *
     * @param listOperationDetailId 手术明细主键
     * @return 结果
     */
    @Override
    public int deleteListOperationDetailByListOperationDetailId(Long listOperationDetailId) {
        return listOperationDetailMapper.deleteListOperationDetailByListOperationDetailId(listOperationDetailId);
    }

    @Override
    public List<ListOperationDetail> selectListOperationDetailByHomePageIdANDAdmissionNo(String admissionNo) {
        List<ListOperationDetail> listOperationDetails = listOperationDetailMapper.selectListOperationDetailByHomePageIdANDAdmissionNo(admissionNo);
        return listOperationDetails;
    }

    @Override
    public void deleteListOperationDetailByAdmissionNo(String admissionNo) {
        listOperationDetailMapper.deleteListOperationDetailByAdmissionNo(admissionNo);
    }

    @Override
    public void checkListOperationDetail(ListOperationDetail listOperationDetail) {
        //手术类别
        String isMajorIden = listOperationDetail.getIsMajorIden();
        if (!("1".equals(isMajorIden) || "0".equals(isMajorIden))) {
            throw new RuntimeException("手术类别设置错误");
        }
        //手术操作名称
        if (StringUtils.isEmpty(listOperationDetail.getOperationName())) {
            throw new RuntimeException("手术操作名称为空");
        }
        //手术编码
        if (StringUtils.isEmpty(listOperationDetail.getOperationCode())) {
            throw new RuntimeException("手术操作代码为空");
        }

    }

    @Override
    public List<ListOperationDetail> selectAllMainOperDetailList() {
        return listOperationDetailMapper.selectAllMainOperDetailList();
    }

    @Override
    public ListOperationDetail isListOperExist(List<ListOperationDetail> listOperationDetails, String admissionNo) {
        for (ListOperationDetail listOperationDetail : listOperationDetails) {
            if (listOperationDetail.getAdmissionNo().equals(admissionNo)
            ) {
                return listOperationDetail;
            }
        }
        return null;
    }
}

