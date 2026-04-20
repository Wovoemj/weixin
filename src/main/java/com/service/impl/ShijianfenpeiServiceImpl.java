package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.ShijianfenpeiDao;
import com.entity.ShijianfenpeiEntity;
import com.service.ShijianfenpeiService;
import com.entity.vo.ShijianfenpeiVO;
import com.entity.view.ShijianfenpeiView;

@Service("shijianfenpeiService")
public class ShijianfenpeiServiceImpl extends ServiceImpl<ShijianfenpeiDao, ShijianfenpeiEntity> implements ShijianfenpeiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ShijianfenpeiEntity> page = this.selectPage(
                new Query<ShijianfenpeiEntity>(params).getPage(),
                new EntityWrapper<ShijianfenpeiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ShijianfenpeiEntity> wrapper) {
		  Page<ShijianfenpeiView> page =new Query<ShijianfenpeiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<ShijianfenpeiVO> selectListVO(Wrapper<ShijianfenpeiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ShijianfenpeiVO selectVO(Wrapper<ShijianfenpeiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ShijianfenpeiView> selectListView(Wrapper<ShijianfenpeiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ShijianfenpeiView selectView(Wrapper<ShijianfenpeiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
