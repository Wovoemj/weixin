package com.dao;

import com.entity.ShebeixunjianEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.ShebeixunjianVO;
import com.entity.view.ShebeixunjianView;


/**
 * 设备巡检
 * 
 * @author 
 * @email 
 * @date 2026-03-03 19:36:49
 */
public interface ShebeixunjianDao extends BaseMapper<ShebeixunjianEntity> {
	
	List<ShebeixunjianVO> selectListVO(@Param("ew") Wrapper<ShebeixunjianEntity> wrapper);
	
	ShebeixunjianVO selectVO(@Param("ew") Wrapper<ShebeixunjianEntity> wrapper);
	
	List<ShebeixunjianView> selectListView(@Param("ew") Wrapper<ShebeixunjianEntity> wrapper);

	List<ShebeixunjianView> selectListView(Pagination page,@Param("ew") Wrapper<ShebeixunjianEntity> wrapper);

	
	ShebeixunjianView selectView(@Param("ew") Wrapper<ShebeixunjianEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<ShebeixunjianEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<ShebeixunjianEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<ShebeixunjianEntity> wrapper);



}
