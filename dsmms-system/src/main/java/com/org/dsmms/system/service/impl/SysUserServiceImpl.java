package com.org.dsmms.system.service.impl;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import javax.validation.Validator;

import com.org.dsmms.common.core.domain.entity.*;
import com.org.dsmms.common.core.domain.vo.exc.SysDeptExc;
import com.org.dsmms.common.core.domain.vo.exc.SysRoleExc;
import com.org.dsmms.common.core.domain.entity.SysRole;
import com.org.dsmms.common.core.domain.vo.exc.SysUserExc;
import com.org.dsmms.common.utils.ListUtil;
import com.org.dsmms.common.utils.bean.BeanUtils;
import com.org.dsmms.common.utils.file.FileUtils;
import com.org.dsmms.common.utils.poi.ExcelUtil;

import com.org.dsmms.system.dto.SSOInfo;
import com.org.dsmms.system.mapper.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import com.org.dsmms.common.annotation.DataScope;
import com.org.dsmms.common.constant.UserConstants;
import com.org.dsmms.common.core.text.Convert;
import com.org.dsmms.common.exception.ServiceException;
import com.org.dsmms.common.utils.ShiroUtils;
import com.org.dsmms.common.utils.StringUtils;
import com.org.dsmms.common.utils.bean.BeanValidators;
import com.org.dsmms.common.utils.security.Md5Utils;
import com.org.dsmms.common.utils.spring.SpringUtils;
import com.org.dsmms.system.domain.SysPost;
import com.org.dsmms.system.domain.SysUserPost;
import com.org.dsmms.system.domain.SysUserRole;
import com.org.dsmms.system.service.ISysConfigService;
import com.org.dsmms.system.service.ISysUserService;
import org.springframework.web.multipart.MultipartFile;

import static com.org.dsmms.common.utils.ShiroUtils.getLoginName;

/**
 * 用户 业务层处理
 *
 * @author Captain
 */
@Service
public class SysUserServiceImpl implements ISysUserService {
    private static final Logger log = LoggerFactory.getLogger(SysUserServiceImpl.class);

    @Autowired
    private SysUserMapper userMapper;
    @Autowired
    private ISysUserService userService;
    @Autowired
    private SysDeptMapper deptMapper;
    @Autowired
    private SysRoleMapper roleMapper;

    @Autowired
    private SysPostMapper postMapper;

    @Autowired
    private SysUserPostMapper userPostMapper;

    @Autowired
    private SysUserRoleMapper userRoleMapper;

    @Autowired
    private ISysConfigService configService;


    @Autowired
    protected Validator validator;

    @Value("${dsmms.profile}")
    private String profile;
    @Value("${dsmms.profileNew}")
    private String profileNew;

    /**
     * 根据条件分页查询用户列表
     *
     * @param user 用户信息
     * @return 用户信息集合信息
     */
    @Override
    @DataScope(deptAlias = "d", userAlias = "u")
    public List<SysUser> selectUserList(SysUser user) {
        return userMapper.selectUserList(user);
    }

    /**
     * 根据条件分页查询已分配用户角色列表
     *
     * @param user 用户信息
     * @return 用户信息集合信息
     */
    @Override
    @DataScope(deptAlias = "d", userAlias = "u")
    public List<SysUser> selectAllocatedList(SysUser user) {
        return userMapper.selectAllocatedList(user);
    }

    /**
     * 根据条件分页查询未分配用户角色列表
     *
     * @param user 用户信息
     * @return 用户信息集合信息
     */
    @Override
    @DataScope(deptAlias = "d", userAlias = "u")
    public List<SysUser> selectUnallocatedList(SysUser user) {
        return userMapper.selectUnallocatedList(user);
    }

    /**
     * 通过用户名查询用户
     *
     * @param userName 用户名
     * @return 用户对象信息
     */
    @Override
    public SysUser selectUserByLoginName(String userName) {
        return userMapper.selectUserByLoginName(userName);
    }

    /**
     * 通过手机号码查询用户
     *
     * @param phoneNumber 手机号码
     * @return 用户对象信息
     */
    @Override
    public SysUser selectUserByPhoneNumber(String phoneNumber) {
        return userMapper.selectUserByPhoneNumber(phoneNumber);
    }

