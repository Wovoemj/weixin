package com.entity.model;

import com.entity.ShijianjiluEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 事件记录
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-03-03 19:36:48
 */
public class ShijianjiluModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 事件类型
	 */
	
	private String shijianleixing;
		
	/**
	 * 现场图片
	 */
	
	private String xianchangtupian;
		
	/**
	 * 事件描述
	 */
	
	private String shijianmiaoshu;
		
	/**
	 * 上报时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date shangbaoshijian;
		
	/**
	 * 处理时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date chulishijian;
		
	/**
	 * 处理结果
	 */
	
	private String chulijieguo;
		
	/**
	 * 处理内容
	 */
	
	private String chulineirong;
		
	/**
	 * 学生学号
	 */
	
	private String xueshengxuehao;
		
	/**
	 * 学生姓名
	 */
	
	private String xueshengxingming;
		
	/**
	 * 安保账号
	 */
	
	private String anbaozhanghao;
		
	/**
	 * 安保姓名
	 */
	
	private String anbaoxingming;
				
	
	/**
	 * 设置：事件类型
	 */
	 
	public void setShijianleixing(String shijianleixing) {
		this.shijianleixing = shijianleixing;
	}
	
	/**
	 * 获取：事件类型
	 */
	public String getShijianleixing() {
		return shijianleixing;
	}
				
	
	/**
	 * 设置：现场图片
	 */
	 
	public void setXianchangtupian(String xianchangtupian) {
		this.xianchangtupian = xianchangtupian;
	}
	
	/**
	 * 获取：现场图片
	 */
	public String getXianchangtupian() {
		return xianchangtupian;
	}
				
	
	/**
	 * 设置：事件描述
	 */
	 
	public void setShijianmiaoshu(String shijianmiaoshu) {
		this.shijianmiaoshu = shijianmiaoshu;
	}
	
	/**
	 * 获取：事件描述
	 */
	public String getShijianmiaoshu() {
		return shijianmiaoshu;
	}
				
	
	/**
	 * 设置：上报时间
	 */
	 
	public void setShangbaoshijian(Date shangbaoshijian) {
		this.shangbaoshijian = shangbaoshijian;
	}
	
	/**
	 * 获取：上报时间
	 */
	public Date getShangbaoshijian() {
		return shangbaoshijian;
	}
				
	
	/**
	 * 设置：处理时间
	 */
	 
	public void setChulishijian(Date chulishijian) {
		this.chulishijian = chulishijian;
	}
	
	/**
	 * 获取：处理时间
	 */
	public Date getChulishijian() {
		return chulishijian;
	}
				
	
	/**
	 * 设置：处理结果
	 */
	 
	public void setChulijieguo(String chulijieguo) {
		this.chulijieguo = chulijieguo;
	}
	
	/**
	 * 获取：处理结果
	 */
	public String getChulijieguo() {
		return chulijieguo;
	}
				
	
	/**
	 * 设置：处理内容
	 */
	 
	public void setChulineirong(String chulineirong) {
		this.chulineirong = chulineirong;
	}
	
	/**
	 * 获取：处理内容
	 */
	public String getChulineirong() {
		return chulineirong;
	}
				
	
	/**
	 * 设置：学生学号
	 */
	 
	public void setXueshengxuehao(String xueshengxuehao) {
		this.xueshengxuehao = xueshengxuehao;
	}
	
	/**
	 * 获取：学生学号
	 */
	public String getXueshengxuehao() {
		return xueshengxuehao;
	}
				
	
	/**
	 * 设置：学生姓名
	 */
	 
	public void setXueshengxingming(String xueshengxingming) {
		this.xueshengxingming = xueshengxingming;
	}
	
	/**
	 * 获取：学生姓名
	 */
	public String getXueshengxingming() {
		return xueshengxingming;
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
