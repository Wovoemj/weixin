package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.ShijianshangbaoEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.ShijianshangbaoVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.ShijianshangbaoView;


/**
 * 事件上报
 *
 * @author 
 * @email 
 * @date 2026-03-03 19:36:48
 */
public interface ShijianshangbaoService extends IService<ShijianshangbaoEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ShijianshangbaoVO> selectListVO(Wrapper<ShijianshangbaoEntity> wrapper);
   	
   	ShijianshangbaoVO selectVO(@Param("ew") Wrapper<ShijianshangbaoEntity> wrapper);
   	
   	List<ShijianshangbaoView> selectListView(Wrapper<ShijianshangbaoEntity> wrapper);
   	
   	ShijianshangbaoView selectView(@Param("ew") Wrapper<ShijianshangbaoEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ShijianshangbaoEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<ShijianshangbaoEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<ShijianshangbaoEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<ShijianshangbaoEntity> wrapper);



}

