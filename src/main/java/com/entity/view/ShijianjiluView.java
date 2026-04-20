package com.entity.view;

import com.entity.ShijianjiluEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 事件记录
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-03-03 19:36:48
 */
@TableName("shijianjilu")
public class ShijianjiluView  extends ShijianjiluEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public ShijianjiluView(){
	}
 
 	public ShijianjiluView(ShijianjiluEntity shijianjiluEntity){
 	try {
			BeanUtils.copyProperties(this, shijianjiluEntity);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
