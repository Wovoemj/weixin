package com.entity.model;

import com.entity.ShebeixunjianEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 设备巡检
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-03-03 19:36:49
 */
public class ShebeixunjianModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 设备名称
	 */
	
	private String shebeimingcheng;
		
	/**
	 * 设备类型
	 */
	
	private String shebeileixing;
		
	/**
	 * 安装位置
	 */
	
	private String anzhuangweizhi;
		
	/**
	 * 监控图片
	 */
	
	private String jiankongtupian;
		
	/**
	 * 巡检时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date xunjianshijian;
		
	/**
	 * 巡检设备状态
	 */
	
	private String xunjianshebeizhuangtai;
		
	/**
	 * 巡检内容
	 */
	
	private String xunjianneirong;
		
	/**
	 * 异常描述
	 */
	
	private String yichangmiaoshu;
		
	/**
	 * 安保账号
	 */
	
	private String anbaozhanghao;
		
	/**
	 * 安保姓名
	 */
	
	private String anbaoxingming;
				
	
	/**
	 * 设置：设备名称
	 */
	 
	public void setShebeimingcheng(String shebeimingcheng) {
		this.shebeimingcheng = shebeimingcheng;
	}
	
	/**
	 * 获取：设备名称
	 */
	public String getShebeimingcheng() {
		return shebeimingcheng;
	}
				
	
	/**
	 * 设置：设备类型
	 */
	 
	public void setShebeileixing(String shebeileixing) {
		this.shebeileixing = shebeileixing;
	}
	
	/**
	 * 获取：设备类型
	 */
	public String getShebeileixing() {
		return shebeileixing;
	}
				
	
	/**
	 * 设置：安装位置
	 */
	 
	public void setAnzhuangweizhi(String anzhuangweizhi) {
		this.anzhuangweizhi = anzhuangweizhi;
	}
	
	/**
	 * 获取：安装位置
	 */
	public String getAnzhuangweizhi() {
		return anzhuangweizhi;
	}
				
	
	/**
	 * 设置：监控图片
	 */
	 
	public void setJiankongtupian(String jiankongtupian) {
		this.jiankongtupian = jiankongtupian;
	}
	
	/**
	 * 获取：监控图片
	 */
	public String getJiankongtupian() {
		return jiankongtupian;
	}
				
	
	/**
	 * 设置：巡检时间
	 */
	 
	public void setXunjianshijian(Date xunjianshijian) {
		this.xunjianshijian = xunjianshijian;
	}
	
	/**
	 * 获取：巡检时间
	 */
	public Date getXunjianshijian() {
		return xunjianshijian;
	}
				
	
	/**
	 * 设置：巡检设备状态
	 */
	 
	public void setXunjianshebeizhuangtai(String xunjianshebeizhuangtai) {
		this.xunjianshebeizhuangtai = xunjianshebeizhuangtai;
	}
	
	/**
	 * 获取：巡检设备状态
	 */
	public String getXunjianshebeizhuangtai() {
		return xunjianshebeizhuangtai;
	}
				
	
	/**
	 * 设置：巡检内容
	 */
	 
	public void setXunjianneirong(String xunjianneirong) {
		this.xunjianneirong = xunjianneirong;
	}
	
	/**
	 * 获取：巡检内容
	 */
	public String getXunjianneirong() {
		return xunjianneirong;
	}
				
	
	/**
	 * 设置：异常描述
	 */
	 
	public void setYichangmiaoshu(String yichangmiaoshu) {
		this.yichangmiaoshu = yichangmiaoshu;
	}
	
	/**
	 * 获取：异常描述
	 */
	public String getYichangmiaoshu() {
		return yichangmiaoshu;
	}
				
	
	/**
	 * 设置：安保账号
	 */
	 
	public void setAnbaozhanghao(String anbaozhanghao) {
		this.anbaozhanghao = anbaozhanghao;
	}
	
	/**
	 * 获取：安保账号
	 */
	public String getAnbaozhanghao() {
		return anbaozhanghao;
	}
				
	
	/**
	 * 设置：安保姓名
	 */
	 
	public void setAnbaoxingming(String anbaoxingming) {
		this.anbaoxingming = anbaoxingming;
	}
	
	/**
	 * 获取：安保姓名
	 */
	public String getAnbaoxingming() {
		return anbaoxingming;
	}
			
}
