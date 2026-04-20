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
 * 投诉与建议
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-03-03 19:36:49
 */
@TableName("tousuyujianyi")
@Data
public class TousuyujianyiEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public TousuyujianyiEntity() {
		
	}
	
	public TousuyujianyiEntity(T t) {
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
	 * 投诉编号
	 */
							private String tousubianhao;
	
	/**
	 * 标题
	 */
							private String biaoti;
	
	/**
	 * 类型
	 */
							private String leixing;
	
	/**
	 * 封面
	 */
							private String fengmian;
	
	/**
	 * 内容
	 */
							private String neirong;
	
	/**
	 * 发布时间
	 */
				@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
	@DateTimeFormat
					private Date fabushijian;
	
	/**
	 * 学生学号
	 */
							private String xueshengxuehao;
	
	/**
	 * 学生姓名
	 */
							private String xueshengxingming;
	
	/**
	 * 是否匿名
	 */
							private String isanon;
	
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
