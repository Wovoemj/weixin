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
 * 事件记录
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-03-03 19:36:48
 */
@TableName("shijianjilu")
@Data
public class ShijianjiluEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public ShijianjiluEntity() {
		
	}
	
	public ShijianjiluEntity(T t) {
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
	 * 上报时间
	 */
				@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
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
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
