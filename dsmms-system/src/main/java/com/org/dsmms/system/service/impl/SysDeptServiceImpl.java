package com.org.dsmms.system.service.impl;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;


import com.org.dsmms.common.config.ServerConfig;
import com.org.dsmms.common.core.domain.entity.*;
import com.org.dsmms.common.core.domain.vo.exc.SysDeptVoExc;
import com.org.dsmms.common.utils.ListUtil;
import com.org.dsmms.common.utils.file.FileUtils;
import com.org.dsmms.common.utils.poi.ExcelUtil;
import com.org.dsmms.system.mapper.SysDeptExtendMapper;
import com.org.dsmms.system.service.ISysUserService;
import org.apache.commons.lang3.ArrayUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.org.dsmms.common.constant.UserConstants;
import com.org.dsmms.common.core.domain.Ztree;
import com.org.dsmms.common.core.text.Convert;
import com.org.dsmms.common.exception.ServiceException;
import com.org.dsmms.common.utils.ShiroUtils;
import com.org.dsmms.common.utils.StringUtils;
import com.org.dsmms.common.utils.spring.SpringUtils;
import com.org.dsmms.system.mapper.SysDeptMapper;
import com.org.dsmms.system.service.ISysDeptService;
import org.springframework.util.ObjectUtils;
import org.springframework.web.multipart.MultipartFile;

/**
 * 部门管理 服务实现
 *
 * @author Captain
 */
@Service
public class SysDeptServiceImpl implements ISysDeptService {
    @Autowired
    private SysDeptMapper deptMapper;
    @Autowired
    private SysDeptExtendMapper sysDeptExtendMapper;
    @Autowired
    private ISysUserService sysUserService;
    @Value("${dsmms.profile}")
    private String profile;
    @Value("${dsmms.profileNew}")
    private String profileNew;
    @Autowired
    private ServerConfig serverConfig;

    /**
     * 查询部门管理数据
     *
     * @param dept 部门信息
     * @return 部门信息集合
     */
    @Override
//    @DataScope(deptAlias = "d")
    public List<SysDept> selectDeptList(SysDept dept) {
        return deptMapper.selectDeptList(dept);
    }

    /**
     * 查询部门管理树
     *
     * @param dept 部门信息
     * @return 所有部门信息
     */
    @Override
    public List<Ztree> selectDeptTree(SysDept dept) {
        List<SysDept> deptList = deptMapper.selectDeptList(dept);
        List<Ztree> ztrees = initZtree(deptList);
        return ztrees;
    }

    /**
     * 查询部门管理树（排除下级）
     *
     * @return 所有部门信息
     */
    @Override
    public List<Ztree> selectDeptTreeExcludeChild(SysDept dept) {
        Long excludeId = dept.getExcludeId();
        List<SysDept> depts = deptMapper.selectDeptList(dept);
        if (excludeId.intValue() > 0) {
            depts.removeIf(d -> d.getDeptId().intValue() == excludeId || ArrayUtils.contains(StringUtils.split(d.getAncestors(), ","), excludeId + ""));
        }
        List<Ztree> ztrees = initZtree(depts);
        return ztrees;
    }

    /**
     * 根据角色ID查询部门（数据权限）
     *
     * @param role 角色对象
     * @return 部门列表（数据权限）
     */
    @Override
    public List<Ztree> roleDeptTreeData(SysRole role) {
        Long roleId = role.getRoleId();
        List<Ztree> ztrees = new ArrayList<Ztree>();
        List<SysDept> deptList = SpringUtils.getAopProxy(this).selectDeptList(new SysDept());
        if (StringUtils.isNotNull(roleId)) {
            List<String> roleDeptList = deptMapper.selectRoleDeptTree(roleId);
            ztrees = initZtree(deptList, roleDeptList);
        } else {
            ztrees = initZtree(deptList);
        }
        return ztrees;
    }

    /**
     * 对象转部门树
     *
     * @param deptList 部门列表
     * @return 树结构列表
     */
    public List<Ztree> initZtree(List<SysDept> deptList) {
        return initZtree(deptList, null);
    }

