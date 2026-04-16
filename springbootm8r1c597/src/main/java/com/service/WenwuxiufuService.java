package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.WenwuxiufuEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.WenwuxiufuVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.WenwuxiufuView;


/**
 * 文物修复
 *
 * @author 
 * @email 
 * @date 2024-04-24 11:08:13
 */
public interface WenwuxiufuService extends IService<WenwuxiufuEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<WenwuxiufuVO> selectListVO(Wrapper<WenwuxiufuEntity> wrapper);
   	
   	WenwuxiufuVO selectVO(@Param("ew") Wrapper<WenwuxiufuEntity> wrapper);
   	
   	List<WenwuxiufuView> selectListView(Wrapper<WenwuxiufuEntity> wrapper);
   	
   	WenwuxiufuView selectView(@Param("ew") Wrapper<WenwuxiufuEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<WenwuxiufuEntity> wrapper);

   	

}

