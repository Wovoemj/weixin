package com.dao;

import com.entity.ShijianjiluEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.ShijianjiluVO;
import com.entity.view.ShijianjiluView;


/**
 * 事件记录
 * 
 * @author 
 * @email 
 * @date 2026-03-03 19:36:48
 */
public interface ShijianjiluDao extends BaseMapper<ShijianjiluEntity> {
	
	List<ShijianjiluVO> selectListVO(@Param("ew") Wrapper<ShijianjiluEntity> wrapper);
	
	ShijianjiluVO selectVO(@Param("ew") Wrapper<ShijianjiluEntity> wrapper);
	
	List<ShijianjiluView> selectListView(@Param("ew") Wrapper<ShijianjiluEntity> wrapper);

	List<ShijianjiluView> selectListView(Pagination page,@Param("ew") Wrapper<ShijianjiluEntity> wrapper);

	
	ShijianjiluView selectView(@Param("ew") Wrapper<ShijianjiluEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<ShijianjiluEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<ShijianjiluEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<ShijianjiluEntity> wrapper);



}
