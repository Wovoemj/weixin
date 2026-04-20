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


import com.dao.TousuyujianyiDao;
import com.entity.TousuyujianyiEntity;
import com.service.TousuyujianyiService;
import com.entity.vo.TousuyujianyiVO;
import com.entity.view.TousuyujianyiView;

@Service("tousuyujianyiService")
public class TousuyujianyiServiceImpl extends ServiceImpl<TousuyujianyiDao, TousuyujianyiEntity> implements TousuyujianyiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<TousuyujianyiEntity> page = this.selectPage(
                new Query<TousuyujianyiEntity>(params).getPage(),
                new EntityWrapper<TousuyujianyiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<TousuyujianyiEntity> wrapper) {
		  Page<TousuyujianyiView> page =new Query<TousuyujianyiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<TousuyujianyiVO> selectListVO(Wrapper<TousuyujianyiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public TousuyujianyiVO selectVO(Wrapper<TousuyujianyiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<TousuyujianyiView> selectListView(Wrapper<TousuyujianyiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public TousuyujianyiView selectView(Wrapper<TousuyujianyiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
