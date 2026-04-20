package com.entity.model;

import com.entity.AnquanzhishiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 安全知识
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-03-03 19:36:47
 */
public class AnquanzhishiModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 知识类型
	 */
	
	private String zhishileixing;
		
	/**
	 * 知识视频
	 */
	
	private String zhishishipin;
		
	/**
	 * 案例
	 */
	
	private String anli;
		
	/**
	 * 预防措施
	 */
	
	private String yufangcuoshi;
		
	/**
	 * 知识内容
	 */
	
	private String zhishineirong;
		
	/**
	 * 知识封面
	 */
	
	private String zhishifengmian;
		
	/**
	 * 发布日期
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date faburiqi;
		
	/**
	 * 学习积分
	 */
	
	private Double jifen;
				
	
	/**
	 * 设置：知识类型
	 */
	 
	public void setZhishileixing(String zhishileixing) {
		this.zhishileixing = zhishileixing;
	}
	
	/**
	 * 获取：知识类型
	 */
	public String getZhishileixing() {
		return zhishileixing;
	}
				
	
	/**
	 * 设置：知识视频
	 */
	 
	public void setZhishishipin(String zhishishipin) {
		this.zhishishipin = zhishishipin;
	}
	
	/**
	 * 获取：知识视频
	 */
	public String getZhishishipin() {
		return zhishishipin;
	}
				
	
	/**
	 * 设置：案例
	 */
	 
	public void setAnli(String anli) {
		this.anli = anli;
	}
	
	/**
	 * 获取：案例
	 */
	public String getAnli() {
		return anli;
	}
				
	
	/**
	 * 设置：预防措施
	 */
	 
	public void setYufangcuoshi(String yufangcuoshi) {
		this.yufangcuoshi = yufangcuoshi;
	}
	
	/**
	 * 获取：预防措施
	 */
	public String getYufangcuoshi() {
		return yufangcuoshi;
	}
				
	
	/**
	 * 设置：知识内容
	 */
	 
	public void setZhishineirong(String zhishineirong) {
		this.zhishineirong = zhishineirong;
	}
	
	/**
	 * 获取：知识内容
	 */
	public String getZhishineirong() {
		return zhishineirong;
	}
				
	
	/**
	 * 设置：知识封面
	 */
	 
	public void setZhishifengmian(String zhishifengmian) {
		this.zhishifengmian = zhishifengmian;
	}
	
	/**
	 * 获取：知识封面
	 */
	public String getZhishifengmian() {
		return zhishifengmian;
	}
				
	
	/**
	 * 设置：发布日期
	 */
	 
	public void setFaburiqi(Date faburiqi) {
		this.faburiqi = faburiqi;
	}
	
	/**
	 * 获取：发布日期
	 */
	public Date getFaburiqi() {
		return faburiqi;
	}
				
	
	/**
	 * 设置：学习积分
	 */
	 
	public void setJifen(Double jifen) {
		this.jifen = jifen;
	}
	
	/**
	 * 获取：学习积分
	 */
	public Double getJifen() {
		return jifen;
	}
			
}
