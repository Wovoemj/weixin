package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.ZhishixuexiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.ZhishixuexiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.ZhishixuexiView;


/**
 * 知识学习
 *
 * @author 
 * @email 
 * @date 2026-03-03 19:36:48
 */
public interface ZhishixuexiService extends IService<ZhishixuexiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ZhishixuexiVO> selectListVO(Wrapper<ZhishixuexiEntity> wrapper);
   	
   	ZhishixuexiVO selectVO(@Param("ew") Wrapper<ZhishixuexiEntity> wrapper);
   	
   	List<ZhishixuexiView> selectListView(Wrapper<ZhishixuexiEntity> wrapper);
   	
   	ZhishixuexiView selectView(@Param("ew") Wrapper<ZhishixuexiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ZhishixuexiEntity> wrapper);

   	

}

