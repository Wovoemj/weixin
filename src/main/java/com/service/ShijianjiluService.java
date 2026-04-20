package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.ShijianjiluEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.ShijianjiluVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.ShijianjiluView;


/**
 * 事件记录
 *
 * @author 
 * @email 
 * @date 2026-03-03 19:36:48
 */
public interface ShijianjiluService extends IService<ShijianjiluEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ShijianjiluVO> selectListVO(Wrapper<ShijianjiluEntity> wrapper);
   	
   	ShijianjiluVO selectVO(@Param("ew") Wrapper<ShijianjiluEntity> wrapper);
   	
   	List<ShijianjiluView> selectListView(Wrapper<ShijianjiluEntity> wrapper);
   	
   	ShijianjiluView selectView(@Param("ew") Wrapper<ShijianjiluEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ShijianjiluEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<ShijianjiluEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<ShijianjiluEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<ShijianjiluEntity> wrapper);



}

