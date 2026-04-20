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

import com.entity.UrgenthelpEntity;
import com.entity.view.UrgenthelpView;

import com.service.UrgenthelpService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 紧急救助
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-03 19:36:48
 */
@RestController
@RequestMapping("/urgenthelp")
public class UrgenthelpController {
    @Autowired
    private UrgenthelpService urgenthelpService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,UrgenthelpEntity urgenthelp,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date helptimestart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date helptimeend,
		HttpServletRequest request){
        if(!request.getSession().getAttribute("role").toString().equals("管理员")) {
            urgenthelp.setUserid((Long)request.getSession().getAttribute("userId"));
        }
        //设置查询条件
        EntityWrapper<UrgenthelpEntity> ew = new EntityWrapper<UrgenthelpEntity>();
        if(helptimestart!=null) ew.ge("helptime", helptimestart);
        if(helptimeend!=null) ew.le("helptime", helptimeend);


        //查询结果
		PageUtils page = urgenthelpService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, urgenthelp), params), params));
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
    public R list(@RequestParam Map<String, Object> params,UrgenthelpEntity urgenthelp,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date helptimestart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date helptimeend,
                @RequestParam(required = false) Double longitudestart,
                @RequestParam(required = false) Double longitudeend,
                @RequestParam(required = false) Double latitudestart,
                @RequestParam(required = false) Double latitudeend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<UrgenthelpEntity> ew = new EntityWrapper<UrgenthelpEntity>();
        if(helptimestart!=null) ew.ge("helptime", helptimestart);
        if(helptimeend!=null) ew.le("helptime", helptimeend);
        if(longitudestart!=null) ew.ge("longitude", longitudestart);
        if(longitudeend!=null) ew.le("longitude", longitudeend);
        if(latitudestart!=null) ew.ge("latitude", latitudestart);
        if(latitudeend!=null) ew.le("latitude", latitudeend);

        //查询结果
		PageUtils page = urgenthelpService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, urgenthelp), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( UrgenthelpEntity urgenthelp){
       	EntityWrapper<UrgenthelpEntity> ew = new EntityWrapper<UrgenthelpEntity>();
      	ew.allEq(MPUtil.allEQMapPre( urgenthelp, "urgenthelp"));
        return R.ok().put("data", urgenthelpService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(UrgenthelpEntity urgenthelp){
        EntityWrapper< UrgenthelpEntity> ew = new EntityWrapper< UrgenthelpEntity>();
 		ew.allEq(MPUtil.allEQMapPre( urgenthelp, "urgenthelp"));
		UrgenthelpView urgenthelpView =  urgenthelpService.selectView(ew);
		return R.ok("查询紧急救助成功").put("data", urgenthelpView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        UrgenthelpEntity urgenthelp = urgenthelpService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(urgenthelp,deSens);
        return R.ok().put("data", urgenthelp);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        UrgenthelpEntity urgenthelp = urgenthelpService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(urgenthelp,deSens);
        return R.ok().put("data", urgenthelp);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增紧急救助")
    public R save(@RequestBody UrgenthelpEntity urgenthelp, HttpServletRequest request){
        //ValidatorUtils.validateEntity(urgenthelp);
        if(urgenthelp.getUserid()==null){
            urgenthelp.setUserid((Long) request.getSession().getAttribute("userId"));
        }
        urgenthelpService.insert(urgenthelp);
        return R.ok().put("data",urgenthelp.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增紧急救助")
    @RequestMapping("/add")
    public R add(@RequestBody UrgenthelpEntity urgenthelp, HttpServletRequest request){
        //ValidatorUtils.validateEntity(urgenthelp);
        urgenthelpService.insert(urgenthelp);
        return R.ok().put("data",urgenthelp.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改紧急救助")
    public R update(@RequestBody UrgenthelpEntity urgenthelp, HttpServletRequest request){
        //ValidatorUtils.validateEntity(urgenthelp);
        //全部更新
        urgenthelpService.updateById(urgenthelp);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除紧急救助")
    public R delete(@RequestBody Long[] ids){
        urgenthelpService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
