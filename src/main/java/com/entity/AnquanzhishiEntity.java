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
 * 安全知识
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-03-03 19:36:47
 */
@TableName("anquanzhishi")
@Data
public class AnquanzhishiEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public AnquanzhishiEntity() {
		
	}
	
	public AnquanzhishiEntity(T t) {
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
	 * 知识名称
	 */
							private String zhishimingcheng;
	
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
				@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
	@DateTimeFormat
					private Date faburiqi;
	
	/**
	 * 学习积分
	 */
							private Double jifen;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
