package com.dao;

import com.entity.UrgenthelpEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.UrgenthelpVO;
import com.entity.view.UrgenthelpView;


/**
 * 紧急救助
 * 
 * @author 
 * @email 
 * @date 2026-03-03 19:36:48
 */
public interface UrgenthelpDao extends BaseMapper<UrgenthelpEntity> {
	
	List<UrgenthelpVO> selectListVO(@Param("ew") Wrapper<UrgenthelpEntity> wrapper);
	
	UrgenthelpVO selectVO(@Param("ew") Wrapper<UrgenthelpEntity> wrapper);
	
	List<UrgenthelpView> selectListView(@Param("ew") Wrapper<UrgenthelpEntity> wrapper);

	List<UrgenthelpView> selectListView(Pagination page,@Param("ew") Wrapper<UrgenthelpEntity> wrapper);

	
	UrgenthelpView selectView(@Param("ew") Wrapper<UrgenthelpEntity> wrapper);
	

}
