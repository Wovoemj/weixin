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
 * 监控设备
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-03-03 19:36:49
 */
@TableName("jiankongshebei")
@Data
public class JiankongshebeiEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public JiankongshebeiEntity() {
		
	}
	
	public JiankongshebeiEntity(T t) {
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
	 * 设备详情
	 */
							private String shebeixiangqing;
	
	/**
	 * 安装位置
	 */
							private String anzhuangweizhi;
	
	/**
	 * 监控图片
	 */
							private String jiankongtupian;
	
	/**
	 * 配置视频
	 */
							private String peizhishipin;
	
	/**
	 * 设备状态
	 */
							private String shebeizhuangtai;
	
	/**
	 * 更新时间
	 */
				@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
					private Date gengxinshijian;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
