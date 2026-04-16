package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.ChaodaiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.ChaodaiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.ChaodaiView;


/**
 * 朝代
 *
 * @author 
 * @email 
 * @date 2024-04-24 11:08:12
 */
public interface ChaodaiService extends IService<ChaodaiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ChaodaiVO> selectListVO(Wrapper<ChaodaiEntity> wrapper);
   	
   	ChaodaiVO selectVO(@Param("ew") Wrapper<ChaodaiEntity> wrapper);
   	
   	List<ChaodaiView> selectListView(Wrapper<ChaodaiEntity> wrapper);
   	
   	ChaodaiView selectView(@Param("ew") Wrapper<ChaodaiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ChaodaiEntity> wrapper);

   	

}

