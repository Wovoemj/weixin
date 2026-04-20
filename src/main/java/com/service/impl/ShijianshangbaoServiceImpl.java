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


import com.dao.ShijianshangbaoDao;
import com.entity.ShijianshangbaoEntity;
import com.service.ShijianshangbaoService;
import com.entity.vo.ShijianshangbaoVO;
import com.entity.view.ShijianshangbaoView;

@Service("shijianshangbaoService")
public class ShijianshangbaoServiceImpl extends ServiceImpl<ShijianshangbaoDao, ShijianshangbaoEntity> implements ShijianshangbaoService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ShijianshangbaoEntity> page = this.selectPage(
                new Query<ShijianshangbaoEntity>(params).getPage(),
                new EntityWrapper<ShijianshangbaoEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ShijianshangbaoEntity> wrapper) {
		  Page<ShijianshangbaoView> page =new Query<ShijianshangbaoView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<ShijianshangbaoVO> selectListVO(Wrapper<ShijianshangbaoEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ShijianshangbaoVO selectVO(Wrapper<ShijianshangbaoEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ShijianshangbaoView> selectListView(Wrapper<ShijianshangbaoEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ShijianshangbaoView selectView(Wrapper<ShijianshangbaoEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<ShijianshangbaoEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<ShijianshangbaoEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<ShijianshangbaoEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
