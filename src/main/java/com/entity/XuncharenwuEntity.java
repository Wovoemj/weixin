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
 * 巡查任务
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-03-03 19:36:49
 */
@TableName("xuncharenwu")
@Data
public class XuncharenwuEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public XuncharenwuEntity() {
		
	}
	
	public XuncharenwuEntity(T t) {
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
	 * 任务名称
	 */
							private String renwumingcheng;
	
	/**
	 * 巡查位置
	 */
							private String xunchaweizhi;
	
	/**
	 * 巡查内容
	 */
							private String xunchaneirong;
	
	/**
	 * 巡查时间
	 */
				@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
	@DateTimeFormat
					private Date xunchashijian;
	
	/**
	 * 任务封面
	 */
							private String renwufengmian;
	
	/**
	 * 打卡积分
	 */
							private Double jifen;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
