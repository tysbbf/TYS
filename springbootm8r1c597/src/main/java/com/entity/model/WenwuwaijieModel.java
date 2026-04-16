package com.entity.model;

import com.entity.WenwuwaijieEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 文物外借
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2024-04-24 11:08:13
 */
public class WenwuwaijieModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 文物名称
	 */
	
	private String wenwumingcheng;
		
	/**
	 * 文物分类
	 */
	
	private String wenwufenlei;
		
	/**
	 * 朝代
	 */
	
	private String chaodai;
		
	/**
	 * 外借人
	 */
	
	private String waijieren;
		
	/**
	 * 外借时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date waijieshijian;
		
	/**
	 * 归还时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date guihaishijian;
		
	/**
	 * 外借地址
	 */
	
	private String waijiedizhi;
		
	/**
	 * 外借说明
	 */
	
	private String waijieshuoming;
				
	
	/**
	 * 设置：文物名称
	 */
	 
	public void setWenwumingcheng(String wenwumingcheng) {
		this.wenwumingcheng = wenwumingcheng;
	}
	
	/**
	 * 获取：文物名称
	 */
	public String getWenwumingcheng() {
		return wenwumingcheng;
	}
				
	
	/**
	 * 设置：文物分类
	 */
	 
	public void setWenwufenlei(String wenwufenlei) {
		this.wenwufenlei = wenwufenlei;
	}
	
	/**
	 * 获取：文物分类
	 */
	public String getWenwufenlei() {
		return wenwufenlei;
	}
				
	
	/**
	 * 设置：朝代
	 */
	 
	public void setChaodai(String chaodai) {
		this.chaodai = chaodai;
	}
	
	/**
	 * 获取：朝代
	 */
	public String getChaodai() {
		return chaodai;
	}
				
	
	/**
	 * 设置：外借人
	 */
	 
	public void setWaijieren(String waijieren) {
		this.waijieren = waijieren;
	}
	
	/**
	 * 获取：外借人
	 */
	public String getWaijieren() {
		return waijieren;
	}
				
	
	/**
	 * 设置：外借时间
	 */
	 
	public void setWaijieshijian(Date waijieshijian) {
		this.waijieshijian = waijieshijian;
	}
	
	/**
	 * 获取：外借时间
	 */
	public Date getWaijieshijian() {
		return waijieshijian;
	}
				
	
	/**
	 * 设置：归还时间
	 */
	 
	public void setGuihaishijian(Date guihaishijian) {
		this.guihaishijian = guihaishijian;
	}
	
	/**
	 * 获取：归还时间
	 */
	public Date getGuihaishijian() {
		return guihaishijian;
	}
				
	
	/**
	 * 设置：外借地址
	 */
	 
	public void setWaijiedizhi(String waijiedizhi) {
		this.waijiedizhi = waijiedizhi;
	}
	
	/**
	 * 获取：外借地址
	 */
	public String getWaijiedizhi() {
		return waijiedizhi;
	}
				
	
	/**
	 * 设置：外借说明
	 */
	 
	public void setWaijieshuoming(String waijieshuoming) {
		this.waijieshuoming = waijieshuoming;
	}
	
	/**
	 * 获取：外借说明
	 */
	public String getWaijieshuoming() {
		return waijieshuoming;
	}
			
}
