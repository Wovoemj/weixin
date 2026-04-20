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

import com.entity.XunluorenwuEntity;
import com.entity.view.XunluorenwuView;

import com.service.XunluorenwuService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 巡逻任务
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-03 19:36:48
 */
@RestController
@RequestMapping("/xunluorenwu")
public class XunluorenwuController {
    @Autowired
    private XunluorenwuService xunluorenwuService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,XunluorenwuEntity xunluorenwu,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("anbaorenyuan")) {
			xunluorenwu.setAnbaozhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<XunluorenwuEntity> ew = new EntityWrapper<XunluorenwuEntity>();


        //查询结果
		PageUtils page = xunluorenwuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xunluorenwu), params), params));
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
    public R list(@RequestParam Map<String, Object> params,XunluorenwuEntity xunluorenwu,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date renwushijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date renwushijianend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<XunluorenwuEntity> ew = new EntityWrapper<XunluorenwuEntity>();
        if(renwushijianstart!=null) ew.ge("renwushijian", renwushijianstart);
        if(renwushijianend!=null) ew.le("renwushijian", renwushijianend);

        //查询结果
		PageUtils page = xunluorenwuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xunluorenwu), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( XunluorenwuEntity xunluorenwu){
       	EntityWrapper<XunluorenwuEntity> ew = new EntityWrapper<XunluorenwuEntity>();
      	ew.allEq(MPUtil.allEQMapPre( xunluorenwu, "xunluorenwu"));
        return R.ok().put("data", xunluorenwuService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(XunluorenwuEntity xunluorenwu){
        EntityWrapper< XunluorenwuEntity> ew = new EntityWrapper< XunluorenwuEntity>();
 		ew.allEq(MPUtil.allEQMapPre( xunluorenwu, "xunluorenwu"));
		XunluorenwuView xunluorenwuView =  xunluorenwuService.selectView(ew);
		return R.ok("查询巡逻任务成功").put("data", xunluorenwuView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        XunluorenwuEntity xunluorenwu = xunluorenwuService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(xunluorenwu,deSens);
        return R.ok().put("data", xunluorenwu);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        XunluorenwuEntity xunluorenwu = xunluorenwuService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(xunluorenwu,deSens);
        return R.ok().put("data", xunluorenwu);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增巡逻任务")
    public R save(@RequestBody XunluorenwuEntity xunluorenwu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(xunluorenwu);
        xunluorenwuService.insert(xunluorenwu);
        return R.ok().put("data",xunluorenwu.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增巡逻任务")
    @RequestMapping("/add")
    public R add(@RequestBody XunluorenwuEntity xunluorenwu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(xunluorenwu);
        xunluorenwuService.insert(xunluorenwu);
        return R.ok().put("data",xunluorenwu.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改巡逻任务")
    public R update(@RequestBody XunluorenwuEntity xunluorenwu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(xunluorenwu);
        //全部更新
        xunluorenwuService.updateById(xunluorenwu);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除巡逻任务")
    public R delete(@RequestBody Long[] ids){
        xunluorenwuService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
