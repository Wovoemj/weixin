package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.ShijianfenpeiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.ShijianfenpeiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.ShijianfenpeiView;


/**
 * 事件分配
 *
 * @author 
 * @email 
 * @date 2026-03-03 19:36:48
 */
public interface ShijianfenpeiService extends IService<ShijianfenpeiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ShijianfenpeiVO> selectListVO(Wrapper<ShijianfenpeiEntity> wrapper);
   	
   	ShijianfenpeiVO selectVO(@Param("ew") Wrapper<ShijianfenpeiEntity> wrapper);
   	
   	List<ShijianfenpeiView> selectListView(Wrapper<ShijianfenpeiEntity> wrapper);
   	
   	ShijianfenpeiView selectView(@Param("ew") Wrapper<ShijianfenpeiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ShijianfenpeiEntity> wrapper);

   	

}

