package com.dao;

import com.entity.ShijianshangbaoEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.ShijianshangbaoVO;
import com.entity.view.ShijianshangbaoView;


/**
 * 事件上报
 * 
 * @author 
 * @email 
 * @date 2026-03-03 19:36:48
 */
public interface ShijianshangbaoDao extends BaseMapper<ShijianshangbaoEntity> {
	
	List<ShijianshangbaoVO> selectListVO(@Param("ew") Wrapper<ShijianshangbaoEntity> wrapper);
	
	ShijianshangbaoVO selectVO(@Param("ew") Wrapper<ShijianshangbaoEntity> wrapper);
	
	List<ShijianshangbaoView> selectListView(@Param("ew") Wrapper<ShijianshangbaoEntity> wrapper);

	List<ShijianshangbaoView> selectListView(Pagination page,@Param("ew") Wrapper<ShijianshangbaoEntity> wrapper);

	
	ShijianshangbaoView selectView(@Param("ew") Wrapper<ShijianshangbaoEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<ShijianshangbaoEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<ShijianshangbaoEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<ShijianshangbaoEntity> wrapper);



}
