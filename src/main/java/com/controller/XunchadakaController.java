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

import com.entity.XunchadakaEntity;
import com.entity.view.XunchadakaView;

import com.service.XunchadakaService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 巡查打卡
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-03 19:36:49
 */
@RestController
@RequestMapping("/xunchadaka")
public class XunchadakaController {
    @Autowired
    private XunchadakaService xunchadakaService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,XunchadakaEntity xunchadaka,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("xuesheng")) {
			xunchadaka.setXueshengxuehao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<XunchadakaEntity> ew = new EntityWrapper<XunchadakaEntity>();


        //查询结果
		PageUtils page = xunchadakaService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xunchadaka), params), params));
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
    public R list(@RequestParam Map<String, Object> params,XunchadakaEntity xunchadaka,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date xunchashijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date xunchashijianend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date dakashijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date dakashijianend,
                @RequestParam(required = false) Double jifenstart,
                @RequestParam(required = false) Double jifenend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<XunchadakaEntity> ew = new EntityWrapper<XunchadakaEntity>();
        if(xunchashijianstart!=null) ew.ge("xunchashijian", xunchashijianstart);
        if(xunchashijianend!=null) ew.le("xunchashijian", xunchashijianend);
        if(dakashijianstart!=null) ew.ge("dakashijian", dakashijianstart);
        if(dakashijianend!=null) ew.le("dakashijian", dakashijianend);
        if(jifenstart!=null) ew.ge("jifen", jifenstart);
        if(jifenend!=null) ew.le("jifen", jifenend);

        //查询结果
		PageUtils page = xunchadakaService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xunchadaka), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( XunchadakaEntity xunchadaka){
       	EntityWrapper<XunchadakaEntity> ew = new EntityWrapper<XunchadakaEntity>();
      	ew.allEq(MPUtil.allEQMapPre( xunchadaka, "xunchadaka"));
        return R.ok().put("data", xunchadakaService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(XunchadakaEntity xunchadaka){
        EntityWrapper< XunchadakaEntity> ew = new EntityWrapper< XunchadakaEntity>();
 		ew.allEq(MPUtil.allEQMapPre( xunchadaka, "xunchadaka"));
		XunchadakaView xunchadakaView =  xunchadakaService.selectView(ew);
		return R.ok("查询巡查打卡成功").put("data", xunchadakaView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        XunchadakaEntity xunchadaka = xunchadakaService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(xunchadaka,deSens);
        return R.ok().put("data", xunchadaka);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        XunchadakaEntity xunchadaka = xunchadakaService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(xunchadaka,deSens);
        return R.ok().put("data", xunchadaka);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增巡查打卡")
    public R save(@RequestBody XunchadakaEntity xunchadaka, HttpServletRequest request){
        //ValidatorUtils.validateEntity(xunchadaka);
        xunchadakaService.insert(xunchadaka);
        return R.ok().put("data",xunchadaka.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增巡查打卡")
    @RequestMapping("/add")
    public R add(@RequestBody XunchadakaEntity xunchadaka, HttpServletRequest request){
        //ValidatorUtils.validateEntity(xunchadaka);
        xunchadakaService.insert(xunchadaka);
        return R.ok().put("data",xunchadaka.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改巡查打卡")
    public R update(@RequestBody XunchadakaEntity xunchadaka, HttpServletRequest request){
        //ValidatorUtils.validateEntity(xunchadaka);
        //全部更新
        xunchadakaService.updateById(xunchadaka);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    @SysLog("审核巡查打卡")
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<XunchadakaEntity> list = new ArrayList<XunchadakaEntity>();
        for(Long id : ids) {
            XunchadakaEntity xunchadaka = xunchadakaService.selectById(id);
            xunchadaka.setSfsh(sfsh);
            xunchadaka.setShhf(shhf);
            list.add(xunchadaka);
        }
        xunchadakaService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除巡查打卡")
    public R delete(@RequestBody Long[] ids){
        xunchadakaService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