    /**
     * 对象转部门树
     *
     * @param deptList     部门列表
     * @param roleDeptList 角色已存在菜单列表
     * @return 树结构列表
     */
    public List<Ztree> initZtree(List<SysDept> deptList, List<String> roleDeptList) {

        List<Ztree> ztrees = new ArrayList<Ztree>();
        boolean isCheck = StringUtils.isNotNull(roleDeptList);
        for (SysDept dept : deptList) {
            if (UserConstants.DEPT_NORMAL.equals(dept.getStatus())) {
                Ztree ztree = new Ztree();
                ztree.setId(dept.getDeptId());
                ztree.setpId(dept.getParentId());
                ztree.setName(dept.getDeptName());
                ztree.setTitle(dept.getDeptName());
                if (isCheck) {
                    ztree.setChecked(roleDeptList.contains(dept.getDeptId() + dept.getDeptName()));
                }
                ztrees.add(ztree);
            }
        }
        return ztrees;
    }

    /**
     * 查询部门人数
     *
     * @param parentId 部门ID
     * @return 结果
     */
    @Override
    public int selectDeptCount(Long parentId) {
        SysDept dept = new SysDept();
        dept.setParentId(parentId);
        return deptMapper.selectDeptCount(dept);
    }

    /**
     * 查询部门是否存在用户
     *
     * @param deptId 部门ID
     * @return 结果 true 存在 false 不存在
     */
    @Override
    public boolean checkDeptExistUser(Long deptId) {
        int result = deptMapper.checkDeptExistUser(deptId);
        return result > 0;
    }

    /**
     * 删除部门管理信息
     *
     * @param deptId 部门ID
     * @return 结果
     */
    @Override
    public int deleteDeptById(Long deptId) {
        int i = deptMapper.selectNormalChildrenDeptById(deptId);
        if (i == 0) {
            //允许删除
            deptMapper.deleteDeptById(deptId);
            return 0;
        } else return 1;
    }

    /**
     * 新增保存部门信息
     *
     * @param deptVo 部门信息
     * @return 结果
     */
    @Override
    @Transactional
    public int insertDeptVo(SysDeptVo deptVo) {
        SysDept sysDept = new SysDept();
        BeanUtils.copyProperties(deptVo, sysDept);
        //校验科室编码和名称，
        this.checkDeptNameUnique(sysDept);
        SysDept info = deptMapper.selectDeptById(deptVo.getParentId());
        // 如果父节点不为"正常"状态,则不允许新增子节点
        if (!UserConstants.DEPT_NORMAL.equals(String.valueOf(info.getStatus()))) {
            throw new RuntimeException("部门停用，不允许新增");
        }
        sysDept.setAncestors(info.getAncestors() + "," + deptVo.getParentId());
        deptMapper.insertDept(sysDept);
        SysDeptExtend sysDeptExtend = new SysDeptExtend();
        sysDeptExtend.setDeptId(sysDept.getDeptId());
        sysDeptExtend.setBedNumber(deptVo.getBedNumber());
        sysDeptExtend.setUserNumber(deptVo.getUserNumber());
        sysDeptExtendMapper.insertSysDeptExtend(sysDeptExtend);
        return 0;
    }

    @Override
    public int insertDept(SysDept dept) {
        SysDept info = deptMapper.selectDeptById(dept.getParentId());
        // 如果父节点不为"正常"状态,则不允许新增子节点
        if (!UserConstants.DEPT_NORMAL.equals(info.getStatus())) {
            throw new ServiceException("部门停用，不允许新增");
        }
        dept.setAncestors(info.getAncestors() + "," + dept.getParentId());
        deptMapper.insertDept(dept);
        return 0;
    }


    /**
     * 修改保存部门信息
     *
     * @param dept 部门信息
     * @return 结果
     */
    @Override
    @Transactional
    public int updateDept(SysDept dept) {
        SysDept newParentDept = deptMapper.selectDeptById(dept.getParentId());
        SysDept oldDept = selectDeptById(dept.getDeptId());
        if (StringUtils.isNotNull(newParentDept) && StringUtils.isNotNull(oldDept)) {
            String newAncestors = newParentDept.getAncestors() + "," + newParentDept.getDeptId();
            String oldAncestors = oldDept.getAncestors();
            dept.setAncestors(newAncestors);
            updateDeptChildren(dept.getDeptId(), newAncestors, oldAncestors);
        }
        int result = deptMapper.updateDept(dept);
        if (UserConstants.DEPT_NORMAL.equals(dept.getStatus()) && StringUtils.isNotEmpty(dept.getAncestors())
                && !StringUtils.equals("0", dept.getAncestors())) {
            // 如果该部门是启用状态，则启用该部门的所有上级部门
            updateParentDeptStatusNormal(dept);
        }
        return result;
    }

