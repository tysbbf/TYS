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

import com.entity.WenwuwaijieEntity;
import com.entity.view.WenwuwaijieView;

import com.service.WenwuwaijieService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 文物外借
 * 后端接口
 * @author 
 * @email 
 * @date 2024-04-24 11:08:13
 */
@RestController
@RequestMapping("/wenwuwaijie")
public class WenwuwaijieController {
    @Autowired
    private WenwuwaijieService wenwuwaijieService;




    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,WenwuwaijieEntity wenwuwaijie,
		HttpServletRequest request){
        EntityWrapper<WenwuwaijieEntity> ew = new EntityWrapper<WenwuwaijieEntity>();

		PageUtils page = wenwuwaijieService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, wenwuwaijie), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,WenwuwaijieEntity wenwuwaijie, 
		HttpServletRequest request){
        EntityWrapper<WenwuwaijieEntity> ew = new EntityWrapper<WenwuwaijieEntity>();

		PageUtils page = wenwuwaijieService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, wenwuwaijie), params), params));
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( WenwuwaijieEntity wenwuwaijie){
       	EntityWrapper<WenwuwaijieEntity> ew = new EntityWrapper<WenwuwaijieEntity>();
      	ew.allEq(MPUtil.allEQMapPre( wenwuwaijie, "wenwuwaijie")); 
        return R.ok().put("data", wenwuwaijieService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(WenwuwaijieEntity wenwuwaijie){
        EntityWrapper< WenwuwaijieEntity> ew = new EntityWrapper< WenwuwaijieEntity>();
 		ew.allEq(MPUtil.allEQMapPre( wenwuwaijie, "wenwuwaijie")); 
		WenwuwaijieView wenwuwaijieView =  wenwuwaijieService.selectView(ew);
		return R.ok("查询文物外借成功").put("data", wenwuwaijieView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        WenwuwaijieEntity wenwuwaijie = wenwuwaijieService.selectById(id);
        return R.ok().put("data", wenwuwaijie);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        WenwuwaijieEntity wenwuwaijie = wenwuwaijieService.selectById(id);
        return R.ok().put("data", wenwuwaijie);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody WenwuwaijieEntity wenwuwaijie, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(wenwuwaijie);
        wenwuwaijieService.insert(wenwuwaijie);
        return R.ok();
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody WenwuwaijieEntity wenwuwaijie, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(wenwuwaijie);
        wenwuwaijieService.insert(wenwuwaijie);
        return R.ok();
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody WenwuwaijieEntity wenwuwaijie, HttpServletRequest request){
        //ValidatorUtils.validateEntity(wenwuwaijie);
        wenwuwaijieService.updateById(wenwuwaijie);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        wenwuwaijieService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	










}
