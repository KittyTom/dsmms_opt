package com.org.dsmms.busi.common.controller;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.org.dsmms.busi.common.domain.GrouperDict;
import com.org.dsmms.busi.common.domain.GrouperDictVo;
import com.org.dsmms.busi.common.domain.SettleGrouperRel;
import com.org.dsmms.busi.common.service.IGrouperDictService;
import com.org.dsmms.busi.common.service.ISettleGrouperRelService;
import com.org.dsmms.busi.common.vo.exc.GrouperDictExcVo;
import com.org.dsmms.common.core.domain.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author 不知名小卒
 * @create 2022-11-25 13:48
 * @Describe 分组器配置接口
 */
@Api(value = "分组器配置接口", tags = {"分组器配置接口"})
@RestController
@RequestMapping("/GrouperDict")
public class GrouperDictController {
    @Autowired
    private IGrouperDictService grouperDictService;
    @Autowired
    private ISettleGrouperRelService settleGrouperRelService;

    @ApiOperation("分组器查询接口(分页查询)")
    @GetMapping("/queryAll")
    public R<PageInfo<GrouperDictExcVo>> queryAllGroup(@RequestParam("pageSize") int pageSize, @RequestParam("pageIndex") int pageIndex) {
        PageHelper.startPage(pageIndex, pageSize);
        List<GrouperDictVo> grouperDictVos = grouperDictService.selectGrouperDictList(new GrouperDict());
        List<GrouperDictExcVo> grouperDictExcVos = grouperDictService.expectRemark(grouperDictVos);
        PageInfo<GrouperDictExcVo> pageInfo = new PageInfo<>(grouperDictExcVos);
        PageInfo<GrouperDictVo> pageInfo1 = new PageInfo<>(grouperDictVos);
        pageInfo.setTotal(pageInfo1.getTotal());
        return R.ok(pageInfo);
    }

    @ApiOperation("新建分组器接口")
    @PostMapping("/addGroup")
    public R<String> addGroup(@RequestBody GrouperDictVo grouperDictVo) {
        grouperDictService.insertGrouperDictVo(grouperDictVo);
          return R.ok("新建分组器成功");
    }

    @ApiOperation("删除分组器接口")
    @DeleteMapping("/deleteGroup")
    public R<String> deleteGroup(@RequestParam("groupDictId") Long groupDictId) {
        grouperDictService.deleteGrouperDictByGrouperDictVo(groupDictId);

        return R.ok("删除分组器成功");
    }

    @ApiOperation("修改分组器接口")
    @PutMapping("/updateGroup")
    public R<String> updateGroup(@RequestBody GrouperDictVo grouperDictVo) {
        grouperDictService.updateGrouperDictVo(grouperDictVo);
           return R.ok("修改分组器成功");
    }

    @ApiOperation("通过GroupDictId查找GroupDict")
    @GetMapping("/queryByGroupDictId")
    public R<GrouperDict> queryByGroupDictId(@RequestParam("GroupDictId") Long groupDictId) {
        GrouperDict grouperDict = grouperDictService.selectGrouperDictByGrouperDictId(groupDictId);
        return R.ok(grouperDict);
    }

    @ApiOperation("批量删除分组器接口")
    @DeleteMapping("/deleteGrous")
    public R<String> deleteGroup(@RequestParam("groupDictIds") String groupDictIds) {
        grouperDictService.deleteGrouperDictByGrouperDictIds(groupDictIds);
        return R.ok("批量删除分组器成功");
    }

    @ApiOperation("修改分组器状态")
    @PutMapping("/updateGroupStatus")
    public R<String> updateGroup(@RequestParam("groupDictId") Long groupDictId, @RequestParam("status") Integer status) {
        GrouperDict grouperDict = new GrouperDict();
        grouperDictService.updateGrouperDictStatus(groupDictId, status);
        return R.ok("修改分组器状态成功");
    }

}
