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


import com.dao.ShebeixunjianDao;
import com.entity.ShebeixunjianEntity;
import com.service.ShebeixunjianService;
import com.entity.vo.ShebeixunjianVO;
import com.entity.view.ShebeixunjianView;

@Service("shebeixunjianService")
public class ShebeixunjianServiceImpl extends ServiceImpl<ShebeixunjianDao, ShebeixunjianEntity> implements ShebeixunjianService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ShebeixunjianEntity> page = this.selectPage(
                new Query<ShebeixunjianEntity>(params).getPage(),
                new EntityWrapper<ShebeixunjianEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ShebeixunjianEntity> wrapper) {
		  Page<ShebeixunjianView> page =new Query<ShebeixunjianView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<ShebeixunjianVO> selectListVO(Wrapper<ShebeixunjianEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ShebeixunjianVO selectVO(Wrapper<ShebeixunjianEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ShebeixunjianView> selectListView(Wrapper<ShebeixunjianEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ShebeixunjianView selectView(Wrapper<ShebeixunjianEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<ShebeixunjianEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<ShebeixunjianEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<ShebeixunjianEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
