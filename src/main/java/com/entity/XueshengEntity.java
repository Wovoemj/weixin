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
 * 学生
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-03-03 19:36:47
 */
@TableName("xuesheng")
@Data
public class XueshengEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public XueshengEntity() {
		
	}
	
	public XueshengEntity(T t) {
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
    @TableId
	private Long id;
	/**
	 * 学生学号
	 */
							private String xueshengxuehao;
	
	/**
	 * 学生姓名
	 */
							private String xueshengxingming;
	
	/**
	 * 密码
	 */
							private String mima;
	
	/**
	 * 性别
	 */
							private String xingbie;
	
	/**
	 * 班级
	 */
							private String banji;
	
	/**
	 * 头像
	 */
							private String touxiang;
	
	/**
	 * 紧急联系人
	 */
							private String urgentcontact;
	
	/**
	 * 紧急联系电话
	 */
							private String urgentphone;
	
	/**
	 * 积分
	 */
							private Double jifen;
	
	/**
	 * 手机号
	 */
							private String mobile;
	
	/**
	 * 状态
	 */
							private Integer status;
	
	/**
	 * 微信openid
	 */
							private String openid;
	
	/**
	 * 微信昵称
	 */
							private String nickname;
	
	/**
	 * 微信头像
	 */
							private String avatarurl;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
