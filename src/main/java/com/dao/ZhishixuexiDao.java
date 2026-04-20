package com.dao;

import com.entity.ZhishixuexiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.ZhishixuexiVO;
import com.entity.view.ZhishixuexiView;


/**
 * 知识学习
 * 
 * @author 
 * @email 
 * @date 2026-03-03 19:36:48
 */
public interface ZhishixuexiDao extends BaseMapper<ZhishixuexiEntity> {
	
	List<ZhishixuexiVO> selectListVO(@Param("ew") Wrapper<ZhishixuexiEntity> wrapper);
	
	ZhishixuexiVO selectVO(@Param("ew") Wrapper<ZhishixuexiEntity> wrapper);
	
	List<ZhishixuexiView> selectListView(@Param("ew") Wrapper<ZhishixuexiEntity> wrapper);

	List<ZhishixuexiView> selectListView(Pagination page,@Param("ew") Wrapper<ZhishixuexiEntity> wrapper);

	
	ZhishixuexiView selectView(@Param("ew") Wrapper<ZhishixuexiEntity> wrapper);
	

}