    /**
     * 修改该部门的父级部门状态
     *
     * @param dept 当前部门
     */
    private void updateParentDeptStatusNormal(SysDept dept) {
        String ancestors = dept.getAncestors();
        Long[] deptIds = Convert.toLongArray(ancestors);
        deptMapper.updateDeptStatusNormal(deptIds);
    }

    /**
     * 修改子元素关系
     *
     * @param deptId       被修改的部门ID
     * @param newAncestors 新的父ID集合
     * @param oldAncestors 旧的父ID集合
     */
    public void updateDeptChildren(Long deptId, String newAncestors, String oldAncestors) {
        List<SysDept> children = deptMapper.selectChildrenDeptById(deptId);
        for (SysDept child : children) {
            child.setAncestors(child.getAncestors().replaceFirst(oldAncestors, newAncestors));
        }
        if (children.size() > 0) {
            deptMapper.updateDeptChildren(children);
        }
    }

    /**
     * 根据部门ID查询信息
     *
     * @param deptId 部门ID
     * @return 部门信息
     */
    @Override
    public SysDept selectDeptById(Long deptId) {
        return deptMapper.selectDeptById(deptId);
    }

    /**
     * 根据ID查询所有子部门（正常状态）
     *
     * @param deptId 部门ID
     * @return 子部门数
     */
    @Override
    public int selectNormalChildrenDeptById(Long deptId) {
        return deptMapper.selectNormalChildrenDeptById(deptId);
    }

    /**
     * 校验部门名称是否唯一
     *
     * @param dept 部门信息
     * @return 结果
     */
    @Override
    public String checkDeptNameUnique(SysDept dept) {
        Long deptId = StringUtils.isNull(dept.getDeptId()) ? -1L : dept.getDeptId();
        SysDept info = deptMapper.checkDeptNameUnique(dept.getDeptName(), dept.getParentId());
        if (StringUtils.isNotNull(info) && info.getDeptId().longValue() != deptId.longValue()) {
            return UserConstants.DEPT_NAME_NOT_UNIQUE;
        }
        return UserConstants.DEPT_NAME_UNIQUE;
    }

    /**
     * 校验部门是否有数据权限
     *
     * @param deptId 部门id
     */
    @Override
    public void checkDeptDataScope(Long deptId) {
        if (!SysUser.isAdmin(ShiroUtils.getUserId())) {
            SysDept dept = new SysDept();
            dept.setDeptId(deptId);
            List<SysDept> depts = SpringUtils.getAopProxy(this).selectDeptList(dept);
            if (StringUtils.isEmpty(depts)) {
                throw new ServiceException("没有权限访问部门数据！");
            }
        }
    }

    @Override
    public List<SysDeptVo> selectDeptTreeMy(Long hospitalId) {
        List<SysDeptVo> sysDeptVos = deptMapper.selectByHospitalId(hospitalId);
        //添加用户数量
        List<SysUser> sysUsers = sysUserService.selectUserListVo(null, null, null);
        Map<Long, Integer> map = new HashMap<>();
        for (SysUser sysUser : sysUsers) {
            map.merge(sysUser.getDeptId(), 1, Integer::sum);
        }
        for (SysDeptVo sysDeptVo : sysDeptVos) {
            Integer userNumber = map.get(sysDeptVo.getDeptId());
            if (userNumber != null) {
                sysDeptVo.setUserNumber(userNumber);
            } else {
                sysDeptVo.setUserNumber(0);
            }
        }
        return sysDeptVos;
    }

    @Override
    @Transactional
    public void updateDeptVo(SysDeptVo sysDeptVo) {
        SysDept sysDept = new SysDept();
        BeanUtils.copyProperties(sysDeptVo, sysDept);
        this.checkDeptNameUnique(sysDept);
        SysDept newParentDept = deptMapper.selectDeptById(sysDept.getParentId());
        SysDept oldDept = selectDeptById(sysDept.getDeptId());
        if (StringUtils.isNotNull(newParentDept) && StringUtils.isNotNull(oldDept)) {
            String newAncestors = newParentDept.getAncestors() + "," + newParentDept.getDeptId();
            String oldAncestors = oldDept.getAncestors();
            sysDept.setAncestors(newAncestors);
            updateDeptChildren(sysDept.getDeptId(), newAncestors, oldAncestors);
        }
        deptMapper.updateDept(sysDept);
        SysDeptExtend sysDeptExtend = new SysDeptExtend();
        sysDeptExtend.setDeptId(sysDeptVo.getDeptId());
        sysDeptExtend.setBedNumber(sysDeptVo.getBedNumber());
        sysDeptExtend.setUserNumber(sysDeptVo.getUserNumber());
        sysDeptExtendMapper.updateSysDeptExtend(sysDeptExtend);
    }

