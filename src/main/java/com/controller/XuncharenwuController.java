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

import com.entity.XuncharenwuEntity;
import com.entity.view.XuncharenwuView;

import com.service.XuncharenwuService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 巡查任务
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-03 19:36:49
 */
@RestController
@RequestMapping("/xuncharenwu")
public class XuncharenwuController {
    @Autowired
    private XuncharenwuService xuncharenwuService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,XuncharenwuEntity xuncharenwu,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<XuncharenwuEntity> ew = new EntityWrapper<XuncharenwuEntity>();


        //查询结果
		PageUtils page = xuncharenwuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xuncharenwu), params), params));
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
    public R list(@RequestParam Map<String, Object> params,XuncharenwuEntity xuncharenwu,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date xunchashijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date xunchashijianend,
                @RequestParam(required = false) Double jifenstart,
                @RequestParam(required = false) Double jifenend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<XuncharenwuEntity> ew = new EntityWrapper<XuncharenwuEntity>();
        if(xunchashijianstart!=null) ew.ge("xunchashijian", xunchashijianstart);
        if(xunchashijianend!=null) ew.le("xunchashijian", xunchashijianend);
        if(jifenstart!=null) ew.ge("jifen", jifenstart);
        if(jifenend!=null) ew.le("jifen", jifenend);

        //查询结果
		PageUtils page = xuncharenwuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xuncharenwu), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( XuncharenwuEntity xuncharenwu){
       	EntityWrapper<XuncharenwuEntity> ew = new EntityWrapper<XuncharenwuEntity>();
      	ew.allEq(MPUtil.allEQMapPre( xuncharenwu, "xuncharenwu"));
        return R.ok().put("data", xuncharenwuService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(XuncharenwuEntity xuncharenwu){
        EntityWrapper< XuncharenwuEntity> ew = new EntityWrapper< XuncharenwuEntity>();
 		ew.allEq(MPUtil.allEQMapPre( xuncharenwu, "xuncharenwu"));
		XuncharenwuView xuncharenwuView =  xuncharenwuService.selectView(ew);
		return R.ok("查询巡查任务成功").put("data", xuncharenwuView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        XuncharenwuEntity xuncharenwu = xuncharenwuService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(xuncharenwu,deSens);
        return R.ok().put("data", xuncharenwu);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        XuncharenwuEntity xuncharenwu = xuncharenwuService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(xuncharenwu,deSens);
        return R.ok().put("data", xuncharenwu);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增巡查任务")
    public R save(@RequestBody XuncharenwuEntity xuncharenwu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(xuncharenwu);
        xuncharenwuService.insert(xuncharenwu);
        return R.ok().put("data",xuncharenwu.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增巡查任务")
    @RequestMapping("/add")
    public R add(@RequestBody XuncharenwuEntity xuncharenwu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(xuncharenwu);
        xuncharenwuService.insert(xuncharenwu);
        return R.ok().put("data",xuncharenwu.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改巡查任务")
    public R update(@RequestBody XuncharenwuEntity xuncharenwu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(xuncharenwu);
        //全部更新
        xuncharenwuService.updateById(xuncharenwu);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除巡查任务")
    public R delete(@RequestBody Long[] ids){
        xuncharenwuService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
