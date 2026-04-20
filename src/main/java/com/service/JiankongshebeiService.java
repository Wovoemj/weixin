package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.JiankongshebeiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.JiankongshebeiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.JiankongshebeiView;


/**
 * 监控设备
 *
 * @author 
 * @email 
 * @date 2026-03-03 19:36:49
 */
public interface JiankongshebeiService extends IService<JiankongshebeiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<JiankongshebeiVO> selectListVO(Wrapper<JiankongshebeiEntity> wrapper);
   	
   	JiankongshebeiVO selectVO(@Param("ew") Wrapper<JiankongshebeiEntity> wrapper);
   	
   	List<JiankongshebeiView> selectListView(Wrapper<JiankongshebeiEntity> wrapper);
   	
   	JiankongshebeiView selectView(@Param("ew") Wrapper<JiankongshebeiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<JiankongshebeiEntity> wrapper);

   	

}

