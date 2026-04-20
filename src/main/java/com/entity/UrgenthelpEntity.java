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
 * 紧急救助
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-03-03 19:36:48
 */
@TableName("urgenthelp")
@Data
public class UrgenthelpEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public UrgenthelpEntity() {
		
	}
	
	public UrgenthelpEntity(T t) {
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
	 * 求助用户
	 */
							private String username;
	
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
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
