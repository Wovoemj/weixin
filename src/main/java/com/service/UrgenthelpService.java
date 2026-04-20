package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.UrgenthelpEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.UrgenthelpVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.UrgenthelpView;


/**
 * 紧急救助
 *
 * @author 
 * @email 
 * @date 2026-03-03 19:36:48
 */
public interface UrgenthelpService extends IService<UrgenthelpEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<UrgenthelpVO> selectListVO(Wrapper<UrgenthelpEntity> wrapper);
   	
   	UrgenthelpVO selectVO(@Param("ew") Wrapper<UrgenthelpEntity> wrapper);
   	
   	List<UrgenthelpView> selectListView(Wrapper<UrgenthelpEntity> wrapper);
   	
   	UrgenthelpView selectView(@Param("ew") Wrapper<UrgenthelpEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<UrgenthelpEntity> wrapper);

   	

}

