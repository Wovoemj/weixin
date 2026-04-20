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


import com.dao.XuncharenwuDao;
import com.entity.XuncharenwuEntity;
import com.service.XuncharenwuService;
import com.entity.vo.XuncharenwuVO;
import com.entity.view.XuncharenwuView;

@Service("xuncharenwuService")
public class XuncharenwuServiceImpl extends ServiceImpl<XuncharenwuDao, XuncharenwuEntity> implements XuncharenwuService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<XuncharenwuEntity> page = this.selectPage(
                new Query<XuncharenwuEntity>(params).getPage(),
                new EntityWrapper<XuncharenwuEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<XuncharenwuEntity> wrapper) {
		  Page<XuncharenwuView> page =new Query<XuncharenwuView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<XuncharenwuVO> selectListVO(Wrapper<XuncharenwuEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public XuncharenwuVO selectVO(Wrapper<XuncharenwuEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<XuncharenwuView> selectListView(Wrapper<XuncharenwuEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public XuncharenwuView selectView(Wrapper<XuncharenwuEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
