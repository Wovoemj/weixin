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
 * 事件上报
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-03-03 19:36:48
 */
@TableName("shijianshangbao")
@Data
public class ShijianshangbaoEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public ShijianshangbaoEntity() {
		
	}
	
	public ShijianshangbaoEntity(T t) {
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
	 * 事件名称
	 */
							private String shijianmingcheng;
	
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
	 * 视频
	 */
							private String shipin;
	
	/**
	 * 语音
	 */
							private String yuyin;
	
	/**
	 * 上报时间
	 */
				@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
	@DateTimeFormat
					private Date shangbaoshijian;
	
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
	 * 是否审核
	 */
							private String sfsh;
	
	/**
	 * 审核回复
	 */
							private String shhf;
	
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
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
