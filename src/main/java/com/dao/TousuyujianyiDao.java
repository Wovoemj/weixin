package com.dao;

import com.entity.TousuyujianyiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.TousuyujianyiVO;
import com.entity.view.TousuyujianyiView;


/**
 * 投诉与建议
 * 
 * @author 
 * @email 
 * @date 2026-03-03 19:36:49
 */
public interface TousuyujianyiDao extends BaseMapper<TousuyujianyiEntity> {
	
	List<TousuyujianyiVO> selectListVO(@Param("ew") Wrapper<TousuyujianyiEntity> wrapper);
	
	TousuyujianyiVO selectVO(@Param("ew") Wrapper<TousuyujianyiEntity> wrapper);
	
	List<TousuyujianyiView> selectListView(@Param("ew") Wrapper<TousuyujianyiEntity> wrapper);

	List<TousuyujianyiView> selectListView(Pagination page,@Param("ew") Wrapper<TousuyujianyiEntity> wrapper);

	
	TousuyujianyiView selectView(@Param("ew") Wrapper<TousuyujianyiEntity> wrapper);
	

}
