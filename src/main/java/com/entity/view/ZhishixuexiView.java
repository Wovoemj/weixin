package com.entity.view;

import com.entity.ZhishixuexiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 知识学习
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-03-03 19:36:48
 */
@TableName("zhishixuexi")
public class ZhishixuexiView  extends ZhishixuexiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public ZhishixuexiView(){
	}
 
 	public ZhishixuexiView(ZhishixuexiEntity zhishixuexiEntity){
 	try {
			BeanUtils.copyProperties(this, zhishixuexiEntity);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
