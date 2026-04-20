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


import com.dao.XunchadakaDao;
import com.entity.XunchadakaEntity;
import com.service.XunchadakaService;
import com.entity.vo.XunchadakaVO;
import com.entity.view.XunchadakaView;

@Service("xunchadakaService")
public class XunchadakaServiceImpl extends ServiceImpl<XunchadakaDao, XunchadakaEntity> implements XunchadakaService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<XunchadakaEntity> page = this.selectPage(
                new Query<XunchadakaEntity>(params).getPage(),
                new EntityWrapper<XunchadakaEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<XunchadakaEntity> wrapper) {
		  Page<XunchadakaView> page =new Query<XunchadakaView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<XunchadakaVO> selectListVO(Wrapper<XunchadakaEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public XunchadakaVO selectVO(Wrapper<XunchadakaEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<XunchadakaView> selectListView(Wrapper<XunchadakaEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public XunchadakaView selectView(Wrapper<XunchadakaEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
