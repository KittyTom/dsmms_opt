package com.org.dsmms.busi.homepage.service.impl;

import java.util.List;

import com.org.dsmms.busi.attr.domain.AttrValue;
import com.org.dsmms.busi.attr.service.IAttrValueService;
import com.org.dsmms.busi.homepage.mapper.ListOperationMapper;
import com.org.dsmms.busi.homepage.service.IListOperationService;
import com.org.dsmms.busi.homepage.domain.ListOperation;
import com.org.dsmms.common.core.text.Convert;
import com.org.dsmms.common.utils.DateUtils;
import com.org.dsmms.common.utils.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;


/**
 * 手术列Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class ListOperationServiceImpl implements IListOperationService {
    @Autowired
    private ListOperationMapper listOperationMapper;
    @Autowired
    private IAttrValueService attrValueService;

    /**
     * 查询手术列
     *
     * @param listOperationId 手术列主键
     * @return 手术列
     */
    @Override
    public ListOperation selectListOperationByListOperationId(Long listOperationId) {
        return listOperationMapper.selectListOperationByListOperationId(listOperationId);
    }

    /**
     * 查询手术列列表
     *
     * @param listOperation 手术列
     * @return 手术列
     */
    @Override
    public List<ListOperation> selectListOperationList(ListOperation listOperation) {
        return listOperationMapper.selectListOperationList(listOperation);
    }

    /**
     * 新增手术列
     *
     * @param listOperation 手术列
     * @return 结果
     */
    @Override
    public int insertListOperation(ListOperation listOperation) {
        return listOperationMapper.insertListOperation(listOperation);
    }

    /**
     * 修改手术列
     *
     * @param listOperation 手术列
     * @return 结果
     */
    @Override
    public int updateListOperation(ListOperation listOperation) {
        return listOperationMapper.updateListOperation(listOperation);
    }

    /**
     * 批量删除手术列
     *
     * @param listOperationIds 需要删除的手术列主键
     * @return 结果
     */
    @Override
    public int deleteListOperationByListOperationIds(String listOperationIds) {
        return listOperationMapper.deleteListOperationByListOperationIds(Convert.toStrArray(listOperationIds));
    }

    /**
     * 删除手术列信息
     *
     * @param listOperationId 手术列主键
     * @return 结果
     */
    @Override
    public int deleteListOperationByListOperationId(Long listOperationId) {
        return listOperationMapper.deleteListOperationByListOperationId(listOperationId);
    }

    @Override
    public List<ListOperation> selectListOperationByHomePageIdANDAdmissionNo(String admissionNo) {
        List<ListOperation> listOperations = listOperationMapper.selectListOperationListByHomePageIdANDAdmissionNo(admissionNo);
        return listOperations;
    }

    @Override
    public void deleteListOperationByAdmissionNo(String admissionNo) {
        listOperationMapper.deleteListOperationByAdmissionNo(admissionNo);
    }

    @Override
    public void checklistOperation(ListOperation listOperation) {

        //手术及操作日期
//        if (ObjectUtils.isEmpty(listOperation.getOperationDate())) {
//            String dateTemple = "yyyy-MM-dd HH:mm:ss";
////            if (!DateUtils.validateTimeFormat(String.valueOf(listOperation.getOperationDate()))) {
//                throw new RuntimeException("日期未填写或格式错误" + "[" + dateTemple + "]");
////            }
//        }
        //麻醉方式
//        if (StringUtils.isEmpty(listOperation.getAnaesthesiaType())) {
//            throw new RuntimeException("麻醉方式未填写");
//        }
//        AttrValue attrValue = new AttrValue();
//        //麻醉方式代码
//        attrValue.setAttrId(201010110l);
//        attrValue.setAttrValueName(listOperation.getAnaesthesiaType());
//        List<AttrValue> attrValues = attrValueService.selectAttrValueList(attrValue);
//        if (attrValues.size() > 0) {
//            listOperation.setAnaesthesiaType(String.valueOf(attrValues.get(0).getAttrValue()));
//        } else {
//            throw new RuntimeException("麻醉方式未找到");
//        }

//        //术者医生姓名
//        if (StringUtils.isEmpty(listOperation.getOperationDoctorName())) {
//            throw new RuntimeException("术者医生姓名未填写");
//        }
//
//        //术者医生代码
//        if (StringUtils.isEmpty(listOperation.getOperationDoctorCode())) {
//            throw new RuntimeException("术者医生代码未填写");
//        }
//
//        //麻醉医生姓名
//        if (StringUtils.isEmpty(listOperation.getAnesthesiologistName())) {
//            throw new RuntimeException("麻醉医生姓名未填写");
//        }
//
//        //麻醉医师代码
//        if (StringUtils.isEmpty(listOperation.getAnesthesiologistCode())) {
//            throw new RuntimeException("麻醉医生代码未填写");
//        }
//        //手术开始时间
//        if (StringUtils.isEmpty(String.valueOf(listOperation.getOperationDate()))) {
//            throw new RuntimeException("手术日期开始日期未填写");
//        }
//        //手术结束时间
//        if (StringUtils.isEmpty(String.valueOf(listOperation.getOperationFinishDate()))) {
//            throw new RuntimeException("手术结束日期未填写");
//        }

    }
}
