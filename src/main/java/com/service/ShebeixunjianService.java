package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.ShebeixunjianEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.ShebeixunjianVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.ShebeixunjianView;


/**
 * 设备巡检
 *
 * @author 
 * @email 
 * @date 2026-03-03 19:36:49
 */
public interface ShebeixunjianService extends IService<ShebeixunjianEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ShebeixunjianVO> selectListVO(Wrapper<ShebeixunjianEntity> wrapper);
   	
   	ShebeixunjianVO selectVO(@Param("ew") Wrapper<ShebeixunjianEntity> wrapper);
   	
   	List<ShebeixunjianView> selectListView(Wrapper<ShebeixunjianEntity> wrapper);
   	
   	ShebeixunjianView selectView(@Param("ew") Wrapper<ShebeixunjianEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ShebeixunjianEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<ShebeixunjianEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<ShebeixunjianEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<ShebeixunjianEntity> wrapper);



}

