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


import com.dao.UrgenthelpDao;
import com.entity.UrgenthelpEntity;
import com.service.UrgenthelpService;
import com.entity.vo.UrgenthelpVO;
import com.entity.view.UrgenthelpView;

@Service("urgenthelpService")
public class UrgenthelpServiceImpl extends ServiceImpl<UrgenthelpDao, UrgenthelpEntity> implements UrgenthelpService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<UrgenthelpEntity> page = this.selectPage(
                new Query<UrgenthelpEntity>(params).getPage(),
                new EntityWrapper<UrgenthelpEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<UrgenthelpEntity> wrapper) {
		  Page<UrgenthelpView> page =new Query<UrgenthelpView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<UrgenthelpVO> selectListVO(Wrapper<UrgenthelpEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public UrgenthelpVO selectVO(Wrapper<UrgenthelpEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<UrgenthelpView> selectListView(Wrapper<UrgenthelpEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public UrgenthelpView selectView(Wrapper<UrgenthelpEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
