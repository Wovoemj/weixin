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

import com.entity.ShijianfenpeiEntity;
import com.entity.view.ShijianfenpeiView;

import com.service.ShijianfenpeiService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 事件分配
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-03 19:36:48
 */
@RestController
@RequestMapping("/shijianfenpei")
public class ShijianfenpeiController {
    @Autowired
    private ShijianfenpeiService shijianfenpeiService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ShijianfenpeiEntity shijianfenpei,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("xuesheng")) {
			shijianfenpei.setXueshengxuehao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("anbaorenyuan")) {
			shijianfenpei.setAnbaozhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<ShijianfenpeiEntity> ew = new EntityWrapper<ShijianfenpeiEntity>();


        //查询结果
		PageUtils page = shijianfenpeiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shijianfenpei), params), params));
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
    public R list(@RequestParam Map<String, Object> params,ShijianfenpeiEntity shijianfenpei,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date shangbaoshijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date shangbaoshijianend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date fenpeishijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date fenpeishijianend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<ShijianfenpeiEntity> ew = new EntityWrapper<ShijianfenpeiEntity>();
        if(shangbaoshijianstart!=null) ew.ge("shangbaoshijian", shangbaoshijianstart);
        if(shangbaoshijianend!=null) ew.le("shangbaoshijian", shangbaoshijianend);
        if(fenpeishijianstart!=null) ew.ge("fenpeishijian", fenpeishijianstart);
        if(fenpeishijianend!=null) ew.le("fenpeishijian", fenpeishijianend);

        //查询结果
		PageUtils page = shijianfenpeiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shijianfenpei), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ShijianfenpeiEntity shijianfenpei){
       	EntityWrapper<ShijianfenpeiEntity> ew = new EntityWrapper<ShijianfenpeiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( shijianfenpei, "shijianfenpei"));
        return R.ok().put("data", shijianfenpeiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ShijianfenpeiEntity shijianfenpei){
        EntityWrapper< ShijianfenpeiEntity> ew = new EntityWrapper< ShijianfenpeiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( shijianfenpei, "shijianfenpei"));
		ShijianfenpeiView shijianfenpeiView =  shijianfenpeiService.selectView(ew);
		return R.ok("查询事件分配成功").put("data", shijianfenpeiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ShijianfenpeiEntity shijianfenpei = shijianfenpeiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(shijianfenpei,deSens);
        return R.ok().put("data", shijianfenpei);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ShijianfenpeiEntity shijianfenpei = shijianfenpeiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(shijianfenpei,deSens);
        return R.ok().put("data", shijianfenpei);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增事件分配")
    public R save(@RequestBody ShijianfenpeiEntity shijianfenpei, HttpServletRequest request){
        //ValidatorUtils.validateEntity(shijianfenpei);
        shijianfenpeiService.insert(shijianfenpei);
        return R.ok().put("data",shijianfenpei.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增事件分配")
    @RequestMapping("/add")
    public R add(@RequestBody ShijianfenpeiEntity shijianfenpei, HttpServletRequest request){
        //ValidatorUtils.validateEntity(shijianfenpei);
        shijianfenpeiService.insert(shijianfenpei);
        return R.ok().put("data",shijianfenpei.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改事件分配")
    public R update(@RequestBody ShijianfenpeiEntity shijianfenpei, HttpServletRequest request){
        //ValidatorUtils.validateEntity(shijianfenpei);
        //全部更新
        shijianfenpeiService.updateById(shijianfenpei);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除事件分配")
    public R delete(@RequestBody Long[] ids){
        shijianfenpeiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
