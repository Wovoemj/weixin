package com.entity.model;

import com.entity.RenwuwanchengEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 任务完成
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-03-03 19:36:48
 */
public class RenwuwanchengModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 巡逻路线
	 */
	
	private String xunluoluxian;
		
	/**
	 * 任务封面
	 */
	
	private String renwufengmian;
		
	/**
	 * 任务时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date renwushijian;
		
	/**
	 * 完成时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date wanchengshijian;
		
	/**
	 * 任务结果
	 */
	
	private String renwujieguo;
		
	/**
	 * 备注
	 */
	
	private String beizhu;
		
	/**
	 * 安保账号
	 */
	
	private String anbaozhanghao;
		
	/**
	 * 安保姓名
	 */
	
	private String anbaoxingming;
		
	/**
	 * 是否审核
	 */
	
	private String sfsh;
		
	/**
	 * 审核回复
	 */
	
	private String shhf;
				
	
	/**
	 * 设置：巡逻路线
	 */
	 
	public void setXunluoluxian(String xunluoluxian) {
		this.xunluoluxian = xunluoluxian;
	}
	
	/**
	 * 获取：巡逻路线
	 */
	public String getXunluoluxian() {
		return xunluoluxian;
	}
				
	
	/**
	 * 设置：任务封面
	 */
	 
	public void setRenwufengmian(String renwufengmian) {
		this.renwufengmian = renwufengmian;
	}
	
	/**
	 * 获取：任务封面
	 */
	public String getRenwufengmian() {
		return renwufengmian;
	}
				
	
	/**
	 * 设置：任务时间
	 */
	 
	public void setRenwushijian(Date renwushijian) {
		this.renwushijian = renwushijian;
	}
	
	/**
	 * 获取：任务时间
	 */
	public Date getRenwushijian() {
		return renwushijian;
	}
				
	
	/**
	 * 设置：完成时间
	 */
	 
	public void setWanchengshijian(Date wanchengshijian) {
		this.wanchengshijian = wanchengshijian;
	}
	
	/**
	 * 获取：完成时间
	 */
	public Date getWanchengshijian() {
		return wanchengshijian;
	}
				
	
	/**
	 * 设置：任务结果
	 */
	 
	public void setRenwujieguo(String renwujieguo) {
		this.renwujieguo = renwujieguo;
	}
	
	/**
	 * 获取：任务结果
	 */
	public String getRenwujieguo() {
		return renwujieguo;
	}
				
	
	/**
	 * 设置：备注
	 */
	 
	public void setBeizhu(String beizhu) {
		this.beizhu = beizhu;
	}
	
	/**
	 * 获取：备注
	 */
	public String getBeizhu() {
		return beizhu;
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
				
	
	/**
	 * 设置：是否审核
	 */
	 
	public void setSfsh(String sfsh) {
		this.sfsh = sfsh;
	}
	
	/**
	 * 获取：是否审核
	 */
	public String getSfsh() {
		return sfsh;
	}
				
	
	/**
	 * 设置：审核回复
	 */
	 
	public void setShhf(String shhf) {
		this.shhf = shhf;
	}
	
	/**
	 * 获取：审核回复
	 */
	public String getShhf() {
		return shhf;
	}
			
}