    @Override
    @Transactional
    public void deleteDeptVoById(Long deptId) {
        Integer number = sysUserService.selectUserNumberBydeptId(deptId);
        if (number == 0) {
            //查询部门下是否有部门
            Integer deptNum = deptMapper.selectdeptNumByDeptId(deptId);
            if (deptNum == 0) {
                deptMapper.deleteDeptById(deptId);
                //此处注释为根据父类删除所有子类
                //deptMapper.deleteDeptVoById(deptId);
                List<SysDept> sysDepts = deptMapper.selectChildrenDeptById(deptId);
                List<Long> collect = sysDepts.stream().map(SysDept::getDeptId).collect(Collectors.toList());
                collect.add(deptId);
                sysDeptExtendMapper.deleteSysDeptExtendBySysDeptVoExtendIds(collect);
            } else {
                throw new RuntimeException("该医院下存在" + deptNum + "个部门,禁止删除");
            }
        } else {
            throw new RuntimeException("该部门存在" + number + "人使用,禁止删除");
        }
    }

    @Transactional
    @Override
    public void insertHospitalVo(SysHospitalVo sysHospitalVo) {
        SysDept sysDept = new SysDept();
        BeanUtils.copyProperties(sysHospitalVo, sysDept);
        //校验科室名称
        this.checkDeptNameUnique(sysDept);
        sysDept.setAncestors("0");
        deptMapper.insertDept(sysDept);
        SysDeptExtend sysDeptExtend = new SysDeptExtend();
        sysDeptExtend.setDeptId(sysDept.getDeptId());
        sysDeptExtend.setLevelName(sysHospitalVo.getHospitalLevelName());
        sysDeptExtend.setTypeName(sysHospitalVo.getHospitalTypeName());
        sysDeptExtend.setPlanRegionName(sysHospitalVo.getPlanASWholeName());
        sysDeptExtendMapper.insertSysDeptExtend(sysDeptExtend);
    }

    @Override
    @Transactional
    public void updateHospitalVo(SysHospitalVo sysHospitalVo) {
        SysDept sysDept = new SysDept();
        BeanUtils.copyProperties(sysHospitalVo, sysDept);
        this.checkDeptNameUnique(sysDept);
        deptMapper.updateDept(sysDept);
        SysDeptExtend sysDeptExtend = new SysDeptExtend();
        sysDeptExtend.setDeptId(sysHospitalVo.getDeptId());
        sysDeptExtend.setLevelName(sysHospitalVo.getHospitalLevelName());
        sysDeptExtend.setTypeName(sysHospitalVo.getHospitalTypeName());
        sysDeptExtend.setPlanRegionName(sysHospitalVo.getPlanASWholeName());
        sysDeptExtendMapper.updateSysDeptExtend(sysDeptExtend);
    }

    @Override
    public List<SysDeptVoExc> exceptRemark(List<SysDeptVo> sysDeptVos) {
        List<SysDeptVoExc> sysDeptVoExcs = new ArrayList<>();
        if (sysDeptVos.size() > 0) {
            for (SysDeptVo sysDeptVo : sysDeptVos) {
                SysDeptVoExc sysDeptExc = new SysDeptVoExc();
                BeanUtils.copyProperties(sysDeptVo, sysDeptExc);
                sysDeptVoExcs.add(sysDeptExc);
                //todo 未处理children
            }
        }
        return sysDeptVoExcs;
    }

    @Override
    public void updateDeptStatus(SysDept sysDept) {
        deptMapper.updateDeptStatus(sysDept);
    }

    @Override
    @Transactional
    public void uploadDept(String url, String hospitalId) {
        if (ShiroUtils.getIp() != null) {
            String ip = ShiroUtils.getIp();
            profileNew = "http://" + ip + ":8088/profile";
        }
        String urlNew = url.replace(profileNew, profile);
        List<SysDeptVo> deptVos = new ArrayList<>();
        InputStream is = null;
        try {
            is = new FileInputStream(new File(urlNew));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        ExcelUtil<SysDeptVo> util = new ExcelUtil<SysDeptVo>(SysDeptVo.class);
        try {
            deptVos = util.importExcel(is);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (is != null)
                    is.close();
            } catch (IOException e) {
                e.printStackTrace();
            } finally {
                FileUtils.deleteFile(urlNew);
            }
        }
        //导入判断
        Integer flag = judgeSameCode(deptVos, hospitalId);
        //执行批量导入
        if (flag == 0) {
            for (int i = 0; i < deptVos.size(); i++) {
                deptVos.get(i).setParentId(Long.parseLong(hospitalId));
                insertDeptVo(deptVos.get(i));
            }
        }

    }

