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

import com.entity.TousuyujianyiEntity;
import com.entity.view.TousuyujianyiView;

import com.service.TousuyujianyiService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 投诉与建议
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-03 19:36:49
 */
@RestController
@RequestMapping("/tousuyujianyi")
public class TousuyujianyiController {
    @Autowired
    private TousuyujianyiService tousuyujianyiService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,TousuyujianyiEntity tousuyujianyi,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("xuesheng")) {
			tousuyujianyi.setXueshengxuehao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<TousuyujianyiEntity> ew = new EntityWrapper<TousuyujianyiEntity>();


        //查询结果
		PageUtils page = tousuyujianyiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, tousuyujianyi), params), params));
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
    public R list(@RequestParam Map<String, Object> params,TousuyujianyiEntity tousuyujianyi,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date fabushijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date fabushijianend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<TousuyujianyiEntity> ew = new EntityWrapper<TousuyujianyiEntity>();
        if(fabushijianstart!=null) ew.ge("fabushijian", fabushijianstart);
        if(fabushijianend!=null) ew.le("fabushijian", fabushijianend);

        //查询结果
		PageUtils page = tousuyujianyiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, tousuyujianyi), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( TousuyujianyiEntity tousuyujianyi){
       	EntityWrapper<TousuyujianyiEntity> ew = new EntityWrapper<TousuyujianyiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( tousuyujianyi, "tousuyujianyi"));
        return R.ok().put("data", tousuyujianyiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(TousuyujianyiEntity tousuyujianyi){
        EntityWrapper< TousuyujianyiEntity> ew = new EntityWrapper< TousuyujianyiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( tousuyujianyi, "tousuyujianyi"));
		TousuyujianyiView tousuyujianyiView =  tousuyujianyiService.selectView(ew);
		return R.ok("查询投诉与建议成功").put("data", tousuyujianyiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        TousuyujianyiEntity tousuyujianyi = tousuyujianyiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(tousuyujianyi,deSens);
        return R.ok().put("data", tousuyujianyi);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        TousuyujianyiEntity tousuyujianyi = tousuyujianyiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(tousuyujianyi,deSens);
        return R.ok().put("data", tousuyujianyi);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增投诉与建议")
    public R save(@RequestBody TousuyujianyiEntity tousuyujianyi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(tousuyujianyi);
        tousuyujianyiService.insert(tousuyujianyi);
        return R.ok().put("data",tousuyujianyi.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增投诉与建议")
    @RequestMapping("/add")
    public R add(@RequestBody TousuyujianyiEntity tousuyujianyi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(tousuyujianyi);
        tousuyujianyiService.insert(tousuyujianyi);
        return R.ok().put("data",tousuyujianyi.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改投诉与建议")
    public R update(@RequestBody TousuyujianyiEntity tousuyujianyi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(tousuyujianyi);
        //全部更新
        tousuyujianyiService.updateById(tousuyujianyi);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    @SysLog("审核投诉与建议")
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<TousuyujianyiEntity> list = new ArrayList<TousuyujianyiEntity>();
        for(Long id : ids) {
            TousuyujianyiEntity tousuyujianyi = tousuyujianyiService.selectById(id);
            tousuyujianyi.setSfsh(sfsh);
            tousuyujianyi.setShhf(shhf);
            list.add(tousuyujianyi);
        }
        tousuyujianyiService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除投诉与建议")
    public R delete(@RequestBody Long[] ids){
        tousuyujianyiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
