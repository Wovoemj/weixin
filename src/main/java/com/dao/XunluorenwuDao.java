package com.dao;

import com.entity.XunluorenwuEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.XunluorenwuVO;
import com.entity.view.XunluorenwuView;


/**
 * 巡逻任务
 * 
 * @author 
 * @email 
 * @date 2026-03-03 19:36:48
 */
public interface XunluorenwuDao extends BaseMapper<XunluorenwuEntity> {
	
	List<XunluorenwuVO> selectListVO(@Param("ew") Wrapper<XunluorenwuEntity> wrapper);
	
	XunluorenwuVO selectVO(@Param("ew") Wrapper<XunluorenwuEntity> wrapper);
	
	List<XunluorenwuView> selectListView(@Param("ew") Wrapper<XunluorenwuEntity> wrapper);

	List<XunluorenwuView> selectListView(Pagination page,@Param("ew") Wrapper<XunluorenwuEntity> wrapper);

	
	XunluorenwuView selectView(@Param("ew") Wrapper<XunluorenwuEntity> wrapper);
	

}
