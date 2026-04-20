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


import com.dao.ZhishixuexiDao;
import com.entity.ZhishixuexiEntity;
import com.service.ZhishixuexiService;
import com.entity.vo.ZhishixuexiVO;
import com.entity.view.ZhishixuexiView;

@Service("zhishixuexiService")
public class ZhishixuexiServiceImpl extends ServiceImpl<ZhishixuexiDao, ZhishixuexiEntity> implements ZhishixuexiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ZhishixuexiEntity> page = this.selectPage(
                new Query<ZhishixuexiEntity>(params).getPage(),
                new EntityWrapper<ZhishixuexiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ZhishixuexiEntity> wrapper) {
		  Page<ZhishixuexiView> page =new Query<ZhishixuexiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<ZhishixuexiVO> selectListVO(Wrapper<ZhishixuexiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ZhishixuexiVO selectVO(Wrapper<ZhishixuexiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ZhishixuexiView> selectListView(Wrapper<ZhishixuexiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ZhishixuexiView selectView(Wrapper<ZhishixuexiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