    @Override
    public SysDept isExist(List<SysDept> allSysDepts, String deptName) {
        for (SysDept sysDept : allSysDepts) {
            if (deptName.equals(sysDept.getDeptName())) {
                return sysDept;
            }
        }
        return null;
    }

    @Override
    public Map<String, Long> selectDeptIdByCode(Set<String> deptCode) {
        Map<String, Long> map = new HashMap<>();
        List<SysDept> sysDepts = deptMapper.selectDeptIdByCode(deptCode);
        if (!ListUtil.isListEmpty(sysDepts)) {
            for (SysDept sysDept : sysDepts) {
                map.put(sysDept.getDeptCode(), sysDept.getDeptId());
            }
        }
        return map;
    }

    @Override
    public void uploadDept2(MultipartFile file, String hospitalId) {
        List<SysDeptVo> deptVos = new ArrayList<>();
        InputStream is = null;
        try {
            is = file.getInputStream();
            ExcelUtil<SysDeptVo> util = new ExcelUtil<SysDeptVo>(SysDeptVo.class);
            deptVos = util.importExcel(is);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (is != null)
                    is.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        //导入判断
        Integer flag = judgeSameCode(deptVos, hospitalId);
        //执行批量导入
        if (flag == 0) {
            for (int i = 0; i < deptVos.size(); i++) {
                deptVos.get(i).setParentId(Long.parseLong(hospitalId));
                insertDeptVo(deptVos.get(i));
            }
        }

    }

    @Override
    public String selectDeptCodeById(String deptId) {
        //查询部门信息
        if (StringUtils.isNotEmpty(deptId)) {
            SysDept sysDept = this.selectDeptById(Long.parseLong(deptId));
            if (ObjectUtils.isEmpty(sysDept)) {
                throw new RuntimeException("部门id不存在");
            } else {
                return sysDept.getDeptCode();
            }
        }
        return "";
    }

    private Integer judgeSameCode(List<SysDeptVo> deptVos, String hospitalId) {
        for (SysDeptVo sysDeptVo : deptVos) {
            if (StringUtils.isEmpty(sysDeptVo.getDeptName())) {
                throw new RuntimeException("院内科室名称为空");
            }
            if (sysDeptVo.getDeptName().equals("文本7个字符")) {
                throw new RuntimeException("请删除模板后使用");
            }
            if (StringUtils.isEmpty(sysDeptVo.getDeptCode())) {
                throw new RuntimeException("院内科室编码为空");
            }
            if (StringUtils.isEmpty(sysDeptVo.getLeader())) {
                throw new RuntimeException("科主任为空");
            }
            if (StringUtils.isEmpty(String.valueOf(sysDeptVo.getBedNumber()))) {
                throw new RuntimeException("床位数为空或不为数字类型");
            }
        }
        SysDept sysDept2 = new SysDept();
        sysDept2.setParentId(Long.parseLong(hospitalId));
        List<SysDept> sysDepts = deptMapper.selectDeptList(sysDept2);
        if (!ListUtil.isListEmpty(sysDepts)) {
            List<String> dbNames = sysDepts.stream().map(SysDept::getDeptName).collect(Collectors.toList());
            List<String> dbCodes = sysDepts.stream().map(SysDept::getDeptCode).collect(Collectors.toList());
            for (SysDeptVo sysDeptVo : deptVos) {
                if (dbNames.contains(sysDeptVo.getDeptName())) {
                    throw new RuntimeException("【" + sysDeptVo.getDeptName() + "】科室名称重复");
                } else {
                    dbNames.add(sysDeptVo.getDeptName());
                }
                if (dbCodes.contains(sysDeptVo.getDeptCode())) {
                    throw new RuntimeException("【" + sysDeptVo.getDeptCode() + "】科室代码重复");
                } else {
                    dbNames.add(sysDeptVo.getDeptCode());
                }
            }
        }
        return 0;
    }

}
