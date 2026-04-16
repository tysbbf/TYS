import VueRouter from 'vue-router'

//引入组件
import Index from '../pages'
import Home from '../pages/home/home'
import Login from '../pages/login/login'
import Register from '../pages/register/register'
import Center from '../pages/center/center'
import Messages from '../pages/messages/list'
import Forum from '../pages/forum/list'
import ForumAdd from '../pages/forum/add'
import ForumDetail from '../pages/forum/detail'
import MyForumList from '../pages/forum/myForumList'
import Storeup from '../pages/storeup/list'
import News from '../pages/news/news-list'
import NewsDetail from '../pages/news/news-detail'
import payList from '../pages/pay'

import yonghuList from '../pages/yonghu/list'
import yonghuDetail from '../pages/yonghu/detail'
import yonghuAdd from '../pages/yonghu/add'
import chaodaiList from '../pages/chaodai/list'
import chaodaiDetail from '../pages/chaodai/detail'
import chaodaiAdd from '../pages/chaodai/add'
import wenwufenleiList from '../pages/wenwufenlei/list'
import wenwufenleiDetail from '../pages/wenwufenlei/detail'
import wenwufenleiAdd from '../pages/wenwufenlei/add'
import wenwuxinxiList from '../pages/wenwuxinxi/list'
import wenwuxinxiDetail from '../pages/wenwuxinxi/detail'
import wenwuxinxiAdd from '../pages/wenwuxinxi/add'
import wenwuwaijieList from '../pages/wenwuwaijie/list'
import wenwuwaijieDetail from '../pages/wenwuwaijie/detail'
import wenwuwaijieAdd from '../pages/wenwuwaijie/add'
import wenwuxiufuList from '../pages/wenwuxiufu/list'
import wenwuxiufuDetail from '../pages/wenwuxiufu/detail'
import wenwuxiufuAdd from '../pages/wenwuxiufu/add'
import newstypeList from '../pages/newstype/list'
import newstypeDetail from '../pages/newstype/detail'
import newstypeAdd from '../pages/newstype/add'
import aboutusList from '../pages/aboutus/list'
import aboutusDetail from '../pages/aboutus/detail'
import aboutusAdd from '../pages/aboutus/add'
import discusswenwuxinxiList from '../pages/discusswenwuxinxi/list'
import discusswenwuxinxiDetail from '../pages/discusswenwuxinxi/detail'
import discusswenwuxinxiAdd from '../pages/discusswenwuxinxi/add'

const originalPush = VueRouter.prototype.push
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}

//配置路由
export default new VueRouter({
	routes:[
		{
      path: '/',
      redirect: '/index/home'
    },
		{
			path: '/index',
			component: Index,
			children:[
				{
					path: 'home',
					component: Home
				},
				{
					path: 'center',
					component: Center,
				},
				{
					path: 'pay',
					component: payList,
				},
				{
					path: 'messages',
					component: Messages
				},
				{
					path: 'forum',
					component: Forum
				},
				{
					path: 'forumAdd',
					component: ForumAdd
				},
				{
					path: 'forumDetail',
					component: ForumDetail
				},
				{
					path: 'myForumList',
					component: MyForumList
				},
				{
					path: 'storeup',
					component: Storeup
				},
				{
					path: 'news',
					component: News
				},
				{
					path: 'newsDetail',
					component: NewsDetail
				},
				{
					path: 'yonghu',
					component: yonghuList
				},
				{
					path: 'yonghuDetail',
					component: yonghuDetail
				},
				{
					path: 'yonghuAdd',
					component: yonghuAdd
				},
				{
					path: 'chaodai',
					component: chaodaiList
				},
				{
					path: 'chaodaiDetail',
					component: chaodaiDetail
				},
				{
					path: 'chaodaiAdd',
					component: chaodaiAdd
				},
				{
					path: 'wenwufenlei',
					component: wenwufenleiList
				},
				{
					path: 'wenwufenleiDetail',
					component: wenwufenleiDetail
				},
				{
					path: 'wenwufenleiAdd',
					component: wenwufenleiAdd
				},
				{
					path: 'wenwuxinxi',
					component: wenwuxinxiList
				},
				{
					path: 'wenwuxinxiDetail',
					component: wenwuxinxiDetail
				},
				{
					path: 'wenwuxinxiAdd',
					component: wenwuxinxiAdd
				},
				{
					path: 'wenwuwaijie',
					component: wenwuwaijieList
				},
				{
					path: 'wenwuwaijieDetail',
					component: wenwuwaijieDetail
				},
				{
					path: 'wenwuwaijieAdd',
					component: wenwuwaijieAdd
				},
				{
					path: 'wenwuxiufu',
					component: wenwuxiufuList
				},
				{
					path: 'wenwuxiufuDetail',
					component: wenwuxiufuDetail
				},
				{
					path: 'wenwuxiufuAdd',
					component: wenwuxiufuAdd
				},
				{
					path: 'newstype',
					component: newstypeList
				},
				{
					path: 'newstypeDetail',
					component: newstypeDetail
				},
				{
					path: 'newstypeAdd',
					component: newstypeAdd
				},
				{
					path: 'aboutus',
					component: aboutusList
				},
				{
					path: 'aboutusDetail',
					component: aboutusDetail
				},
				{
					path: 'aboutusAdd',
					component: aboutusAdd
				},
				{
					path: 'discusswenwuxinxi',
					component: discusswenwuxinxiList
				},
				{
					path: 'discusswenwuxinxiDetail',
					component: discusswenwuxinxiDetail
				},
				{
					path: 'discusswenwuxinxiAdd',
					component: discusswenwuxinxiAdd
				},
			]
		},
		{
			path: '/login',
			component: Login
		},
		{
			path: '/register',
			component: Register
		},
	]
})
