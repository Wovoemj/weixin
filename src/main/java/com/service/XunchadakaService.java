package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.XunchadakaEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.XunchadakaVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.XunchadakaView;


/**
 * 巡查打卡
 *
 * @author 
 * @email 
 * @date 2026-03-03 19:36:49
 */
public interface XunchadakaService extends IService<XunchadakaEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<XunchadakaVO> selectListVO(Wrapper<XunchadakaEntity> wrapper);
   	
   	XunchadakaVO selectVO(@Param("ew") Wrapper<XunchadakaEntity> wrapper);
   	
   	List<XunchadakaView> selectListView(Wrapper<XunchadakaEntity> wrapper);
   	
   	XunchadakaView selectView(@Param("ew") Wrapper<XunchadakaEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<XunchadakaEntity> wrapper);

   	

}

