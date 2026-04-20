package com.entity.view;

import com.entity.AnquanzhishiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 安全知识
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-03-03 19:36:47
 */
@TableName("anquanzhishi")
public class AnquanzhishiView  extends AnquanzhishiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public AnquanzhishiView(){
	}
 
 	public AnquanzhishiView(AnquanzhishiEntity anquanzhishiEntity){
 	try {
			BeanUtils.copyProperties(this, anquanzhishiEntity);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
