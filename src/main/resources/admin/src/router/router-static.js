	import Vue from 'vue';
//配置路由
	import VueRouter from 'vue-router'
	Vue.use(VueRouter);
//1.创建组件
	import Index from '@/views/index'
	import Home from '@/views/home'
	import Login from '@/views/login'
	import NotFound from '@/views/404'
	import UpdatePassword from '@/views/update-password'
	import pay from '@/views/pay'
	import register from '@/views/register'
	import center from '@/views/center'
	import xuesheng from '@/views/modules/xuesheng/list'
	import anbaorenyuan from '@/views/modules/anbaorenyuan/list'
	import zhishileixing from '@/views/modules/zhishileixing/list'
	import anquanzhishi from '@/views/modules/anquanzhishi/list'
	import zhishixuexi from '@/views/modules/zhishixuexi/list'
	import shijianleixing from '@/views/modules/shijianleixing/list'
	import urgenthelp from '@/views/modules/urgenthelp/list'
	import shijianshangbao from '@/views/modules/shijianshangbao/list'
	import shijianfenpei from '@/views/modules/shijianfenpei/list'
	import shijianjilu from '@/views/modules/shijianjilu/list'
	import xunluorenwu from '@/views/modules/xunluorenwu/list'
	import renwuwancheng from '@/views/modules/renwuwancheng/list'
	import shebeileixing from '@/views/modules/shebeileixing/list'
	import jiankongshebei from '@/views/modules/jiankongshebei/list'
	import shebeixunjian from '@/views/modules/shebeixunjian/list'
	import xuncharenwu from '@/views/modules/xuncharenwu/list'
	import xunchadaka from '@/views/modules/xunchadaka/list'
	import tousuyujianyi from '@/views/modules/tousuyujianyi/list'
	import news from '@/views/modules/news/list'
	import chatmessage from '@/views/modules/chatmessage/list'
	import friend from '@/views/modules/friend/list'
	import syslog from '@/views/modules/syslog/list'
	import popupremind from '@/views/modules/popupremind/list'
	import systemintro from '@/views/modules/systemintro/list'
	import smsregistercode from '@/views/modules/smsregistercode/list'
	import users from '@/views/modules/users/list'
import config from '@/views/modules/config/list'

//2.配置路由   注意：名字
export const routes = [{
	path: '/',
	name: '系统首页',
	component: Index,
	children: [{
		// 这里不设置值，是把main作为默认页面
		path: '/',
		name: '系统首页',
		component: Home,
		meta: {icon:'', title:'center', affix: true}
	}, {
		path: '/updatePassword',
		name: '修改密码',
		component: UpdatePassword,
		meta: {icon:'', title:'updatePassword'}
	}, {
		path: '/pay',
		name: '支付',
		component: pay,
		meta: {icon:'', title:'pay'}
	}, {
		path: '/center',
		name: '个人信息',
		component: center,
		meta: {icon:'', title:'center'}
	}
	,{
		path: '/xuesheng',
		name: '学生',
		component: xuesheng
	}
	,{
		path: '/xueshengstat',
		name: '学生统计',
		component: xuesheng
	}
	,{
		path: '/anbaorenyuan',
		name: '安保人员',
		component: anbaorenyuan
	}
	,{
		path: '/zhishileixing',
		name: '知识类型',
		component: zhishileixing
	}
	,{
		path: '/anquanzhishi',
		name: '安全知识',
		component: anquanzhishi
	}
	,{
		path: '/anquanzhishistat',
		name: '安全知识统计',
		component: anquanzhishi
	}
	,{
		path: '/zhishixuexi',
		name: '知识学习',
		component: zhishixuexi
	}
	,{
		path: '/shijianleixing',
		name: '事件类型',
		component: shijianleixing
	}
	,{
		path: '/urgenthelp',
		name: '紧急救助',
		component: urgenthelp
	}
	,{
		path: '/shijianshangbao',
		name: '事件上报',
		component: shijianshangbao
	}
	,{
		path: '/shijianshangbaostat',
		name: '事件上报统计',
		component: shijianshangbao
	}
	,{
		path: '/shijianfenpei',
		name: '事件分配',
		component: shijianfenpei
	}
	,{
		path: '/shijianjilu',
		name: '事件记录',
		component: shijianjilu
	}
	,{
		path: '/shijianjilustat',
		name: '事件记录统计',
		component: shijianjilu
	}
	,{
		path: '/xunluorenwu',
		name: '巡逻任务',
		component: xunluorenwu
	}
	,{
		path: '/renwuwancheng',
		name: '任务完成',
		component: renwuwancheng
	}
	,{
		path: '/shebeileixing',
		name: '设备类型',
		component: shebeileixing
	}
	,{
		path: '/jiankongshebei',
		name: '监控设备',
		component: jiankongshebei
	}
	,{
		path: '/shebeixunjian',
		name: '设备巡检',
		component: shebeixunjian
	}
	,{
		path: '/shebeixunjianstat',
		name: '设备巡检统计',
		component: shebeixunjian
	}
	,{
		path: '/xuncharenwu',
		name: '巡查任务',
		component: xuncharenwu
	}
	,{
		path: '/xunchadaka',
		name: '巡查打卡',
		component: xunchadaka
	}
	,{
		path: '/tousuyujianyi',
		name: '投诉与建议',
		component: tousuyujianyi
	}
	,{
		path: '/news',
		name: '安全公告',
		component: news
	}
	,{
		path: '/chatmessage',
		name: '消息表',
		component: chatmessage
	}
	,{
		path: '/friend',
		name: '好友表',
		component: friend
	}
	,{
		path: '/syslog',
		name: '系统日志',
		component: syslog
	}
	,{
		path: '/popupremind',
		name: '弹窗提醒',
		component: popupremind
	}
	,{
		path: '/systemintro',
		name: '系统简介',
		component: systemintro
	}
	,{
		path: '/smsregistercode',
		name: '短信验证码',
		component: smsregistercode
	}
	,{
		path: '/users',
		name: '管理员',
		component: users
	}
	,{
		path: '/config/:type',
		name: '配置管理',
		component: config
	}
	]
	},
	{
		path: '/login',
		name: 'login',
		component: Login,
		meta: {icon:'', title:'login'}
	},
	{
		path: '/register',
		name: 'register',
		component: register,
		meta: {icon:'', title:'register'}
	},
	{
		path: '*',
		component: NotFound
	}
]
//3.实例化VueRouter  注意：名字
const router = new VueRouter({
	mode: 'hash',
	/*hash模式改为history*/
	routes // （缩写）相当于 routes: routes
})
const originalPush = VueRouter.prototype.push
//修改原型对象中的push方法
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}
export default router;
