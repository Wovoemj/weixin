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


import com.dao.ShijianjiluDao;
import com.entity.ShijianjiluEntity;
import com.service.ShijianjiluService;
import com.entity.vo.ShijianjiluVO;
import com.entity.view.ShijianjiluView;

@Service("shijianjiluService")
public class ShijianjiluServiceImpl extends ServiceImpl<ShijianjiluDao, ShijianjiluEntity> implements ShijianjiluService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ShijianjiluEntity> page = this.selectPage(
                new Query<ShijianjiluEntity>(params).getPage(),
                new EntityWrapper<ShijianjiluEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ShijianjiluEntity> wrapper) {
		  Page<ShijianjiluView> page =new Query<ShijianjiluView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<ShijianjiluVO> selectListVO(Wrapper<ShijianjiluEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ShijianjiluVO selectVO(Wrapper<ShijianjiluEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ShijianjiluView> selectListView(Wrapper<ShijianjiluEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ShijianjiluView selectView(Wrapper<ShijianjiluEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<ShijianjiluEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<ShijianjiluEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<ShijianjiluEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
