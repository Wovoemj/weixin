package com.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import lombok.*;
import cn.hutool.core.annotation.Alias;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


/**
 * 设备巡检
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-03-03 19:36:49
 */
@TableName("shebeixunjian")
@Data
public class ShebeixunjianEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public ShebeixunjianEntity() {
		
	}
	
	public ShebeixunjianEntity(T t) {
		try {
			BeanUtils.copyProperties(t, this);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	
	/**
	 * 主键id
	 */
    @TableId(type = IdType.AUTO)
	private Long id;
	/**
	 * 设备编号
	 */
							private String shebeibianhao;
	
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
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
