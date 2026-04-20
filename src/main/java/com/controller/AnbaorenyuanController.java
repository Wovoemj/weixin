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
import com.service.TokenService;
import com.entity.TokenEntity;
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

import com.entity.AnbaorenyuanEntity;
import com.entity.view.AnbaorenyuanView;

import com.service.AnbaorenyuanService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;
import com.entity.WxLoginParam;
import com.utils.WechatUtil;
import org.apache.commons.codec.digest.DigestUtils;

/**
 * 安保人员
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-03 19:36:47
 */
@RestController
@RequestMapping("/anbaorenyuan")
public class AnbaorenyuanController {
    @Autowired
    private AnbaorenyuanService anbaorenyuanService;







	@Autowired
	private TokenService tokenService;

	/**
	 * 登录
	 */
	@IgnoreAuth
	@RequestMapping(value = "/login")
	public R login(String username, String password, String captcha, HttpServletRequest request) {
		// 根据登录查询用户信息
        AnbaorenyuanEntity u = anbaorenyuanService.selectOne(new EntityWrapper<AnbaorenyuanEntity>().eq("anbaozhanghao", username));
        // 判断用户锁定状态
        if(u!=null && u.getStatus().intValue()==1) {
            //返回已锁定提示
            return R.error("账号已锁定，请联系管理员。");
        }
        if(u==null || !u.getMima().equals(password)) {
            //账号或密码不正确提示
			return R.error("账号或密码不正确");
		}
        // 如果用户是待审核状态，返回请联系管理员审核提示
        if(!"是".equals(u.getSfsh())) return R.error("账号已锁定，请联系管理员审核。");
        // 获取登录token
        String token = tokenService.generateToken(u.getId(), username,"anbaorenyuan",  "管理员" );
        //返回token
		return R.ok().put("token", token);
	}



	/**
     * 注册
     */
	@IgnoreAuth
    @RequestMapping("/register")
    public R register(@RequestBody AnbaorenyuanEntity anbaorenyuan){
    	//ValidatorUtils.validateEntity(anbaorenyuan);
        //根据登录账号获取用户信息判断是否存在该用户，否则返回错误信息
    	AnbaorenyuanEntity u = anbaorenyuanService.selectOne(new EntityWrapper<AnbaorenyuanEntity>().eq("anbaozhanghao", anbaorenyuan.getAnbaozhanghao()));
		if(u!=null) {
			return R.error("注册用户已存在");
		}
        //判断是否存在相同安保账号，否则返回错误信息
        if(anbaorenyuanService.selectCount(new EntityWrapper<AnbaorenyuanEntity>().eq("anbaozhanghao", anbaorenyuan.getAnbaozhanghao()))>0) {
            return R.error("安保账号已存在");
        }
		Long uId = new Date().getTime();
		anbaorenyuan.setId(uId);
        //保存用户
        anbaorenyuanService.insert(anbaorenyuan);
        return R.ok();
    }



	/**
	 * 退出
	 */
	@RequestMapping("/logout")
	public R logout(HttpServletRequest request) {
		request.getSession().invalidate();
		return R.ok("退出成功");
	}

	/**
     * 获取用户的session用户信息
     */
    @RequestMapping("/session")
    public R getCurrUser(HttpServletRequest request){
    	Long id = (Long)request.getSession().getAttribute("userId");
        AnbaorenyuanEntity u = anbaorenyuanService.selectById(id);
        return R.ok().put("data", u);
    }

    /**
     * 密码重置
     */
    @IgnoreAuth
	@RequestMapping(value = "/resetPass")
    public R resetPass(String username, HttpServletRequest request){
    	//根据登录账号判断是否存在用户信息，否则返回错误信息
        AnbaorenyuanEntity u = anbaorenyuanService.selectOne(new EntityWrapper<AnbaorenyuanEntity>().eq("anbaozhanghao", username));
    	if(u==null) {
    		return R.error("账号不存在");
    	}
        //重置密码为123456
        u.setMima("123456");
        anbaorenyuanService.updateById(u);
        return R.ok("密码已重置为：123456");
    }

