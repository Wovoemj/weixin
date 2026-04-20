package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.XunluorenwuEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.XunluorenwuVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.XunluorenwuView;


/**
 * 巡逻任务
 *
 * @author 
 * @email 
 * @date 2026-03-03 19:36:48
 */
public interface XunluorenwuService extends IService<XunluorenwuEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<XunluorenwuVO> selectListVO(Wrapper<XunluorenwuEntity> wrapper);
   	
   	XunluorenwuVO selectVO(@Param("ew") Wrapper<XunluorenwuEntity> wrapper);
   	
   	List<XunluorenwuView> selectListView(Wrapper<XunluorenwuEntity> wrapper);
   	
   	XunluorenwuView selectView(@Param("ew") Wrapper<XunluorenwuEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<XunluorenwuEntity> wrapper);

   	

}