    /**
     * 通过邮箱查询用户
     *
     * @param email 邮箱
     * @return 用户对象信息
     */
    @Override
    public SysUser selectUserByEmail(String email) {
        return userMapper.selectUserByEmail(email);
    }

    /**
     * 通过用户ID查询用户
     *
     * @param userId 用户ID
     * @return 用户对象信息
     */
    @Override
    public SysUser selectUserById(Long userId) {
        return userMapper.selectUserById(userId);
    }

    /**
     * 通过用户ID查询用户和角色关联
     *
     * @param userId 用户ID
     * @return 用户和角色关联列表
     */
    @Override
    public List<SysUserRole> selectUserRoleByUserId(Long userId) {
        return userRoleMapper.selectUserRoleByUserId(userId);
    }

    /**
     * 通过用户ID删除用户
     *
     * @param userId 用户ID
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteUserById(Long userId) {
        // 删除用户与角色关联
        userRoleMapper.deleteUserRoleByUserId(userId);
        // 删除用户与岗位表
        userPostMapper.deleteUserPostByUserId(userId);
        return userMapper.deleteUserById(userId);
    }

    /**
     * 批量删除用户信息
     *
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteUserByIds(String ids) {
        Long[] userIds = Convert.toLongArray(ids);
        for (Long userId : userIds) {
            checkUserAllowed(new SysUser(userId));
            checkUserDataScope(userId);
        }
        // 删除用户与角色关联
        userRoleMapper.deleteUserRole(userIds);
        // 删除用户与岗位关联
        userPostMapper.deleteUserPost(userIds);
        return userMapper.deleteUserByIds(userIds);
    }

    /**
     * 新增保存用户信息
     *
     * @param user 用户信息
     * @return 结果
     */
    @Override
    @Transactional
    public int insertUser(SysUser user) {
        // 新增用户信息
        int rows = userMapper.insertUser(user);
        // 新增用户岗位关联
        insertUserPost(user);
        // 新增用户与角色管理
        insertUserRole(user.getUserId(), user.getRoleIds());
        return rows;
    }

    /**
     * 注册用户信息
     *
     * @param user 用户信息
     * @return 结果
     */
    @Override
    public boolean registerUser(SysUser user) {
        user.setUserType(UserConstants.REGISTER_USER_TYPE);
        return userMapper.insertUser(user) > 0;
    }

    /**
     * 修改保存用户信息
     *
     * @param user 用户信息
     * @return 结果
     */
    @Override
    @Transactional
    public int updateUser(SysUser user) {
        Long userId = user.getUserId();
        // 删除用户与角色关联
        userRoleMapper.deleteUserRoleByUserId(userId);
        // 新增用户与角色管理
        insertUserRole(user.getUserId(), user.getRoleIds());
        // 删除用户与岗位关联
        userPostMapper.deleteUserPostByUserId(userId);
        // 新增用户与岗位管理
        insertUserPost(user);
        return userMapper.updateUser(user);
    }

    /**
     * 修改用户个人详细信息
     *
     * @param user 用户信息
     * @return 结果
     */
    @Override
    public int updateUserInfo(SysUser user) {
        return userMapper.updateUser(user);
    }

    /**
     * 用户授权角色
     *
     * @param userId  用户ID
     * @param roleIds 角色组
     */
    @Override
    @Transactional
    public void insertUserAuth(Long userId, Long[] roleIds) {
        userRoleMapper.deleteUserRoleByUserId(userId);
        insertUserRole(userId, roleIds);
    }

    /**
     * 修改用户密码
     *
     * @param user 用户信息
     * @return 结果
     */
    @Override
    public int resetUserPwd(SysUser user) {
        return updateUserInfo(user);
    }

    /**
     * 新增用户角色信息
     *
     * @param userId  用户ID
     * @param roleIds 角色组
     */
    public void insertUserRole(Long userId, Long[] roleIds) {
        if (StringUtils.isNotNull(roleIds)) {
            // 新增用户与角色管理
            List<SysUserRole> list = new ArrayList<SysUserRole>();
            for (Long roleId : roleIds) {
                SysUserRole ur = new SysUserRole();
                ur.setUserId(userId);
                ur.setRoleId(roleId);
                list.add(ur);
            }
            if (list.size() > 0) {
                userRoleMapper.batchUserRole(list);
            }
        }
    }

