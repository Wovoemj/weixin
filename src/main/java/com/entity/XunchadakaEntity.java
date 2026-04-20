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
 * 巡查打卡
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-03-03 19:36:49
 */
@TableName("xunchadaka")
@Data
public class XunchadakaEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public XunchadakaEntity() {
		
	}
	
	public XunchadakaEntity(T t) {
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
	 * 任务封面
	 */
							private String renwufengmian;
	
	/**
	 * 巡查时间
	 */
				@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
	@DateTimeFormat
					private Date xunchashijian;
	
	/**
	 * 打卡时间
	 */
				@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
					private Date dakashijian;
	
	/**
	 * 打卡定位
	 */
							private String dakadingwei;
	
	/**
	 * 巡查轨迹
	 */
							private String xunchaguiji;
	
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
	 * 跨表用户id
	 */
							private Long crossuserid;
	
	/**
	 * 跨表主键id
	 */
							private Long crossrefid;
	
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
