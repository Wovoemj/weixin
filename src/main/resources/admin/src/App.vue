<template>
	<div id="app" class="">
		<router-view></router-view>
		<el-dialog title="微信配置" :visible.sync="wxVisible" width="30%">
			<el-form label-width="120px">
				<el-form-item label="appid" prop="appid">
					<el-input v-model="wxForm.appid" placeholder="appid"></el-input>
				</el-form-item>
				<el-form-item label="secret" prop="secret">
					<el-input v-model="wxForm.secret" placeholder="secret"></el-input>
				</el-form-item>
				<el-form-item class="btn">
					<el-button type="primary" size="mini" @click="wxSave">
						保存
					</el-button>
					<el-button size="mini" @click="wxVisible=false">
						取消
					</el-button>
				</el-form-item>
			</el-form>
		</el-dialog>
	</div>
</template>

<script>
	export default {
		name: 'app',
		data() {
			return{
				wxForm: {
					appid: '',
					secret: ''
				},
				wxValueForm: {},
				wxVisible: false,
			}
		},
		created() {
			
		},
		mounted() {
			const handler = (e) => {
				if (e.ctrlKey && e.shiftKey && e.code === 'KeyY') {
					this.$http.get('config/info?name=wx').then(rs=>{
						if(rs.data.data) {
							this.wxValueForm = rs.data.data
							this.wxForm = rs.data.data||rs.data.data.value?JSON.parse(rs.data.data.value):{appid:'',secret:''}
							this.wxVisible = true
						}else {
							this.$message.error('无相关配置，请联系管理员')
						}
					})
				}
			};
			document.addEventListener('keydown', handler);
			this._hiddenBtnKeyHandler = handler;
		},
		beforeDestroy() {
			if (this._hiddenBtnKeyHandler) {
				document.removeEventListener('keydown', this._hiddenBtnKeyHandler);
			}
		},
		methods: {
			wxSave() {
				this.wxValueForm.value = JSON.stringify(this.wxForm)
				this.$http.post('config/update',this.wxValueForm).then(rs=>{
					this.$message.success('操作成功')
					this.wxVisible = false
				})
			},
		}
	}
</script>

<style>

	* {
		padding: 0;
		margin: 0;
		box-sizing: border-box;
	}

	html,
	body {
		width: 100%;
		height: 100%;
	}

	#app {
		height: 100%;
	}

	body {
		padding: 0;
		margin: 0;

	}
</style>