    /**
     * 获取账号列表
     */
    @RequestMapping("/accountList")
    public R getAccountList(@RequestParam Map<String, Object> params,AnbaorenyuanEntity anbaorenyuan){
        EntityWrapper<AnbaorenyuanEntity> ew = new EntityWrapper<AnbaorenyuanEntity>();
        Wrapper<AnbaorenyuanEntity> wrapper =MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, anbaorenyuan), params), params);
        List<Map> list = anbaorenyuanService.selectList(wrapper).stream().map(v -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", v.getId());
            map.put("account", v.getAnbaozhanghao());
            return map;
        }).collect(Collectors.toList());
        return R.ok().put("data", list);
    }






    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,AnbaorenyuanEntity anbaorenyuan,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<AnbaorenyuanEntity> ew = new EntityWrapper<AnbaorenyuanEntity>();


        //查询结果
		PageUtils page = anbaorenyuanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, anbaorenyuan), params), params));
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
    public R list(@RequestParam Map<String, Object> params,AnbaorenyuanEntity anbaorenyuan,
                @RequestParam(required = false) Double statusstart,
                @RequestParam(required = false) Double statusend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<AnbaorenyuanEntity> ew = new EntityWrapper<AnbaorenyuanEntity>();
        if(statusstart!=null) ew.ge("status", statusstart);
        if(statusend!=null) ew.le("status", statusend);

        //查询结果
		PageUtils page = anbaorenyuanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, anbaorenyuan), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( AnbaorenyuanEntity anbaorenyuan){
       	EntityWrapper<AnbaorenyuanEntity> ew = new EntityWrapper<AnbaorenyuanEntity>();
      	ew.allEq(MPUtil.allEQMapPre( anbaorenyuan, "anbaorenyuan"));
        return R.ok().put("data", anbaorenyuanService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(AnbaorenyuanEntity anbaorenyuan){
        EntityWrapper< AnbaorenyuanEntity> ew = new EntityWrapper< AnbaorenyuanEntity>();
 		ew.allEq(MPUtil.allEQMapPre( anbaorenyuan, "anbaorenyuan"));
		AnbaorenyuanView anbaorenyuanView =  anbaorenyuanService.selectView(ew);
		return R.ok("查询安保人员成功").put("data", anbaorenyuanView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        AnbaorenyuanEntity anbaorenyuan = anbaorenyuanService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(anbaorenyuan,deSens);
        return R.ok().put("data", anbaorenyuan);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        AnbaorenyuanEntity anbaorenyuan = anbaorenyuanService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(anbaorenyuan,deSens);
        return R.ok().put("data", anbaorenyuan);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增安保人员")
    public R save(@RequestBody AnbaorenyuanEntity anbaorenyuan, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(anbaorenyuanService.selectCount(new EntityWrapper<AnbaorenyuanEntity>().eq("anbaozhanghao", anbaorenyuan.getAnbaozhanghao()))>0) {
            return R.error("安保账号已存在");
        }
        //ValidatorUtils.validateEntity(anbaorenyuan);
        //验证账号唯一性，否则返回错误信息
        AnbaorenyuanEntity u = anbaorenyuanService.selectOne(new EntityWrapper<AnbaorenyuanEntity>().eq("anbaozhanghao", anbaorenyuan.getAnbaozhanghao()));
        if(u!=null) {
            return R.error("用户已存在");
        }
    	anbaorenyuan.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
		anbaorenyuan.setId(new Date().getTime());
        anbaorenyuanService.insert(anbaorenyuan);
        return R.ok().put("data",anbaorenyuan.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增安保人员")
    @RequestMapping("/add")
    public R add(@RequestBody AnbaorenyuanEntity anbaorenyuan, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(anbaorenyuanService.selectCount(new EntityWrapper<AnbaorenyuanEntity>().eq("anbaozhanghao", anbaorenyuan.getAnbaozhanghao()))>0) {
            return R.error("安保账号已存在");
        }
        //ValidatorUtils.validateEntity(anbaorenyuan);
        //验证账号唯一性，否则返回错误信息
        AnbaorenyuanEntity u = anbaorenyuanService.selectOne(new EntityWrapper<AnbaorenyuanEntity>().eq("anbaozhanghao", anbaorenyuan.getAnbaozhanghao()));
        if(u!=null) {
            return R.error("用户已存在");
        }
    	anbaorenyuan.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
		anbaorenyuan.setId(new Date().getTime());
        anbaorenyuanService.insert(anbaorenyuan);
        return R.ok().put("data",anbaorenyuan.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改安保人员")
    public R update(@RequestBody AnbaorenyuanEntity anbaorenyuan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(anbaorenyuan);
        //验证字段唯一性，否则返回错误信息
        if(anbaorenyuanService.selectCount(new EntityWrapper<AnbaorenyuanEntity>().ne("id", anbaorenyuan.getId()).eq("anbaozhanghao", anbaorenyuan.getAnbaozhanghao()))>0) {
            return R.error("安保账号已存在");
        }
        //全部更新
        anbaorenyuanService.updateById(anbaorenyuan);
        if(null!=anbaorenyuan.getAnbaozhanghao())
        {
            // 修改token
            TokenEntity tokenEntity = new TokenEntity();
            tokenEntity.setUsername(anbaorenyuan.getAnbaozhanghao());
            tokenService.update(tokenEntity, new EntityWrapper<TokenEntity>().eq("userid", anbaorenyuan.getId()));
        }
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    @SysLog("审核安保人员")
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<AnbaorenyuanEntity> list = new ArrayList<AnbaorenyuanEntity>();
        for(Long id : ids) {
            AnbaorenyuanEntity anbaorenyuan = anbaorenyuanService.selectById(id);
            anbaorenyuan.setSfsh(sfsh);
            anbaorenyuan.setShhf(shhf);
            list.add(anbaorenyuan);
        }
        anbaorenyuanService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除安保人员")
    public R delete(@RequestBody Long[] ids){
        anbaorenyuanService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
