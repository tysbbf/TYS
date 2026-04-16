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


import com.dao.WenwuxiufuDao;
import com.entity.WenwuxiufuEntity;
import com.service.WenwuxiufuService;
import com.entity.vo.WenwuxiufuVO;
import com.entity.view.WenwuxiufuView;

@Service("wenwuxiufuService")
public class WenwuxiufuServiceImpl extends ServiceImpl<WenwuxiufuDao, WenwuxiufuEntity> implements WenwuxiufuService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<WenwuxiufuEntity> page = this.selectPage(
                new Query<WenwuxiufuEntity>(params).getPage(),
                new EntityWrapper<WenwuxiufuEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<WenwuxiufuEntity> wrapper) {
		  Page<WenwuxiufuView> page =new Query<WenwuxiufuView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<WenwuxiufuVO> selectListVO(Wrapper<WenwuxiufuEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public WenwuxiufuVO selectVO(Wrapper<WenwuxiufuEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<WenwuxiufuView> selectListView(Wrapper<WenwuxiufuEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public WenwuxiufuView selectView(Wrapper<WenwuxiufuEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