    /**
     * 新增用户岗位信息
     *
     * @param user 用户对象
     */
    public void insertUserPost(SysUser user) {
        Long[] posts = user.getPostIds();
        if (StringUtils.isNotNull(posts)) {
            // 新增用户与岗位管理
            List<SysUserPost> list = new ArrayList<SysUserPost>();
            for (Long postId : posts) {
                SysUserPost up = new SysUserPost();
                up.setUserId(user.getUserId());
                up.setPostId(postId);
                list.add(up);
            }
            if (list.size() > 0) {
                userPostMapper.batchUserPost(list);
            }
        }
    }

    /**
     * 校验用户名称是否唯一
     *
     * @param user 用户信息
     * @return 结果
     */
    @Override
    public String checkLoginNameUnique(SysUser user) {
        Long userId = StringUtils.isNull(user.getUserId()) ? -1L : user.getUserId();
        SysUser info = userMapper.checkLoginNameUnique(user.getLoginName());
        if (StringUtils.isNotNull(info) && info.getUserId().longValue() != userId.longValue()) {
            return UserConstants.USER_NAME_NOT_UNIQUE;
        }
        return UserConstants.USER_NAME_UNIQUE;
    }

    /**
     * 校验手机号码是否唯一
     *
     * @param user 用户信息
     * @return
     */
    @Override
    public String checkPhoneUnique(SysUser user) {
        Long userId = StringUtils.isNull(user.getUserId()) ? -1L : user.getUserId();
        SysUser info = userMapper.checkPhoneUnique(user.getPhonenumber());
        if (StringUtils.isNotNull(info) && info.getUserId().longValue() != userId.longValue()) {
            return UserConstants.USER_PHONE_NOT_UNIQUE;
        }
        return UserConstants.USER_PHONE_UNIQUE;
    }

    /**
     * 校验email是否唯一
     *
     * @param user 用户信息
     * @return
     */
    @Override
    public String checkEmailUnique(SysUser user) {
        Long userId = StringUtils.isNull(user.getUserId()) ? -1L : user.getUserId();
        SysUser info = userMapper.checkEmailUnique(user.getEmail());
        if (StringUtils.isNotNull(info) && info.getUserId().longValue() != userId.longValue()) {
            return UserConstants.USER_EMAIL_NOT_UNIQUE;
        }
        return UserConstants.USER_EMAIL_UNIQUE;
    }

    /**
     * 校验用户是否允许操作
     *
     * @param user 用户信息
     */
    @Override
    public void checkUserAllowed(SysUser user) {
        if (StringUtils.isNotNull(user.getUserId()) && user.isAdmin()) {
            throw new ServiceException("不允许操作超级管理员用户");
        }
    }

    /**
     * 校验用户是否有数据权限
     *
     * @param userId 用户id
     */
    @Override
    public void checkUserDataScope(Long userId) {
        if (!SysUser.isAdmin(ShiroUtils.getUserId())) {
            SysUser user = new SysUser();
            user.setUserId(userId);
            List<SysUser> users = SpringUtils.getAopProxy(this).selectUserList(user);
            if (StringUtils.isEmpty(users)) {
                throw new ServiceException("没有权限访问用户数据！");
            }
        }
    }

    /**
     * 查询用户所属角色组
     *
     * @param userId 用户ID
     * @return 结果
     */
    @Override
    public String selectUserRoleGroup(Long userId) {
        List<SysRole> list = roleMapper.selectRolesByUserId(userId);
        if (CollectionUtils.isEmpty(list)) {
            return StringUtils.EMPTY;
        }
        return list.stream().map(SysRole::getRoleName).collect(Collectors.joining(","));
    }

    /**
     * 查询用户所属岗位组
     *
     * @param userId 用户ID
     * @return 结果
     */
    @Override
    public String selectUserPostGroup(Long userId) {
        List<SysPost> list = postMapper.selectPostsByUserId(userId);
        if (CollectionUtils.isEmpty(list)) {
            return StringUtils.EMPTY;
        }
        return list.stream().map(SysPost::getPostName).collect(Collectors.joining(","));
    }

