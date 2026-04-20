package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import com.utils.*;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;
import com.annotation.SysLog;

import com.entity.ZhishileixingEntity;
import com.entity.view.ZhishileixingView;

import com.service.ZhishileixingService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 知识类型
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-03 19:36:47
 */
@RestController
@RequestMapping("/zhishileixing")
public class ZhishileixingController {
    @Autowired
    private ZhishileixingService zhishileixingService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ZhishileixingEntity zhishileixing,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<ZhishileixingEntity> ew = new EntityWrapper<ZhishileixingEntity>();


        //查询结果
		PageUtils page = zhishileixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zhishileixing), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }


    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ZhishileixingEntity zhishileixing,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<ZhishileixingEntity> ew = new EntityWrapper<ZhishileixingEntity>();

        //查询结果
		PageUtils page = zhishileixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zhishileixing), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ZhishileixingEntity zhishileixing){
       	EntityWrapper<ZhishileixingEntity> ew = new EntityWrapper<ZhishileixingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( zhishileixing, "zhishileixing"));
        return R.ok().put("data", zhishileixingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ZhishileixingEntity zhishileixing){
        EntityWrapper< ZhishileixingEntity> ew = new EntityWrapper< ZhishileixingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( zhishileixing, "zhishileixing"));
		ZhishileixingView zhishileixingView =  zhishileixingService.selectView(ew);
		return R.ok("查询知识类型成功").put("data", zhishileixingView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ZhishileixingEntity zhishileixing = zhishileixingService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zhishileixing,deSens);
        return R.ok().put("data", zhishileixing);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ZhishileixingEntity zhishileixing = zhishileixingService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zhishileixing,deSens);
        return R.ok().put("data", zhishileixing);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增知识类型")
    public R save(@RequestBody ZhishileixingEntity zhishileixing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zhishileixing);
        zhishileixingService.insert(zhishileixing);
        return R.ok().put("data",zhishileixing.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增知识类型")
    @RequestMapping("/add")
    public R add(@RequestBody ZhishileixingEntity zhishileixing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zhishileixing);
        zhishileixingService.insert(zhishileixing);
        return R.ok().put("data",zhishileixing.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改知识类型")
    public R update(@RequestBody ZhishileixingEntity zhishileixing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zhishileixing);
        //全部更新
        zhishileixingService.updateById(zhishileixing);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除知识类型")
    public R delete(@RequestBody Long[] ids){
        zhishileixingService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
