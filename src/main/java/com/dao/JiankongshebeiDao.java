package com.dao;

import com.entity.JiankongshebeiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.JiankongshebeiVO;
import com.entity.view.JiankongshebeiView;


/**
 * 监控设备
 * 
 * @author 
 * @email 
 * @date 2026-03-03 19:36:49
 */
public interface JiankongshebeiDao extends BaseMapper<JiankongshebeiEntity> {
	
	List<JiankongshebeiVO> selectListVO(@Param("ew") Wrapper<JiankongshebeiEntity> wrapper);
	
	JiankongshebeiVO selectVO(@Param("ew") Wrapper<JiankongshebeiEntity> wrapper);
	
	List<JiankongshebeiView> selectListView(@Param("ew") Wrapper<JiankongshebeiEntity> wrapper);

	List<JiankongshebeiView> selectListView(Pagination page,@Param("ew") Wrapper<JiankongshebeiEntity> wrapper);

	
	JiankongshebeiView selectView(@Param("ew") Wrapper<JiankongshebeiEntity> wrapper);
	

}
