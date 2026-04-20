package com.entity.model;

import com.entity.XuncharenwuEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 巡查任务
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-03-03 19:36:49
 */
public class XuncharenwuModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 巡查位置
	 */
	
	private String xunchaweizhi;
		
	/**
	 * 巡查内容
	 */
	
	private String xunchaneirong;
		
	/**
	 * 巡查时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date xunchashijian;
		
	/**
	 * 任务封面
	 */
	
	private String renwufengmian;
		
	/**
	 * 打卡积分
	 */
	
	private Double jifen;
				
	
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
	 * 设置：巡查内容
	 */
	 
	public void setXunchaneirong(String xunchaneirong) {
		this.xunchaneirong = xunchaneirong;
	}
	
	/**
	 * 获取：巡查内容
	 */
	public String getXunchaneirong() {
		return xunchaneirong;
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
	 * 设置：打卡积分
	 */
	 
	public void setJifen(Double jifen) {
		this.jifen = jifen;
	}
	
	/**
	 * 获取：打卡积分
	 */
	public Double getJifen() {
		return jifen;
	}
			
}
