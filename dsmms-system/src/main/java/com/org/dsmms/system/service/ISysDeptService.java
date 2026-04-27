package com.org.dsmms.system.service;

import java.util.List;
import java.util.Map;
import java.util.Set;

import com.org.dsmms.common.core.domain.Ztree;
import com.org.dsmms.common.core.domain.entity.SysDept;
import com.org.dsmms.common.core.domain.entity.SysDeptVo;
import com.org.dsmms.common.core.domain.entity.SysHospitalVo;
import com.org.dsmms.common.core.domain.entity.SysRole;
import com.org.dsmms.common.core.domain.vo.exc.SysDeptVoExc;
import org.springframework.web.multipart.MultipartFile;


/**
 * 部门管理 服务层
 *
 * @author Captain
 */
public interface ISysDeptService {
    /**
     * 查询部门管理数据
     *
     * @param dept 部门信息
     * @return 部门信息集合
     */
    public List<SysDept> selectDeptList(SysDept dept);

    /**
     * 查询部门管理树
     *
     * @param dept 部门信息
     * @return 所有部门信息
     */
    public List<Ztree> selectDeptTree(SysDept dept);

    /**
     * 查询部门管理树（排除下级）
     *
     * @param dept 部门信息
     * @return 所有部门信息
     */
    public List<Ztree> selectDeptTreeExcludeChild(SysDept dept);

    /**
     * 根据角色ID查询菜单
     *
     * @param role 角色对象
     * @return 菜单列表
     */
    public List<Ztree> roleDeptTreeData(SysRole role);

    /**
     * 查询部门人数
     *
     * @param parentId 父部门ID
     * @return 结果
     */
    public int selectDeptCount(Long parentId);

    /**
     * 查询部门是否存在用户
     *
     * @param deptId 部门ID
     * @return 结果 true 存在 false 不存在
     */
    public boolean checkDeptExistUser(Long deptId);

    /**
     * 删除部门管理信息
     *
     * @param deptId 部门ID
     * @return 结果
     */
    public int deleteDeptById(Long deptId);

    /**
     * 新增保存部门信息
     *
     * @param deptVo 部门信息
     * @return 结果
     */
    public int insertDeptVo(SysDeptVo deptVo);

    public int insertDept(SysDept dept);

    /**
     * 修改保存部门信息
     *
     * @param dept 部门信息
     * @return 结果
     */
    public int updateDept(SysDept dept);

    /**
     * 根据部门ID查询信息
     *
     * @param deptId 部门ID
     * @return 部门信息
     */
    public SysDept selectDeptById(Long deptId);

    /**
     * 根据ID查询所有子部门（正常状态）
     *
     * @param deptId 部门ID
     * @return 子部门数
     */
    public int selectNormalChildrenDeptById(Long deptId);

    /**
     * 校验部门名称是否唯一
     *
     * @param dept 部门信息
     * @return 结果
     */
    public String checkDeptNameUnique(SysDept dept);

    /**
     * 校验部门是否有数据权限
     *
     * @param deptId 部门id
     */
    public void checkDeptDataScope(Long deptId);

    List<SysDeptVo> selectDeptTreeMy(Long hospitalId);

    void updateDeptVo(SysDeptVo sysDeptVo);

    void deleteDeptVoById(Long deptId);

    void insertHospitalVo(SysHospitalVo sysHospitalVo);

    void updateHospitalVo(SysHospitalVo sysHospitalVo);

    List<SysDeptVoExc> exceptRemark(List<SysDeptVo> sysDeptVos);

    void updateDeptStatus(SysDept sysDept);

    /**
     * @description:导入部门接口
     * @Param : url
     * @Param : hospitalId
     * @Date: 2023/7/20 11:07
     * @Return: void
     */
    void uploadDept(String url, String hospitalId);

    SysDept isExist(List<SysDept> allSysDepts, String deptName);

    /**
     * @param deptCode
     * @description:查询Id通过code
     * @Param : deptCode
     * @Date: 2023/10/25 10:16
     * @Return: Long
     */
    Map<String, Long> selectDeptIdByCode(Set<String> deptCode);

    /**
     * @description:导入部门数据
     * @Param : file
     * @Date: 2023/12/5 16:51
     * @Return: void
     */
    void uploadDept2(MultipartFile file, String hospitalId);

    /**
     * @description: 通过科室id查询科室编码
     * @Param : deptId
     * @Date: 2023/12/25 15:43
     * @Return: String
     */
    String selectDeptCodeById(String deptId);
}
