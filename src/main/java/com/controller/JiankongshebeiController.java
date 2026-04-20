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

import com.entity.JiankongshebeiEntity;
import com.entity.view.JiankongshebeiView;

import com.service.JiankongshebeiService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 监控设备
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-03 19:36:49
 */
@RestController
@RequestMapping("/jiankongshebei")
public class JiankongshebeiController {
    @Autowired
    private JiankongshebeiService jiankongshebeiService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,JiankongshebeiEntity jiankongshebei,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<JiankongshebeiEntity> ew = new EntityWrapper<JiankongshebeiEntity>();


        //查询结果
		PageUtils page = jiankongshebeiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jiankongshebei), params), params));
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
    public R list(@RequestParam Map<String, Object> params,JiankongshebeiEntity jiankongshebei,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date gengxinshijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date gengxinshijianend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<JiankongshebeiEntity> ew = new EntityWrapper<JiankongshebeiEntity>();
        if(gengxinshijianstart!=null) ew.ge("gengxinshijian", gengxinshijianstart);
        if(gengxinshijianend!=null) ew.le("gengxinshijian", gengxinshijianend);

        //查询结果
		PageUtils page = jiankongshebeiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jiankongshebei), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( JiankongshebeiEntity jiankongshebei){
       	EntityWrapper<JiankongshebeiEntity> ew = new EntityWrapper<JiankongshebeiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( jiankongshebei, "jiankongshebei"));
        return R.ok().put("data", jiankongshebeiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(JiankongshebeiEntity jiankongshebei){
        EntityWrapper< JiankongshebeiEntity> ew = new EntityWrapper< JiankongshebeiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( jiankongshebei, "jiankongshebei"));
		JiankongshebeiView jiankongshebeiView =  jiankongshebeiService.selectView(ew);
		return R.ok("查询监控设备成功").put("data", jiankongshebeiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        JiankongshebeiEntity jiankongshebei = jiankongshebeiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(jiankongshebei,deSens);
        return R.ok().put("data", jiankongshebei);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        JiankongshebeiEntity jiankongshebei = jiankongshebeiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(jiankongshebei,deSens);
        return R.ok().put("data", jiankongshebei);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增监控设备")
    public R save(@RequestBody JiankongshebeiEntity jiankongshebei, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jiankongshebei);
        jiankongshebeiService.insert(jiankongshebei);
        return R.ok().put("data",jiankongshebei.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增监控设备")
    @RequestMapping("/add")
    public R add(@RequestBody JiankongshebeiEntity jiankongshebei, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jiankongshebei);
        jiankongshebeiService.insert(jiankongshebei);
        return R.ok().put("data",jiankongshebei.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改监控设备")
    public R update(@RequestBody JiankongshebeiEntity jiankongshebei, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jiankongshebei);
        //全部更新
        jiankongshebeiService.updateById(jiankongshebei);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除监控设备")
    public R delete(@RequestBody Long[] ids){
        jiankongshebeiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
