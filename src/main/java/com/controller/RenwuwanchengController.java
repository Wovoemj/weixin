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

import com.entity.RenwuwanchengEntity;
import com.entity.view.RenwuwanchengView;

import com.service.RenwuwanchengService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 任务完成
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-03 19:36:48
 */
@RestController
@RequestMapping("/renwuwancheng")
public class RenwuwanchengController {
    @Autowired
    private RenwuwanchengService renwuwanchengService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,RenwuwanchengEntity renwuwancheng,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("anbaorenyuan")) {
			renwuwancheng.setAnbaozhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<RenwuwanchengEntity> ew = new EntityWrapper<RenwuwanchengEntity>();


        //查询结果
		PageUtils page = renwuwanchengService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, renwuwancheng), params), params));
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
    public R list(@RequestParam Map<String, Object> params,RenwuwanchengEntity renwuwancheng,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date renwushijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date renwushijianend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date wanchengshijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date wanchengshijianend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<RenwuwanchengEntity> ew = new EntityWrapper<RenwuwanchengEntity>();
        if(renwushijianstart!=null) ew.ge("renwushijian", renwushijianstart);
        if(renwushijianend!=null) ew.le("renwushijian", renwushijianend);
        if(wanchengshijianstart!=null) ew.ge("wanchengshijian", wanchengshijianstart);
        if(wanchengshijianend!=null) ew.le("wanchengshijian", wanchengshijianend);

        //查询结果
		PageUtils page = renwuwanchengService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, renwuwancheng), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( RenwuwanchengEntity renwuwancheng){
       	EntityWrapper<RenwuwanchengEntity> ew = new EntityWrapper<RenwuwanchengEntity>();
      	ew.allEq(MPUtil.allEQMapPre( renwuwancheng, "renwuwancheng"));
        return R.ok().put("data", renwuwanchengService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(RenwuwanchengEntity renwuwancheng){
        EntityWrapper< RenwuwanchengEntity> ew = new EntityWrapper< RenwuwanchengEntity>();
 		ew.allEq(MPUtil.allEQMapPre( renwuwancheng, "renwuwancheng"));
		RenwuwanchengView renwuwanchengView =  renwuwanchengService.selectView(ew);
		return R.ok("查询任务完成成功").put("data", renwuwanchengView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        RenwuwanchengEntity renwuwancheng = renwuwanchengService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(renwuwancheng,deSens);
        return R.ok().put("data", renwuwancheng);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        RenwuwanchengEntity renwuwancheng = renwuwanchengService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(renwuwancheng,deSens);
        return R.ok().put("data", renwuwancheng);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增任务完成")
    public R save(@RequestBody RenwuwanchengEntity renwuwancheng, HttpServletRequest request){
        //ValidatorUtils.validateEntity(renwuwancheng);
        renwuwanchengService.insert(renwuwancheng);
        return R.ok().put("data",renwuwancheng.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增任务完成")
    @RequestMapping("/add")
    public R add(@RequestBody RenwuwanchengEntity renwuwancheng, HttpServletRequest request){
        //ValidatorUtils.validateEntity(renwuwancheng);
        renwuwanchengService.insert(renwuwancheng);
        return R.ok().put("data",renwuwancheng.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改任务完成")
    public R update(@RequestBody RenwuwanchengEntity renwuwancheng, HttpServletRequest request){
        //ValidatorUtils.validateEntity(renwuwancheng);
        //全部更新
        renwuwanchengService.updateById(renwuwancheng);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    @SysLog("审核任务完成")
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<RenwuwanchengEntity> list = new ArrayList<RenwuwanchengEntity>();
        for(Long id : ids) {
            RenwuwanchengEntity renwuwancheng = renwuwanchengService.selectById(id);
            renwuwancheng.setSfsh(sfsh);
            renwuwancheng.setShhf(shhf);
            list.add(renwuwancheng);
        }
        renwuwanchengService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除任务完成")
    public R delete(@RequestBody Long[] ids){
        renwuwanchengService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
