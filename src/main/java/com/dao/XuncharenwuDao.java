package com.dao;

import com.entity.XuncharenwuEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.XuncharenwuVO;
import com.entity.view.XuncharenwuView;


/**
 * 巡查任务
 * 
 * @author 
 * @email 
 * @date 2026-03-03 19:36:49
 */
public interface XuncharenwuDao extends BaseMapper<XuncharenwuEntity> {
	
	List<XuncharenwuVO> selectListVO(@Param("ew") Wrapper<XuncharenwuEntity> wrapper);
	
	XuncharenwuVO selectVO(@Param("ew") Wrapper<XuncharenwuEntity> wrapper);
	
	List<XuncharenwuView> selectListView(@Param("ew") Wrapper<XuncharenwuEntity> wrapper);

	List<XuncharenwuView> selectListView(Pagination page,@Param("ew") Wrapper<XuncharenwuEntity> wrapper);

	
	XuncharenwuView selectView(@Param("ew") Wrapper<XuncharenwuEntity> wrapper);
	

}
