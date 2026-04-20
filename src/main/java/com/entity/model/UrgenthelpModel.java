package com.entity.model;

import com.entity.UrgenthelpEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 紧急救助
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-03-03 19:36:48
 */
public class UrgenthelpModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 求助时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date helptime;
		
	/**
	 * 紧急联系人
	 */
	
	private String urgentcontact;
		
	/**
	 * 紧急联系电话
	 */
	
	private String urgentphone;
		
	/**
	 * 求助内容
	 */
	
	private String helpcontent;
		
	/**
	 * 回复内容
	 */
	
	private String shhf;
		
	/**
	 * 用户id
	 */
	
	private Long userid;
		
	/**
	 * 经度
	 */
	
	private Double longitude;
		
	/**
	 * 纬度
	 */
	
	private Double latitude;
		
	/**
	 * 地址
	 */
	
	private String fulladdress;
				
	
	/**
	 * 设置：求助时间
	 */
	 
	public void setHelptime(Date helptime) {
		this.helptime = helptime;
	}
	
	/**
	 * 获取：求助时间
	 */
	public Date getHelptime() {
		return helptime;
	}
				
	
	/**
	 * 设置：紧急联系人
	 */
	 
	public void setUrgentcontact(String urgentcontact) {
		this.urgentcontact = urgentcontact;
	}
	
	/**
	 * 获取：紧急联系人
	 */
	public String getUrgentcontact() {
		return urgentcontact;
	}
				
	
	/**
	 * 设置：紧急联系电话
	 */
	 
	public void setUrgentphone(String urgentphone) {
		this.urgentphone = urgentphone;
	}
	
	/**
	 * 获取：紧急联系电话
	 */
	public String getUrgentphone() {
		return urgentphone;
	}
				
	
	/**
	 * 设置：求助内容
	 */
	 
	public void setHelpcontent(String helpcontent) {
		this.helpcontent = helpcontent;
	}
	
	/**
	 * 获取：求助内容
	 */
	public String getHelpcontent() {
		return helpcontent;
	}
				
	
	/**
	 * 设置：回复内容
	 */
	 
	public void setShhf(String shhf) {
		this.shhf = shhf;
	}
	
	/**
	 * 获取：回复内容
	 */
	public String getShhf() {
		return shhf;
	}
				
	
	/**
	 * 设置：用户id
	 */
	 
	public void setUserid(Long userid) {
		this.userid = userid;
	}
	
	/**
	 * 获取：用户id
	 */
	public Long getUserid() {
		return userid;
	}
				
	
	/**
	 * 设置：经度
	 */
	 
	public void setLongitude(Double longitude) {
		this.longitude = longitude;
	}
	
	/**
	 * 获取：经度
	 */
	public Double getLongitude() {
		return longitude;
	}
				
	
	/**
	 * 设置：纬度
	 */
	 
	public void setLatitude(Double latitude) {
		this.latitude = latitude;
	}
	
	/**
	 * 获取：纬度
	 */
	public Double getLatitude() {
		return latitude;
	}
				
	
	/**
	 * 设置：地址
	 */
	 
	public void setFulladdress(String fulladdress) {
		this.fulladdress = fulladdress;
	}
	
	/**
	 * 获取：地址
	 */
	public String getFulladdress() {
		return fulladdress;
	}
			
}
