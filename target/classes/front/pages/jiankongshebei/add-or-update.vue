  

<template>
<view class="content">
	<view :style='{"width":"100%","padding":"24rpx","position":"relative","background":"#fff","height":"100%"}' v-if="showType==1">
		<form :style='{"width":"100%","padding":"48rpx 0 48rpx","background":"none","display":"block","height":"auto"}' class="app-update-pv">


















			<view :style='{"padding":"4rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="">
				<view :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#666","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx","fontWeight":"500"}' class="title">设备编号</view>
				<view :style='{"padding":"0px 24rpx","margin":"0px","lineHeight":"80rpx","fontSize":"28rpx","color":"#000","flex":"1"}' class="right-input">
					{{ruleForm.shebeibianhao}}
				</view>
			</view>
			<view :style='{"padding":"4rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="">
				<view :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#666","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx","fontWeight":"500"}' class="title">设备名称</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"30rpx","height":"80rpx"}' :disabled="ro.shebeimingcheng" v-model="ruleForm.shebeimingcheng" placeholder="设备名称"  type="text"></input>
			</view>
			<view :style='{"padding":"4rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class=" select">
				<view :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#666","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx","fontWeight":"500"}' class="title">设备类型</view>
				<picker :disabled="ro.shebeileixing" :style='{"width":"100%","flex":"1","height":"auto"}' @change="shebeileixingChange" :value="shebeileixingIndex" :range="shebeileixingOptions">
					<view :style='{"width":"100%","lineHeight":"80rpx","fontSize":"30rpx","color":"#174add"}' class="uni-input">{{ruleForm.shebeileixing?ruleForm.shebeileixing:"请选择设备类型"}}</view>
				</picker>
			</view>
			<view :style='{"padding":"4rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="">
				<view :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#666","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx","fontWeight":"500"}' class="title">设备详情</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"30rpx","height":"80rpx"}' :disabled="ro.shebeixiangqing" v-model="ruleForm.shebeixiangqing" placeholder="设备详情"  type="text"></input>
			</view>
			<view :style='{"padding":"4rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="">
				<view :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#666","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx","fontWeight":"500"}' class="title">安装位置</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"30rpx","height":"80rpx"}' :disabled="ro.anzhuangweizhi" v-model="ruleForm.anzhuangweizhi" placeholder="安装位置"  type="text"></input>
			</view>
			<view :style='{"padding":"4rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="" @tap="jiankongtupianTap">
				<view :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#666","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx","fontWeight":"500"}' class="title">监控图片</view>
				<image :style='{"width":"80rpx","borderRadius":"100%","objectFit":"cover","display":"block","height":"80rpx"}' class="avator" v-if="ruleForm.jiankongtupian" :src="baseUrl+ruleForm.jiankongtupian.split(',')[0]" mode="aspectFill"></image>
				<image :style='{"width":"80rpx","borderRadius":"100%","objectFit":"cover","display":"block","height":"80rpx"}' class="avator" v-else src="../../static/gen/upload.png" mode="aspectFill"></image>
			</view>
			<view :style='{"padding":"4rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="" @tap="peizhishipinTap">
				<view :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#666","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx","fontWeight":"500"}' class="title">配置视频</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"30rpx","height":"80rpx"}' v-if="ruleForm.peizhishipin"  v-model="baseUrl+ruleForm.peizhishipin" placeholder="配置视频"></input>
				<image :style='{"width":"80rpx","borderRadius":"100%","objectFit":"cover","display":"block","height":"80rpx"}' class="avator" v-else src="../../static/gen/upload.png" mode="aspectFill"></image>
			</view>
			<view :style='{"padding":"4rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class=" select">
				<view :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#666","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx","fontWeight":"500"}' class="title">设备状态</view>
				<picker :disabled="ro.shebeizhuangtai" :style='{"width":"100%","flex":"1","height":"auto"}' @change="shebeizhuangtaiChange" :value="shebeizhuangtaiIndex" :range="shebeizhuangtaiOptions">
					<view :style='{"width":"100%","lineHeight":"80rpx","fontSize":"30rpx","color":"#174add"}' class="uni-input">{{ruleForm.shebeizhuangtai?ruleForm.shebeizhuangtai:"请选择设备状态"}}</view>
				</picker>
			</view>
			<view :style='{"padding":"4rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class="">
				<view :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#666","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx","fontWeight":"500"}' class="title">更新时间</view>
				<input :disabled="ro.gengxinshijian" :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"30rpx","height":"80rpx"}' v-model="ruleForm.gengxinshijian" placeholder="更新时间" @tap="toggleTab('gengxinshijian')"></input>
			</view>
         
			
			<view :style='{"width":"100%","margin":"40rpx 0","flexDirection":"column","justifyContent":"center","display":"flex","height":"auto"}' class="btn" >
				<button :style='{"border":"0","padding":"0","margin":"0 0 40rpx 0","color":"rgb(255, 255, 255)","borderRadius":"16rpx","background":"#333333","width":"100%","lineHeight":"96rpx","fontSize":"30rpx","height":"96rpx"}' @tap="onSubmitTap(null)" class="bg-red">提交</button>
			</view>
		</form>
		<w-picker  mode="dateTime" step="1" :current="false" :hasSecond="false" @confirm="gengxinshijianConfirm" ref="gengxinshijian" themeColor="#333333"></w-picker>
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
				shebeibianhao: this.getUUID(),
				shebeimingcheng: '',
				shebeileixing: '',
				shebeixiangqing: '',
				anzhuangweizhi: '',
				jiankongtupian: '',
				peizhishipin: '',
				shebeizhuangtai: '在线' ,
				gengxinshijian: '',
				},
				shebeileixingOptions: [],
				shebeileixingIndex: 0,
				shebeizhuangtaiOptions: [],
				shebeizhuangtaiIndex: 0,
				// 登录用户信息
				user: {},
				ro:{
				   shebeibianhao : false,
				   shebeimingcheng : false,
				   shebeileixing : false,
				   shebeixiangqing : false,
				   anzhuangweizhi : false,
				   jiankongtupian : false,
				   peizhishipin : false,
				   shebeizhuangtai : false,
				   gengxinshijian : false,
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
			this.ruleForm.gengxinshijian =  this.$utils.getCurDateTime();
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
					if(o=='shebeibianhao'){
						this.ruleForm.shebeibianhao = obj[o];
						this.ro.shebeibianhao = true;
						continue;
					}
					if(o=='shebeimingcheng'){
						this.ruleForm.shebeimingcheng = obj[o];
						this.ro.shebeimingcheng = true;
						continue;
					}
					if(o=='shebeileixing'){
						this.ruleForm.shebeileixing = obj[o];
						for(let x in this.shebeileixingOptions) {
							if(this.shebeileixingOptions[x] == this.ruleForm.shebeileixing) {
								this.shebeileixingIndex = Number(x)
							}
						}
						this.ro.shebeileixing = true;
						continue;
					}
					if(o=='shebeixiangqing'){
						this.ruleForm.shebeixiangqing = obj[o];
						this.ro.shebeixiangqing = true;
						continue;
					}
					if(o=='anzhuangweizhi'){
						this.ruleForm.anzhuangweizhi = obj[o];
						this.ro.anzhuangweizhi = true;
						continue;
					}
					if(o=='jiankongtupian'){
						this.ruleForm.jiankongtupian = obj[o].split(",")[0];
						this.ro.jiankongtupian = true;
						continue;
					}
					if(o=='peizhishipin'){
						this.ruleForm.peizhishipin = obj[o];
						this.ro.peizhishipin = true;
						continue;
					}
					if(o=='shebeizhuangtai'){
						this.ruleForm.shebeizhuangtai = obj[o];
						for(let x in this.shebeizhuangtaiOptions) {
							if(this.shebeizhuangtaiOptions[x] == this.ruleForm.shebeizhuangtai) {
								this.shebeizhuangtaiIndex = Number(x)
							}
						}
						this.ro.shebeizhuangtai = true;
						continue;
					}
					if(o=='gengxinshijian'){
						this.ruleForm.gengxinshijian = obj[o];
						this.ro.gengxinshijian = true;
						continue;
					}
				}
			}

			var shebeileixingRefParams = {}
			// 下拉框
			res = await this.$api.option(`shebeileixing`,`shebeileixing`,shebeileixingRefParams);
			this.shebeileixingOptions = res.data;
			this.shebeileixingOptions.unshift("请选择设备类型");
			if(this.ruleForm.shebeileixing) {
				for(let x in this.shebeileixingOptions) {
					if(this.shebeileixingOptions[x] == this.ruleForm.shebeileixing) {
						this.shebeileixingIndex = Number(x)
					}
				}
			}
			// 自定义下拉框值
			this.shebeizhuangtaiOptions = "在线,离线,异常".split(',')
			this.shebeizhuangtaiOptions.unshift("请选择设备状态");
			if(this.ruleForm.shebeizhuangtai) {
				for(let x in this.shebeizhuangtaiOptions) {
					if(this.shebeizhuangtaiOptions[x] == this.ruleForm.shebeizhuangtai) {
						this.shebeizhuangtaiIndex = Number(x)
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
				res = await this.$api.info(`jiankongshebei`, this.ruleForm.id);
				if(res.data.shebeileixing) {
					for(let x in this.shebeileixingOptions) {
						if(this.shebeileixingOptions[x] == res.data.shebeileixing) {
							this.shebeileixingIndex = Number(x)
						}
					}
				}
				if(res.data.shebeizhuangtai) {
					for(let x in this.shebeizhuangtaiOptions) {
						if(this.shebeizhuangtaiOptions[x] == res.data.shebeizhuangtai) {
							this.shebeizhuangtaiIndex = Number(x)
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

			// 多级联动参数


			// 日长控件选择日期时间
			gengxinshijianConfirm(val) {
				this.ruleForm.gengxinshijian = val.result;
				this.$forceUpdate();
			},

			// 下拉变化
			shebeileixingChange(e) {
				this.shebeileixingIndex = e.target.value
				this.ruleForm.shebeileixing = this.shebeileixingOptions[this.shebeileixingIndex]
			},
			// 下拉变化
			shebeizhuangtaiChange(e) {
				this.shebeizhuangtaiIndex = e.target.value
				this.ruleForm.shebeizhuangtai = this.shebeizhuangtaiOptions[this.shebeizhuangtaiIndex]
			},

			jiankongtupianTap() {
				if(this.ro.jiankongtupian){
					return false
				}
				let _this = this;
				this.$api.upload(function(res) {
					_this.ruleForm.jiankongtupian = 'upload/' + res.file;
					_this.$forceUpdate();
				});
			},
			peizhishipinTap () {
				let _this = this;
				if(this.ro.peizhishipin){
					return false
				}
				this.$api.uploadMedia(function(res) {
					_this.ruleForm.peizhishipin = 'upload/' + res.file;
					_this.$forceUpdate();
				});
			},

			getUUID () {
				return new Date().getTime();
			},
			async onSubmitTap(subMitType=null) {
				let that = this
				if(this.ruleForm.shebeibianhao){
					this.ruleForm.shebeibianhao = String(this.ruleForm.shebeibianhao)
				}
				//跨表计算判断
				var obj;
				if((!this.ruleForm.shebeimingcheng)){
					this.$utils.msg(`设备名称不能为空`);
					return
				}
				if((!this.ruleForm.gengxinshijian)){
					this.$utils.msg(`更新时间不能为空`);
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
						let res = await this.$api.list(`jiankongshebei`, params);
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
					await this.$api.update(`jiankongshebei`, this.ruleForm);
				}else{
					oet = await this.$api.add(`jiankongshebei`, this.ruleForm);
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
