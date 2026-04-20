package com.dao;

import com.entity.ShijianfenpeiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.ShijianfenpeiVO;
import com.entity.view.ShijianfenpeiView;


/**
 * 事件分配
 * 
 * @author 
 * @email 
 * @date 2026-03-03 19:36:48
 */
public interface ShijianfenpeiDao extends BaseMapper<ShijianfenpeiEntity> {
	
	List<ShijianfenpeiVO> selectListVO(@Param("ew") Wrapper<ShijianfenpeiEntity> wrapper);
	
	ShijianfenpeiVO selectVO(@Param("ew") Wrapper<ShijianfenpeiEntity> wrapper);
	
	List<ShijianfenpeiView> selectListView(@Param("ew") Wrapper<ShijianfenpeiEntity> wrapper);

	List<ShijianfenpeiView> selectListView(Pagination page,@Param("ew") Wrapper<ShijianfenpeiEntity> wrapper);

	
	ShijianfenpeiView selectView(@Param("ew") Wrapper<ShijianfenpeiEntity> wrapper);
	

}