    /**
     * 导入用户数据
     *
     * @param userList        用户数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName        操作用户
     * @return 结果
     */
    @Override
    public String importUser(List<SysUser> userList, Boolean isUpdateSupport, String operName) {
        if (StringUtils.isNull(userList) || userList.size() == 0) {
            throw new ServiceException("导入用户数据不能为空！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        String password = configService.selectConfigByKey("sys.user.initPassword");
        for (SysUser user : userList) {
            try {
                // 验证是否存在这个用户
                SysUser u = userMapper.selectUserByLoginName(user.getLoginName());
                if (StringUtils.isNull(u)) {
                    BeanValidators.validateWithException(validator, user);
                    user.setPassword(Md5Utils.hash(user.getLoginName() + password));
                    user.setCreateBy(operName);
                    this.insertUser(user);
                    successNum++;
                    successMsg.append("<br/>" + successNum + "、账号 " + user.getLoginName() + " 导入成功");
                } else if (isUpdateSupport) {
                    BeanValidators.validateWithException(validator, user);
                    checkUserAllowed(user);
                    checkUserDataScope(user.getUserId());
                    user.setUpdateBy(operName);
                    this.updateUser(user);
                    successNum++;
                    successMsg.append("<br/>" + successNum + "、账号 " + user.getLoginName() + " 更新成功");
                } else {
                    failureNum++;
                    failureMsg.append("<br/>" + failureNum + "、账号 " + user.getLoginName() + " 已存在");
                }
            } catch (Exception e) {
                failureNum++;
                String msg = "<br/>" + failureNum + "、账号 " + user.getLoginName() + " 导入失败：";
                failureMsg.append(msg + e.getMessage());
                log.error(msg, e);
            }
        }
        if (failureNum > 0) {
            failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据格式不正确，错误如下：");
            throw new ServiceException(failureMsg.toString());
        } else {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
        }
        return successMsg.toString();
    }

    /**
     * 用户状态修改
     *
     * @param user 用户信息
     * @return 结果
     */
    @Override
    public int changeStatus(SysUser user) {
        return userMapper.updateUser(user);
    }

    @Override
    public List<SysUser> selectUserListVo(String nameOrstaffCode, Long deptId, Long roleId) {
        List<SysUser> userVos = userMapper.selectUserListVo(nameOrstaffCode, deptId, roleId);
        return userVos;
    }

    @Override
    @Transactional
    public Integer insertUserVo(SysUser user) {
        if (UserConstants.USER_NAME_NOT_UNIQUE.equals(userService.checkLoginNameUnique(user))) {
            throw new RuntimeException("新增用户'" + user.getLoginName() + "'失败，登录账号已存在");
        }

        int rows = userMapper.insertUser(user);
        // 新增用户与角色管理
        insertUserRole(user.getUserId(), user.getRoleIds());
        return rows;
    }

    @Override
    public void updateUserVo(SysUser user) {
        Long userId = user.getUserId();
        //校验用户是否唯一
        if (UserConstants.USER_NAME_NOT_UNIQUE.equals(userService.checkLoginNameUnique(user))) {
            throw new RuntimeException("新增用户'" + user.getLoginName() + "'失败，登录账号已存在");
        }
        // 删除用户与角色关联
        userRoleMapper.deleteUserRoleByUserId(userId);
        // 新增用户与角色管理
        insertUserRole(user.getUserId(), user.getRoleIds());
        userMapper.updateUser(user);
    }

    @Override
    public void deleteUserByIdVo(Long userId) {
        // 删除用户与角色关联
        userRoleMapper.deleteUserRoleByUserId(userId);
        userMapper.deleteUserById(userId);
    }

    @Override
    public void deleteUserByIdsVo(String ids) {
        Long[] userIds = Convert.toLongArray(ids);
        for (Long userId : userIds) {
            checkUserAllowed(new SysUser(userId));
            checkUserDataScope(userId);
        }
        // 删除用户与角色关联
        userRoleMapper.deleteUserRole(userIds);
        userMapper.deleteUserByIds(userIds);
    }

    @Override
    public void updateUserStatus(Long userId, Integer status) {
        SysUser sysUser = new SysUser();
        sysUser.setUserId(userId);
        sysUser.setStatus(status);
        userMapper.updateUserStatus(sysUser);
    }

    @Override
    public void insertUserExcel(SysUserExcel sysUserExcel) {
        SysUser sysUser = new SysUser();
        sysUser.setUserName(sysUserExcel.getUserName());
        sysUser.setStaffCode(sysUserExcel.getJobNumber());
        sysUser.setLoginName(sysUserExcel.getUserName());
        //todo 主诊组未添加
        sysUser.setDeptId(sysUserExcel.getDeptId());
        sysUser.setRoleIds(sysUserExcel.getRoleIds());
        insertUserVo(sysUser);
    }

    @Override
    public String judgeDeptAndRole(List<SysUserExcel> sysUserExcels) {
        List<SysDept> sysDepts = deptMapper.selectDeptList(new SysDept());
        for (SysUserExcel sysUserExcel : sysUserExcels) {
            if (sysUserExcel.getDeptName() == null) {
                throw new RuntimeException("部门名称为空");
            }
            int flag = 0;
            for (SysDept sysDept : sysDepts) {
                if (sysDept.getDeptName().equals(sysUserExcel.getDeptName())) {
                    sysUserExcel.setDeptId(sysDept.getDeptId());
                    flag = 1;
                    break;
                }
            }
            if (flag == 0) {
                return "[" + sysUserExcel.getDeptName() + "]" + "部门名称不存在";
            }
        }
        for (SysUserExcel sysUserExcel : sysUserExcels) {
            if (StringUtils.isEmpty(sysUserExcel.getUserName())) {
                throw new RuntimeException("用户姓名为空");
            }
            if (StringUtils.isEmpty(sysUserExcel.getJobNumber())) {
                throw new RuntimeException("院内工号为空");
            }
        }
        List<SysRole> sysRoles = roleMapper.selectRoleList(new SysRole());
        for (SysUserExcel sysUserExcel : sysUserExcels) {
            if (sysUserExcel.getUserRole() == null) {
                throw new RuntimeException("账号角色为空");
            }
            String userRole = sysUserExcel.getUserRole();
//            String[] split = userRole.split(",");
//            Long[] roleIds = new Long[split.length];
//            for (int i = 0; i < split.length; i++) {
//                int flag = 0;
//                for (SysRole sysRole : sysRoles) {
//                    if (sysRole.getRoleName().equals(split[i])) {
//                        flag = 1;
//                        roleIds[i] = sysRole.getRoleId();
//                        break;
//                    }
//                }
//                if (flag == 0) {
//                    return "[" + sysUserExcel.getUserRole() + "]" + "角色名称不存在";
//                }
//            }
            int flag = 0;
            for (SysRole sysRole : sysRoles) {
                if (sysRole.getRoleName().equals(sysUserExcel.getUserRole())) {
                    sysUserExcel.setRoleIds(new Long[]{sysRole.getRoleId()});
                    flag = 1;
                    break;
                }
            }
            if (flag == 0) {
                return "[" + sysUserExcel.getUserRole() + "]" + "角色名称不存在";
            }

        }
        return "0";
    }

    @Override
    public SysUserVo querySysUserVo(Object principal) {
        SysUserVo sysUserVo = new SysUserVo();
        if (principal != null) {
            SysUser sysUser = (SysUser) principal;
            BeanUtils.copyProperties(sysUser, sysUserVo);
            //设置性别和账号状态
            sysUserVo.setSex(sysUser.getSex());
            sysUserVo.setStatus(sysUser.getStatus());
            //添加部门信息
            Long deptId = sysUser.getDeptId();
            SysDept sysDept = deptMapper.selectDeptById(deptId);
            if (sysDept != null) {
                sysUserVo.setDept(sysDept);
                //添加医院信息
                String[] ancestors = sysDept.getAncestors().split(",");
                sysUserVo.setHospital(deptMapper.selectHospitalByHospitalId(Long.parseLong(ancestors[1])));
            }
        }
        //删除重要数据
        this.desenUserVo(sysUserVo);
        return sysUserVo;
    }

    private void desenUserVo(SysUserVo sysUserVo) {


    }

    @Override
    public List<SysUserExc> exceptRemark(List<SysUser> sysUsers) {
        List<SysUserExc> sysUserExcs = new ArrayList<>();
        if (sysUsers.size() > 0) {
            for (SysUser sysUser : sysUsers) {
                SysUserExc sysUserExc = new SysUserExc();
                BeanUtils.copyProperties(sysUser, sysUserExc);
                //添加部门
                if (sysUser.getDept() != null) {
                    SysDept dept = sysUser.getDept();
                    SysDeptExc sysDeptExc = new SysDeptExc();
                    BeanUtils.copyProperties(dept, sysDeptExc);
                    sysUserExc.setDept(sysDeptExc);
                }
                //添加角色
                List<SysRoleExc> sysRoleExcs = new ArrayList<>();
                if (sysUser.getRoles().size() > 0) {
                    List<SysRole> roles = sysUser.getRoles();
                    for (SysRole sysRole : roles) {
                        SysRoleExc sysRoleExc = new SysRoleExc();
                        BeanUtils.copyProperties(sysRole, sysRoleExc);
                        sysRoleExcs.add(sysRoleExc);
                    }
                }
                sysUserExc.setRoles(sysRoleExcs);
                sysUserExcs.add(sysUserExc);
            }
        }
        return sysUserExcs;
    }

    @Override
    public Integer selectUserNumberBydeptId(Long deptId) {

        return userMapper.selectUserNumberBydeptId(deptId);
    }

    @Override
    @Transactional
    public void uploadUsers(String url) {
        if (ShiroUtils.getIp() != null) {
            String ip = ShiroUtils.getIp();
            profileNew = "http://" + ip + ":8088/profile";
        }
        String urlNew = url.replace(profileNew, profile);
        List<SysUserExcel> sysUserExcels = new ArrayList<>();
        InputStream is = null;
        try {
            is = new FileInputStream(new File(urlNew));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        ExcelUtil<SysUserExcel> util = new ExcelUtil<SysUserExcel>(SysUserExcel.class);
        try {
            sysUserExcels = util.importExcel(is);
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
        //判断用户是否重名
        judgeLoginNumber(sysUserExcels);
        //判断科室和角色是否合规
        String msg = judgeDeptAndRole(sysUserExcels);
        //judgeLoginNumber(sysUserExcels);
        if (msg.equals("0")) {
            //执行批量导入
            for (int i = 0; i < sysUserExcels.size(); i++) {
                insertUserExcel(sysUserExcels.get(i));
            }
        } else {
            throw new RuntimeException(msg);
        }
    }

    @Override
    public void uploadUsers2(MultipartFile file) {
        List<SysUserExcel> sysUserExcels = new ArrayList<>();
        InputStream is = null;
        try {
            is = file.getInputStream();
        } catch (Exception e) {
            e.printStackTrace();
        }
        ExcelUtil<SysUserExcel> util = new ExcelUtil<SysUserExcel>(SysUserExcel.class);
        try {
            sysUserExcels = util.importExcel(is);
        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            try {
                if (is != null)
                    is.close();
            } catch (IOException e) {
                e.printStackTrace();
            } finally {
            }
        }
        //判断用户是否重名
        judgeLoginNumber(sysUserExcels);
        //判断科室和角色是否合规
        String msg = judgeDeptAndRole(sysUserExcels);
        //judgeLoginNumber(sysUserExcels);
        if (msg.equals("0")) {
            //执行批量导入
            for (int i = 0; i < sysUserExcels.size(); i++) {
                insertUserExcel(sysUserExcels.get(i));
            }
        } else {
            throw new RuntimeException(msg);
        }
    }


    //判断用户登录账号导入是否重复
    private void judgeLoginNumber(List<SysUserExcel> sysUserExcels) {
        List<SysUser> sysUsers = userMapper.selectUserList(new SysUser());
        if (!ListUtil.isListEmpty(sysUsers)) {
            List<String> dbLoginNames = sysUsers.stream().map(SysUser::getLoginName).collect(Collectors.toList());
            List<String> dbStaffCodes = sysUsers.stream().map(SysUser::getStaffCode).collect(Collectors.toList());


            for (SysUserExcel sysUserExcel : sysUserExcels) {
                if (dbLoginNames.contains(sysUserExcel.getUserName())) {
                    throw new RuntimeException("【" + sysUserExcel.getUserName() + "】重复,禁止添加");
                } else {
                    dbLoginNames.add(sysUserExcel.getUserName());
                }
                if (dbStaffCodes.contains(sysUserExcel.getJobNumber())) {
                    throw new RuntimeException("【" + sysUserExcel.getJobNumber() + "】重复,禁止添加");
                } else {
                    dbStaffCodes.add(sysUserExcel.getJobNumber());
                }
                if (sysUserExcel.getUserName().equals("文本40个字符")) {
                    throw new RuntimeException("请删除模板后使用");
                }
            }
        }
    }


}
