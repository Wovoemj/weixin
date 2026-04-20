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

import com.entity.ShijianleixingEntity;
import com.entity.view.ShijianleixingView;

import com.service.ShijianleixingService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 事件类型
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-03 19:36:48
 */
@RestController
@RequestMapping("/shijianleixing")
public class ShijianleixingController {
    @Autowired
    private ShijianleixingService shijianleixingService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ShijianleixingEntity shijianleixing,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<ShijianleixingEntity> ew = new EntityWrapper<ShijianleixingEntity>();


        //查询结果
		PageUtils page = shijianleixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shijianleixing), params), params));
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
    public R list(@RequestParam Map<String, Object> params,ShijianleixingEntity shijianleixing,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<ShijianleixingEntity> ew = new EntityWrapper<ShijianleixingEntity>();

        //查询结果
		PageUtils page = shijianleixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shijianleixing), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ShijianleixingEntity shijianleixing){
       	EntityWrapper<ShijianleixingEntity> ew = new EntityWrapper<ShijianleixingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( shijianleixing, "shijianleixing"));
        return R.ok().put("data", shijianleixingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ShijianleixingEntity shijianleixing){
        EntityWrapper< ShijianleixingEntity> ew = new EntityWrapper< ShijianleixingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( shijianleixing, "shijianleixing"));
		ShijianleixingView shijianleixingView =  shijianleixingService.selectView(ew);
		return R.ok("查询事件类型成功").put("data", shijianleixingView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ShijianleixingEntity shijianleixing = shijianleixingService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(shijianleixing,deSens);
        return R.ok().put("data", shijianleixing);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ShijianleixingEntity shijianleixing = shijianleixingService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(shijianleixing,deSens);
        return R.ok().put("data", shijianleixing);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增事件类型")
    public R save(@RequestBody ShijianleixingEntity shijianleixing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(shijianleixing);
        shijianleixingService.insert(shijianleixing);
        return R.ok().put("data",shijianleixing.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增事件类型")
    @RequestMapping("/add")
    public R add(@RequestBody ShijianleixingEntity shijianleixing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(shijianleixing);
        shijianleixingService.insert(shijianleixing);
        return R.ok().put("data",shijianleixing.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改事件类型")
    public R update(@RequestBody ShijianleixingEntity shijianleixing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(shijianleixing);
        //全部更新
        shijianleixingService.updateById(shijianleixing);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除事件类型")
    public R delete(@RequestBody Long[] ids){
        shijianleixingService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
