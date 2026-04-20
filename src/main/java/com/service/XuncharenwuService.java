package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.XuncharenwuEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.XuncharenwuVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.XuncharenwuView;


/**
 * 巡查任务
 *
 * @author 
 * @email 
 * @date 2026-03-03 19:36:49
 */
public interface XuncharenwuService extends IService<XuncharenwuEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<XuncharenwuVO> selectListVO(Wrapper<XuncharenwuEntity> wrapper);
   	
   	XuncharenwuVO selectVO(@Param("ew") Wrapper<XuncharenwuEntity> wrapper);
   	
   	List<XuncharenwuView> selectListView(Wrapper<XuncharenwuEntity> wrapper);
   	
   	XuncharenwuView selectView(@Param("ew") Wrapper<XuncharenwuEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<XuncharenwuEntity> wrapper);

   	

}

