package com.entity.model;

import com.entity.XunchadakaEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 巡查打卡
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-03-03 19:36:49
 */
public class XunchadakaModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 巡查位置
	 */
	
	private String xunchaweizhi;
		
	/**
	 * 任务封面
	 */
	
	private String renwufengmian;
		
	/**
	 * 巡查时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date xunchashijian;
		
	/**
	 * 打卡时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date dakashijian;
		
	/**
	 * 打卡定位
	 */
	
	private String dakadingwei;
		
	/**
	 * 巡查轨迹
	 */
	
	private String xunchaguiji;
		
	/**
	 * 学生学号
	 */
	
	private String xueshengxuehao;
		
	/**
	 * 学生姓名
	 */
	
	private String xueshengxingming;
		
	/**
	 * 获得积分
	 */
	
	private Double jifen;
		
	/**
	 * 跨表用户id
	 */
	
	private Long crossuserid;
		
	/**
	 * 跨表主键id
	 */
	
	private Long crossrefid;
		
	/**
	 * 是否审核
	 */
	
	private String sfsh;
		
	/**
	 * 审核回复
	 */
	
	private String shhf;
				
	
	/**
	 * 设置：巡查位置
	 */
	 
	public void setXunchaweizhi(String xunchaweizhi) {
		this.xunchaweizhi = xunchaweizhi;
	}
	
	/**
	 * 获取：巡查位置
	 */
	public String getXunchaweizhi() {
		return xunchaweizhi;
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
	 * 设置：巡查时间
	 */
	 
	public void setXunchashijian(Date xunchashijian) {
		this.xunchashijian = xunchashijian;
	}
	
	/**
	 * 获取：巡查时间
	 */
	public Date getXunchashijian() {
		return xunchashijian;
	}
				
	
	/**
	 * 设置：打卡时间
	 */
	 
	public void setDakashijian(Date dakashijian) {
		this.dakashijian = dakashijian;
	}
	
	/**
	 * 获取：打卡时间
	 */
	public Date getDakashijian() {
		return dakashijian;
	}
				
	
	/**
	 * 设置：打卡定位
	 */
	 
	public void setDakadingwei(String dakadingwei) {
		this.dakadingwei = dakadingwei;
	}
	
	/**
	 * 获取：打卡定位
	 */
	public String getDakadingwei() {
		return dakadingwei;
	}
				
	
	/**
	 * 设置：巡查轨迹
	 */
	 
	public void setXunchaguiji(String xunchaguiji) {
		this.xunchaguiji = xunchaguiji;
	}
	
	/**
	 * 获取：巡查轨迹
	 */
	public String getXunchaguiji() {
		return xunchaguiji;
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
	 * 设置：获得积分
	 */
	 
	public void setJifen(Double jifen) {
		this.jifen = jifen;
	}
	
	/**
	 * 获取：获得积分
	 */
	public Double getJifen() {
		return jifen;
	}
				
	
	/**
	 * 设置：跨表用户id
	 */
	 
	public void setCrossuserid(Long crossuserid) {
		this.crossuserid = crossuserid;
	}
	
	/**
	 * 获取：跨表用户id
	 */
	public Long getCrossuserid() {
		return crossuserid;
	}
				
	
	/**
	 * 设置：跨表主键id
	 */
	 
	public void setCrossrefid(Long crossrefid) {
		this.crossrefid = crossrefid;
	}
	
	/**
	 * 获取：跨表主键id
	 */
	public Long getCrossrefid() {
		return crossrefid;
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
