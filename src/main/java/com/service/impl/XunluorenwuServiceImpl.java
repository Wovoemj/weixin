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


import com.dao.XunluorenwuDao;
import com.entity.XunluorenwuEntity;
import com.service.XunluorenwuService;
import com.entity.vo.XunluorenwuVO;
import com.entity.view.XunluorenwuView;

@Service("xunluorenwuService")
public class XunluorenwuServiceImpl extends ServiceImpl<XunluorenwuDao, XunluorenwuEntity> implements XunluorenwuService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<XunluorenwuEntity> page = this.selectPage(
                new Query<XunluorenwuEntity>(params).getPage(),
                new EntityWrapper<XunluorenwuEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<XunluorenwuEntity> wrapper) {
		  Page<XunluorenwuView> page =new Query<XunluorenwuView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<XunluorenwuVO> selectListVO(Wrapper<XunluorenwuEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public XunluorenwuVO selectVO(Wrapper<XunluorenwuEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<XunluorenwuView> selectListView(Wrapper<XunluorenwuEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public XunluorenwuView selectView(Wrapper<XunluorenwuEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
