package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Map;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletRequest;

import com.utils.ValidatorUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;

import com.entity.DiscusswenwuxinxiEntity;
import com.entity.view.DiscusswenwuxinxiView;

import com.service.DiscusswenwuxinxiService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 文物信息评论表
 * 后端接口
 * @author 
 * @email 
 * @date 2024-04-24 11:08:13
 */
@RestController
@RequestMapping("/discusswenwuxinxi")
public class DiscusswenwuxinxiController {
    @Autowired
    private DiscusswenwuxinxiService discusswenwuxinxiService;




    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,DiscusswenwuxinxiEntity discusswenwuxinxi,
		HttpServletRequest request){
        EntityWrapper<DiscusswenwuxinxiEntity> ew = new EntityWrapper<DiscusswenwuxinxiEntity>();

		PageUtils page = discusswenwuxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discusswenwuxinxi), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,DiscusswenwuxinxiEntity discusswenwuxinxi, 
		HttpServletRequest request){
        EntityWrapper<DiscusswenwuxinxiEntity> ew = new EntityWrapper<DiscusswenwuxinxiEntity>();

		PageUtils page = discusswenwuxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discusswenwuxinxi), params), params));
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( DiscusswenwuxinxiEntity discusswenwuxinxi){
       	EntityWrapper<DiscusswenwuxinxiEntity> ew = new EntityWrapper<DiscusswenwuxinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( discusswenwuxinxi, "discusswenwuxinxi")); 
        return R.ok().put("data", discusswenwuxinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DiscusswenwuxinxiEntity discusswenwuxinxi){
        EntityWrapper< DiscusswenwuxinxiEntity> ew = new EntityWrapper< DiscusswenwuxinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( discusswenwuxinxi, "discusswenwuxinxi")); 
		DiscusswenwuxinxiView discusswenwuxinxiView =  discusswenwuxinxiService.selectView(ew);
		return R.ok("查询文物信息评论表成功").put("data", discusswenwuxinxiView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        DiscusswenwuxinxiEntity discusswenwuxinxi = discusswenwuxinxiService.selectById(id);
        return R.ok().put("data", discusswenwuxinxi);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        DiscusswenwuxinxiEntity discusswenwuxinxi = discusswenwuxinxiService.selectById(id);
        return R.ok().put("data", discusswenwuxinxi);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody DiscusswenwuxinxiEntity discusswenwuxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(discusswenwuxinxi);
        discusswenwuxinxiService.insert(discusswenwuxinxi);
        return R.ok();
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody DiscusswenwuxinxiEntity discusswenwuxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(discusswenwuxinxi);
        discusswenwuxinxiService.insert(discusswenwuxinxi);
        return R.ok();
    }



     /**
     * 获取用户密保
     */
    @RequestMapping("/security")
    @IgnoreAuth
    public R security(@RequestParam String username){
        DiscusswenwuxinxiEntity discusswenwuxinxi = discusswenwuxinxiService.selectOne(new EntityWrapper<DiscusswenwuxinxiEntity>().eq("", username));
        return R.ok().put("data", discusswenwuxinxi);
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @IgnoreAuth
    public R update(@RequestBody DiscusswenwuxinxiEntity discusswenwuxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discusswenwuxinxi);
        discusswenwuxinxiService.updateById(discusswenwuxinxi);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        discusswenwuxinxiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	
	/**
     * 前台智能排序
     */
	@IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params,DiscusswenwuxinxiEntity discusswenwuxinxi, HttpServletRequest request,String pre){
        EntityWrapper<DiscusswenwuxinxiEntity> ew = new EntityWrapper<DiscusswenwuxinxiEntity>();
        Map<String, Object> newMap = new HashMap<String, Object>();
        Map<String, Object> param = new HashMap<String, Object>();
		Iterator<Map.Entry<String, Object>> it = param.entrySet().iterator();
		while (it.hasNext()) {
			Map.Entry<String, Object> entry = it.next();
			String key = entry.getKey();
			String newKey = entry.getKey();
			if (pre.endsWith(".")) {
				newMap.put(pre + newKey, entry.getValue());
			} else if (StringUtils.isEmpty(pre)) {
				newMap.put(newKey, entry.getValue());
			} else {
				newMap.put(pre + "." + newKey, entry.getValue());
			}
		}
		params.put("sort", "clicktime");
        params.put("order", "desc");
		PageUtils page = discusswenwuxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discusswenwuxinxi), params), params));
        return R.ok().put("data", page);
    }










}
