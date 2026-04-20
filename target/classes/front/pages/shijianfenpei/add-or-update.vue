  

<template>
<view class="content">
	<view :style='{"width":"100%","padding":"24rpx","position":"relative","background":"#fff","height":"100%"}' v-if="showType==1">
		<form :style='{"width":"100%","padding":"48rpx 0 48rpx","background":"none","display":"block","height":"auto"}' class="app-update-pv">






















			<view :style='{"padding":"4rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="">
				<view :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#666","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx","fontWeight":"500"}' class="title">事件名称</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"30rpx","height":"80rpx"}' :disabled="ro.shijianmingcheng" v-model="ruleForm.shijianmingcheng" placeholder="事件名称"  type="text"></input>
			</view>
			<view :style='{"padding":"4rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="">
				<view :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#666","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx","fontWeight":"500"}' class="title">事件类型</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"30rpx","height":"80rpx"}' :disabled="ro.shijianleixing" v-model="ruleForm.shijianleixing" placeholder="事件类型"  type="text"></input>
			</view>
			<view :style='{"padding":"4rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="" @tap="xianchangtupianTap">
				<view :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#666","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx","fontWeight":"500"}' class="title">现场图片</view>
				<image :style='{"width":"80rpx","borderRadius":"100%","objectFit":"cover","display":"block","height":"80rpx"}' class="avator" v-if="ruleForm.xianchangtupian" :src="baseUrl+ruleForm.xianchangtupian.split(',')[0]" mode="aspectFill"></image>
				<image :style='{"width":"80rpx","borderRadius":"100%","objectFit":"cover","display":"block","height":"80rpx"}' class="avator" v-else src="../../static/gen/upload.png" mode="aspectFill"></image>
			</view>
			<view :style='{"padding":"4rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="">
				<view :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#666","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx","fontWeight":"500"}' class="title">上报时间</view>
				<input :disabled="ro.shangbaoshijian" :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"30rpx","height":"80rpx"}' v-model="ruleForm.shangbaoshijian" placeholder="上报时间" @tap="toggleTab('shangbaoshijian')"></input>
			</view>
			<view :style='{"padding":"4rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class=" select">
				<view :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#666","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx","fontWeight":"500"}' class="title">处理状态</view>
				<picker :disabled="ro.chulizhuangtai" :style='{"width":"100%","flex":"1","height":"auto"}' @change="chulizhuangtaiChange" :value="chulizhuangtaiIndex" :range="chulizhuangtaiOptions">
					<view :style='{"width":"100%","lineHeight":"80rpx","fontSize":"30rpx","color":"#174add"}' class="uni-input">{{ruleForm.chulizhuangtai?ruleForm.chulizhuangtai:"请选择处理状态"}}</view>
				</picker>
			</view>
			<view :style='{"padding":"4rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="">
				<view :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#666","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx","fontWeight":"500"}' class="title">分配时间</view>
				<input :disabled="ro.fenpeishijian" :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"30rpx","height":"80rpx"}' v-model="ruleForm.fenpeishijian" placeholder="分配时间" @tap="toggleTab('fenpeishijian')"></input>
			</view>
			<view :style='{"padding":"4rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="">
				<view :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#666","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx","fontWeight":"500"}' class="title">学生学号</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"30rpx","height":"80rpx"}' :disabled="ro.xueshengxuehao" v-model="ruleForm.xueshengxuehao" placeholder="学生学号"  type="text"></input>
			</view>
			<view :style='{"padding":"4rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="">
				<view :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#666","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx","fontWeight":"500"}' class="title">学生姓名</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"30rpx","height":"80rpx"}' :disabled="ro.xueshengxingming" v-model="ruleForm.xueshengxingming" placeholder="学生姓名"  type="text"></input>
			</view>
			<view :style='{"padding":"4rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class=" select">
				<view :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#666","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx","fontWeight":"500"}' class="title">安保账号</view>
				<picker :disabled="ro.anbaozhanghao" :style='{"width":"100%","flex":"1","height":"auto"}' @change="anbaozhanghaoChange" :value="anbaozhanghaoIndex" :range="anbaozhanghaoOptions">
					<view :style='{"width":"100%","lineHeight":"80rpx","fontSize":"30rpx","color":"#174add"}' class="uni-input">{{anbaozhanghaoOptions[anbaozhanghaoIndex]}}</view>
				</picker>
			</view>
			<view :style='{"padding":"4rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="">
				<view :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#666","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx","fontWeight":"500"}' class="title">安保姓名</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"30rpx","height":"80rpx"}' disabled v-model.number="ruleForm.anbaoxingming" placeholder="安保姓名"  type="text"></input>
			</view>
           
			<view :style='{"padding":"10rpx 20rpx","margin":"0","borderColor":"#1ccb96","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","width":"100%","borderStyle":"solid","height":"auto"}' class="">
				<view :style='{"width":"100%","lineHeight":"80rpx","fontSize":"30rpx","color":"#666","fontWeight":"500"}' class="title">事件描述</view>
				<xia-editor ref="shijianmiaoshu" :style='{"minHeight":"300rpx","border":"0px solid #efefef","width":"100%","fontSize":"30rpx","height":"auto"}' v-model="ruleForm.shijianmiaoshu" placeholder="事件描述" @editorChange="shijianmiaoshuChange"></xia-editor>
			</view>
			
			<view :style='{"width":"100%","margin":"40rpx 0","flexDirection":"column","justifyContent":"center","display":"flex","height":"auto"}' class="btn" >
				<button :style='{"border":"0","padding":"0","margin":"0 0 40rpx 0","color":"rgb(255, 255, 255)","borderRadius":"16rpx","background":"#333333","width":"100%","lineHeight":"96rpx","fontSize":"30rpx","height":"96rpx"}' @tap="onSubmitTap(null)" class="bg-red">提交</button>
			</view>
		</form>
		<w-picker  mode="date" step="1" :current="false" :hasSecond="false" @confirm="shangbaoshijianConfirm" ref="shangbaoshijian" themeColor="#333333"></w-picker>
		<w-picker  mode="date" step="1" :current="false" :hasSecond="false" @confirm="fenpeishijianConfirm" ref="fenpeishijian" themeColor="#333333"></w-picker>
	</view>
