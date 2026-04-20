package com.entity.model;

import com.entity.JiankongshebeiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 监控设备
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-03-03 19:36:49
 */
public class JiankongshebeiModel  implements Serializable {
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
	 * 设备详情
	 */
	
	private String shebeixiangqing;
		
	/**
	 * 安装位置
	 */
	
	private String anzhuangweizhi;
		
	/**
	 * 监控图片
	 */
	
	private String jiankongtupian;
		
	/**
	 * 配置视频
	 */
	
	private String peizhishipin;
		
	/**
	 * 设备状态
	 */
	
	private String shebeizhuangtai;
		
	/**
	 * 更新时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date gengxinshijian;
				
	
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
	 * 设置：设备详情
	 */
	 
	public void setShebeixiangqing(String shebeixiangqing) {
		this.shebeixiangqing = shebeixiangqing;
	}
	
	/**
	 * 获取：设备详情
	 */
	public String getShebeixiangqing() {
		return shebeixiangqing;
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
	 * 设置：配置视频
	 */
	 
	public void setPeizhishipin(String peizhishipin) {
		this.peizhishipin = peizhishipin;
	}
	
	/**
	 * 获取：配置视频
	 */
	public String getPeizhishipin() {
		return peizhishipin;
	}
				
	
	/**
	 * 设置：设备状态
	 */
	 
	public void setShebeizhuangtai(String shebeizhuangtai) {
		this.shebeizhuangtai = shebeizhuangtai;
	}
	
	/**
	 * 获取：设备状态
	 */
	public String getShebeizhuangtai() {
		return shebeizhuangtai;
	}
				
	
	/**
	 * 设置：更新时间
	 */
	 
	public void setGengxinshijian(Date gengxinshijian) {
		this.gengxinshijian = gengxinshijian;
	}
	
	/**
	 * 获取：更新时间
	 */
	public Date getGengxinshijian() {
		return gengxinshijian;
	}
			
}
