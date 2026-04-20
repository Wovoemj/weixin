package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.TousuyujianyiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.TousuyujianyiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.TousuyujianyiView;


/**
 * 投诉与建议
 *
 * @author 
 * @email 
 * @date 2026-03-03 19:36:49
 */
public interface TousuyujianyiService extends IService<TousuyujianyiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<TousuyujianyiVO> selectListVO(Wrapper<TousuyujianyiEntity> wrapper);
   	
   	TousuyujianyiVO selectVO(@Param("ew") Wrapper<TousuyujianyiEntity> wrapper);
   	
   	List<TousuyujianyiView> selectListView(Wrapper<TousuyujianyiEntity> wrapper);
   	
   	TousuyujianyiView selectView(@Param("ew") Wrapper<TousuyujianyiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<TousuyujianyiEntity> wrapper);

   	

}

