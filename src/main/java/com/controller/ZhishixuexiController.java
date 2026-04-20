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

import com.entity.ZhishixuexiEntity;
import com.entity.view.ZhishixuexiView;

import com.service.ZhishixuexiService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 知识学习
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-03 19:36:48
 */
@RestController
@RequestMapping("/zhishixuexi")
public class ZhishixuexiController {
    @Autowired
    private ZhishixuexiService zhishixuexiService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ZhishixuexiEntity zhishixuexi,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("xuesheng")) {
			zhishixuexi.setXueshengxuehao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<ZhishixuexiEntity> ew = new EntityWrapper<ZhishixuexiEntity>();


        //查询结果
		PageUtils page = zhishixuexiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zhishixuexi), params), params));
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
    public R list(@RequestParam Map<String, Object> params,ZhishixuexiEntity zhishixuexi,
                @RequestParam(required = false) Double jifenstart,
                @RequestParam(required = false) Double jifenend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date xuexishijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date xuexishijianend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<ZhishixuexiEntity> ew = new EntityWrapper<ZhishixuexiEntity>();
        if(jifenstart!=null) ew.ge("jifen", jifenstart);
        if(jifenend!=null) ew.le("jifen", jifenend);
        if(xuexishijianstart!=null) ew.ge("xuexishijian", xuexishijianstart);
        if(xuexishijianend!=null) ew.le("xuexishijian", xuexishijianend);

        //查询结果
		PageUtils page = zhishixuexiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zhishixuexi), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ZhishixuexiEntity zhishixuexi){
       	EntityWrapper<ZhishixuexiEntity> ew = new EntityWrapper<ZhishixuexiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( zhishixuexi, "zhishixuexi"));
        return R.ok().put("data", zhishixuexiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ZhishixuexiEntity zhishixuexi){
        EntityWrapper< ZhishixuexiEntity> ew = new EntityWrapper< ZhishixuexiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( zhishixuexi, "zhishixuexi"));
		ZhishixuexiView zhishixuexiView =  zhishixuexiService.selectView(ew);
		return R.ok("查询知识学习成功").put("data", zhishixuexiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ZhishixuexiEntity zhishixuexi = zhishixuexiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zhishixuexi,deSens);
        return R.ok().put("data", zhishixuexi);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ZhishixuexiEntity zhishixuexi = zhishixuexiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zhishixuexi,deSens);
        return R.ok().put("data", zhishixuexi);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增知识学习")
    public R save(@RequestBody ZhishixuexiEntity zhishixuexi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zhishixuexi);
        zhishixuexiService.insert(zhishixuexi);
        return R.ok().put("data",zhishixuexi.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增知识学习")
    @RequestMapping("/add")
    public R add(@RequestBody ZhishixuexiEntity zhishixuexi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zhishixuexi);
        zhishixuexiService.insert(zhishixuexi);
        return R.ok().put("data",zhishixuexi.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改知识学习")
    public R update(@RequestBody ZhishixuexiEntity zhishixuexi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zhishixuexi);
        //全部更新
        zhishixuexiService.updateById(zhishixuexi);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    @SysLog("审核知识学习")
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<ZhishixuexiEntity> list = new ArrayList<ZhishixuexiEntity>();
        for(Long id : ids) {
            ZhishixuexiEntity zhishixuexi = zhishixuexiService.selectById(id);
            zhishixuexi.setSfsh(sfsh);
            zhishixuexi.setShhf(shhf);
            list.add(zhishixuexi);
        }
        zhishixuexiService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除知识学习")
    public R delete(@RequestBody Long[] ids){
        zhishixuexiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
