package com.dao;

import com.entity.XunchadakaEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.XunchadakaVO;
import com.entity.view.XunchadakaView;


/**
 * 巡查打卡
 * 
 * @author 
 * @email 
 * @date 2026-03-03 19:36:49
 */
public interface XunchadakaDao extends BaseMapper<XunchadakaEntity> {
	
	List<XunchadakaVO> selectListVO(@Param("ew") Wrapper<XunchadakaEntity> wrapper);
	
	XunchadakaVO selectVO(@Param("ew") Wrapper<XunchadakaEntity> wrapper);
	
	List<XunchadakaView> selectListView(@Param("ew") Wrapper<XunchadakaEntity> wrapper);

	List<XunchadakaView> selectListView(Pagination page,@Param("ew") Wrapper<XunchadakaEntity> wrapper);

	
	XunchadakaView selectView(@Param("ew") Wrapper<XunchadakaEntity> wrapper);
	

}