</view>
</template>

<script>
	import wPicker from "@/components/w-picker/w-picker.vue";
	import xiaEditor from '@/components/xia-editor/xia-editor';
	import multipleSelect from "@/components/momo-multipleSelect/momo-multipleSelect";
	export default {
		data() {
			return {
				cross:'',
				ruleForm: {
				shijianmingcheng: '',
				shijianleixing: '',
				xianchangtupian: '',
				shijianmiaoshu: '',
				shangbaoshijian: '',
				chulizhuangtai: '待处理' ,
				fenpeishijian: '',
				xueshengxuehao: '',
				xueshengxingming: '',
				anbaozhanghao: '',
				anbaoxingming: '',
				},
				chulizhuangtaiOptions: [],
				chulizhuangtaiIndex: 0,
				anbaozhanghaoOptions: [],
				anbaozhanghaoIndex: 0,
				// 登录用户信息
				user: {},
				ro:{
				   shijianmingcheng : false,
				   shijianleixing : false,
				   xianchangtupian : false,
				   shijianmiaoshu : false,
				   shangbaoshijian : false,
				   chulizhuangtai : false,
				   fenpeishijian : false,
				   xueshengxuehao : false,
				   xueshengxingming : false,
				   anbaozhanghao : false,
				   anbaoxingming : false,
				},
				virtualPay: false,
				showType: 1,
			}
		},
		components: {
			wPicker,
			xiaEditor,
			multipleSelect,
		},
		computed: {
			baseUrl() {
				return this.$base.url;
			},
			sessionForm() {
				return uni.getStorageSync("appUserid")?JSON.parse(uni.getStorageSync('userSession')):{}
			},



		},
		async onLoad(options) {
			if(options.virtualPay){
				this.virtualPay = true
			}
			this.ruleForm.fenpeishijian = this.$utils.getCurDate();
			let table = uni.getStorageSync("nowTable");
			// 获取用户信息
			let res = await this.$api.session(table);
			this.user = res.data;
			
			// ss读取

			// 跨表
			this.cross = options.cross;
			if(options.cross){
				var obj = uni.getStorageSync('crossObj');
				for (var o in obj){
					if(o=='shijianmingcheng'){
						this.ruleForm.shijianmingcheng = obj[o];
						this.ro.shijianmingcheng = true;
						continue;
					}
					if(o=='shijianleixing'){
						this.ruleForm.shijianleixing = obj[o];
						this.ro.shijianleixing = true;
						continue;
					}
					if(o=='xianchangtupian'){
						this.ruleForm.xianchangtupian = obj[o].split(",")[0];
						this.ro.xianchangtupian = true;
						continue;
					}
					if(o=='shijianmiaoshu'){
						this.ruleForm.shijianmiaoshu = obj[o];
						this.ro.shijianmiaoshu = true;
						continue;
					}
					if(o=='shangbaoshijian'){
						this.ruleForm.shangbaoshijian = obj[o];
						this.ro.shangbaoshijian = true;
						continue;
					}
					if(o=='chulizhuangtai'){
						this.ruleForm.chulizhuangtai = obj[o];
						for(let x in this.chulizhuangtaiOptions) {
							if(this.chulizhuangtaiOptions[x] == this.ruleForm.chulizhuangtai) {
								this.chulizhuangtaiIndex = Number(x)
							}
						}
						this.ro.chulizhuangtai = true;
						continue;
					}
					if(o=='fenpeishijian'){
						this.ruleForm.fenpeishijian = obj[o];
						this.ro.fenpeishijian = true;
						continue;
					}
					if(o=='xueshengxuehao'){
						this.ruleForm.xueshengxuehao = obj[o];
						this.ro.xueshengxuehao = true;
						continue;
					}
					if(o=='xueshengxingming'){
						this.ruleForm.xueshengxingming = obj[o];
						this.ro.xueshengxingming = true;
						continue;
					}
					if(o=='anbaozhanghao'){
						this.ruleForm.anbaozhanghao = obj[o];
						for(let x in this.anbaozhanghaoOptions) {
							if(this.anbaozhanghaoOptions[x] == this.ruleForm.anbaozhanghao) {
								this.anbaozhanghaoIndex = Number(x)
							}
						}
						this.ro.anbaozhanghao = true;
						continue;
					}
					if(o=='anbaoxingming'){
						this.ruleForm.anbaoxingming = obj[o];
						this.ro.anbaoxingming = true;
						continue;
					}
				}
			}

			// 自定义下拉框值
			this.chulizhuangtaiOptions = "已处理,待处理".split(',')
			this.chulizhuangtaiOptions.unshift("请选择处理状态");
			if(this.ruleForm.chulizhuangtai) {
				for(let x in this.chulizhuangtaiOptions) {
					if(this.chulizhuangtaiOptions[x] == this.ruleForm.chulizhuangtai) {
						this.chulizhuangtaiIndex = Number(x)
					}
				}
			}
			// 下2
			var anbaozhanghaoRefParams = {}
			res = await this.$api.option(`anbaorenyuan`,`anbaozhanghao`,anbaozhanghaoRefParams);
			this.anbaozhanghaoOptions = res.data;
			this.anbaozhanghaoOptions.unshift("请选择安保账号");
			if(this.ruleForm.anbaozhanghao) {
				for(let x in this.anbaozhanghaoOptions) {
					if(this.anbaozhanghaoOptions[x] == this.ruleForm.anbaozhanghao) {
						this.anbaozhanghaoIndex = Number(x)
					}
				}
			}

			// 如果有登录，获取登录后保存的userid
			this.ruleForm.userid = uni.getStorageSync("appUserid")
			if (options.refid) {
				// 如果上一级页面传递了refid，获取改refid数据信息
				this.ruleForm.refid = Number(options.refid);
				this.ruleForm.nickname = uni.getStorageSync("nickname");
			}
			// 如果是更新操作
			if (options.id) {
				this.ruleForm.id = options.id;
				// 获取信息
				res = await this.$api.info(`shijianfenpei`, this.ruleForm.id);
				if(res.data.chulizhuangtai) {
					for(let x in this.chulizhuangtaiOptions) {
						if(this.chulizhuangtaiOptions[x] == res.data.chulizhuangtai) {
							this.chulizhuangtaiIndex = Number(x)
						}
					}
				}
				if(res.data.anbaozhanghao) {
					for(let x in this.anbaozhanghaoOptions) {
						if(this.anbaozhanghaoOptions[x] == res.data.anbaozhanghao) {
							this.anbaozhanghaoIndex = Number(x)
						}
					}
				}
				this.ruleForm = res.data;
			}
			this.$forceUpdate()
			if (uni.getStorageSync('raffleType') && uni.getStorageSync('raffleType') != null) {
				uni.removeStorageSync('raffleType')
				setTimeout(() => {
					this.onSubmitTap(null)
				}, 300)
			}
		},
		methods: {
			numberChange(e) {
				e = Number(e)
			},
			shijianmiaoshuChange(e) {
				this.ruleForm.shijianmiaoshu = e
			},
			// 下二随
			async anbaozhanghaoChange (e) {
				this.anbaozhanghaoIndex = e.target.value
				this.ruleForm.anbaozhanghao = this.anbaozhanghaoOptions[this.anbaozhanghaoIndex]
				if(this.anbaozhanghaoIndex==0) {
					this.ruleForm.anbaoxingming = ''
					return false
				}
				let res = await this.$api.follow(`anbaorenyuan`, `anbaozhanghao`,{
					columnValue: this.ruleForm.anbaozhanghao
				});
				if(res.data.anbaoxingming){
					this.ruleForm.anbaoxingming = res.data.anbaoxingming
				}
			},

			// 多级联动参数

			shangbaoshijianChange(e) {
				this.ruleForm.shangbaoshijian = e.target.value;
				this.$forceUpdate();
			},
			fenpeishijianChange(e) {
				this.ruleForm.fenpeishijian = e.target.value;
				this.$forceUpdate();
			},

			// 日长控件选择日期时间
			shangbaoshijianConfirm(val) {
				this.ruleForm.shangbaoshijian = val.result;
				this.$forceUpdate();
			},
			// 日长控件选择日期时间
			fenpeishijianConfirm(val) {
				this.ruleForm.fenpeishijian = val.result;
				this.$forceUpdate();
			},

			// 下拉变化
			chulizhuangtaiChange(e) {
				this.chulizhuangtaiIndex = e.target.value
				this.ruleForm.chulizhuangtai = this.chulizhuangtaiOptions[this.chulizhuangtaiIndex]
			},

			xianchangtupianTap() {
				if(this.ro.xianchangtupian){
					return false
				}
				let _this = this;
				this.$api.upload(function(res) {
					_this.ruleForm.xianchangtupian = 'upload/' + res.file;
					_this.$forceUpdate();
				});
			},

			getUUID () {
				return new Date().getTime();
			},
			async onSubmitTap(subMitType=null) {
				let that = this
				//跨表计算判断
				var obj;
				if((!this.ruleForm.shijianmingcheng)){
					this.$utils.msg(`事件名称不能为空`);
					return
				}
				//更新跨表属性
				var crossuserid;
				var crossrefid;
				var crossoptnum;
				if(this.cross){
					var statusColumnName = uni.getStorageSync('statusColumnName');
					var statusColumnValue = uni.getStorageSync('statusColumnValue');
					if(statusColumnName!='') {
						if(!obj) {
							obj = uni.getStorageSync('crossObj');
						}
						if(!statusColumnName.startsWith("[")) {
							for (var o in obj){
								if(o==statusColumnName){
									obj[o] = statusColumnValue;
								}
							}
							var table = uni.getStorageSync('crossTable');
							await this.$api.update(`${table}`, obj);
						} else {
								crossuserid=Number(uni.getStorageSync('appUserid'));
								crossrefid=obj['id'];
								crossoptnum=uni.getStorageSync('statusColumnName');
								crossoptnum=crossoptnum.replace(/\[/,"").replace(/\]/,"");
						}
					}
					if(crossrefid && crossuserid) {
						this.ruleForm.crossuserid=crossuserid;
						this.ruleForm.crossrefid=crossrefid;
						let params = {
							page: 1,
							limit:10,
							crossuserid:crossuserid,
							crossrefid:crossrefid,
						}
						let res = await this.$api.list(`shijianfenpei`, params);
						if (res.data.total >= crossoptnum) {
							this.$utils.msg(uni.getStorageSync('tips'));
							uni.removeStorageSync('crossCleanType');
							return false;
						}
					}
					//跨表计算
				}
				let oet = {}
				if(this.ruleForm.id){
					await this.$api.update(`shijianfenpei`, this.ruleForm);
				}else{
					oet = await this.$api.add(`shijianfenpei`, this.ruleForm);
				}
				if(this.cross){
					uni.setStorageSync('crossCleanType',true);
				}
				that.$utils.msgBack('提交成功');
			},
			optionsChange(e) {
				this.index = e.target.value
			},
			bindDateChange(e) {
				this.date = e.target.value
			},
			getDate(type) {
				const date = new Date();
				let year = date.getFullYear();
				let month = date.getMonth() + 1;
				let day = date.getDate();
				if (type === 'start') {
					year = year - 60;
				} else if (type === 'end') {
					year = year + 2;
				}
				month = month > 9 ? month : '0' + month;;
				day = day > 9 ? day : '0' + day;
				return `${year}-${month}-${day}`;
			},
			toggleTab(str) {
				if(this.ro[str]){
					return false
				}
				this.$refs[str].show();
			},
		}
	}
</script>

<style lang="scss" scoped>
	.content {
		min-height: calc(100vh - 44px);
		box-sizing: border-box;
	}
</style>
