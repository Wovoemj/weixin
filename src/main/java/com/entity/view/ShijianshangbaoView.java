package com.entity.view;

import com.entity.ShijianshangbaoEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 事件上报
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-03-03 19:36:48
 */
@TableName("shijianshangbao")
public class ShijianshangbaoView  extends ShijianshangbaoEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public ShijianshangbaoView(){
	}
 
 	public ShijianshangbaoView(ShijianshangbaoEntity shijianshangbaoEntity){
 	try {
			BeanUtils.copyProperties(this, shijianshangbaoEntity);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
