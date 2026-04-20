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
 * 任务完成
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-03-03 19:36:48
 */
@TableName("renwuwancheng")
@Data
public class RenwuwanchengEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public RenwuwanchengEntity() {
		
	}
	
	public RenwuwanchengEntity(T t) {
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
	 * 任务编号
	 */
							private String renwubianhao;
	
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
				@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
	@DateTimeFormat
					private Date renwushijian;
	
	/**
	 * 完成时间
	 */
				@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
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
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
