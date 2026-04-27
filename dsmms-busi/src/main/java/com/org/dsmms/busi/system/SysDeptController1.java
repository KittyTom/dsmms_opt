package com.org.dsmms.busi.system;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;


import com.org.dsmms.common.core.domain.R;
import com.org.dsmms.common.core.domain.entity.SysDept;

import com.org.dsmms.common.core.domain.entity.SysDeptVo;
import com.org.dsmms.common.core.domain.entity.SysHospitalVo;
import com.org.dsmms.common.core.domain.vo.exc.SysDeptVoExc;
import com.org.dsmms.common.utils.file.FileUtils;
import com.org.dsmms.common.utils.poi.ExcelUtil;
import com.org.dsmms.system.service.ISysDeptService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * @author 不知名小卒
 * @create 2022-12-29 19:29
 * @Describe
 */
@Api(value = "科室管理接口", tags = {"科室管理接口"})
@RestController
@RequestMapping("/sys/dept")
public class SysDeptController1 {
    @Autowired
    private ISysDeptService sysDeptService;


    @ApiOperation("查询科室接口")
    @GetMapping("/list")
    public R<PageInfo<SysDeptVoExc>> queryDept(@RequestParam("hospitalId") Long hospitalId,
                                               @RequestParam("pageIndex") int pageIndex,
                                               @RequestParam("pageSize") int pageSize) {
        PageHelper.startPage(pageIndex, pageSize);
        List<SysDeptVo> sysDeptVos = sysDeptService.selectDeptTreeMy(hospitalId);
        //List<SysDeptVo> sysDeptVos1 = DeptHelper.bulidTree(sysDeptVos, hospitalId);
        List<SysDeptVoExc> sysDeptVoExcs = sysDeptService.exceptRemark(sysDeptVos);
        PageHelper.clearPage();
        PageInfo<SysDeptVo> pageInfo1 = new PageInfo<SysDeptVo>(sysDeptVos);
        PageInfo<SysDeptVoExc> pageInfo = new PageInfo<>(sysDeptVoExcs);
        pageInfo.setTotal(pageInfo1.getTotal());

        return R.ok(pageInfo);
    }

    @ApiOperation("查询全部科室")
    @GetMapping("/allList")
    public R<List<SysDeptVoExc>> queryAllDept(@RequestParam("hospitalId") Long hospitalId) {
        List<SysDeptVo> sysDeptVos = sysDeptService.selectDeptTreeMy(hospitalId);
        List<SysDeptVoExc> sysDeptVoExcs = sysDeptService.exceptRemark(sysDeptVos);
        return R.ok(sysDeptVoExcs);
    }

    @ApiOperation("添加科室接口")
    @PostMapping("/addDept")
    public R<String> addDept(@RequestBody SysDeptVo sysDeptVo) {
        sysDeptService.insertDeptVo(sysDeptVo);
        return R.ok("部门添加成功");
    }

    @ApiOperation("修改科室接口")
    @PutMapping("/updateDept")
    public R<String> updateDept(@RequestBody SysDeptVo sysDeptVo) {
        sysDeptService.updateDeptVo(sysDeptVo);
        return R.ok("部门修改成功");
    }

    @ApiOperation("删除科室接口")
    @DeleteMapping("/deleteByDeptId")
    private R<String> deleteDept(@RequestParam("deptId") Long deptId) {
        sysDeptService.deleteDeptVoById(deptId);
        return R.ok("删除科室完成");
    }

    @ApiOperation("添加医院接口")
    @PostMapping("/addHospital")
    public R<String> addDept(@RequestBody SysHospitalVo sysHospitalVo) {
        sysDeptService.insertHospitalVo(sysHospitalVo);
        return R.ok("医院添加成功");
    }

    @ApiOperation("修改医院接口")
    @PutMapping("/updateHospital")
    public R<String> updateDept(@RequestBody SysHospitalVo sysHospitalVo) {
        sysDeptService.updateHospitalVo(sysHospitalVo);
        return R.ok("医院修改成功");
    }

    @ApiOperation("删除医院接口")
    @DeleteMapping("/deleteByHospitalId")
    private R<String> deleteByHospitalId(@RequestParam("hospitalId") Long hospitalId) {
        sysDeptService.deleteDeptVoById(hospitalId);
        return R.ok("删除医院接口");
    }

    @ApiOperation("导入部门字典接口")
    @PostMapping("/excel/upload")
    public R<String> uploadDept(@RequestParam("url") String url, @RequestParam("hospitalId") String hospitalId) {
        sysDeptService.uploadDept(url, hospitalId);
        return R.ok("部门文件导入成功");
    }

    @ApiOperation("导入部门字典接口_新版")
    @PostMapping("/excel/uploadNew")
    public R<String> uploadDept(@RequestParam("file") MultipartFile file, @RequestParam("hospitalId") String hospitalId) {
        sysDeptService.uploadDept2(file, hospitalId);
        return R.ok("部门文件导入成功");
    }

    @ApiOperation("修改科室状态")
    @PutMapping("/updateDeptStatus")
    public R<String> updateDeptStatus(@RequestParam("deptId") Long deptId, @ApiParam("0正常,1停用") @RequestParam("status") Integer status) {
        SysDept sysDept = new SysDept();
        sysDept.setDeptId(deptId);
        sysDept.setStatus(status);
        sysDeptService.updateDeptStatus(sysDept);
        return R.ok("修改科室状态");
    }
}
