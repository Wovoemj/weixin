-- MySQL dump 10.13  Distrib 5.7.31, for Linux (x86_64)
--
-- Host: localhost    Database: xcx5x6p6ee5
-- ------------------------------------------------------
-- Server version	5.7.31

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Current Database: `xcx5x6p6ee5`
--

/*!40000 DROP DATABASE IF EXISTS `xcx5x6p6ee5`*/;

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `xcx5x6p6ee5` /*!40100 DEFAULT CHARACTER SET utf8mb4 */;

USE `xcx5x6p6ee5`;

--
-- Table structure for table `anbaorenyuan`
--

DROP TABLE IF EXISTS `anbaorenyuan`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `anbaorenyuan` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `anbaozhanghao` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '安保账号',
  `anbaoxingming` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '安保姓名',
  `mima` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码',
  `xingbie` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '性别',
  `lianxifangshi` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '联系方式',
  `touxiang` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  `status` int(11) DEFAULT '0' COMMENT '状态',
  PRIMARY KEY (`id`),
  UNIQUE KEY `anbaozhanghao` (`anbaozhanghao`)
) ENGINE=InnoDB AUTO_INCREMENT=1772538112941 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='安保人员';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `anbaorenyuan`
--

LOCK TABLES `anbaorenyuan` WRITE;
/*!40000 ALTER TABLE `anbaorenyuan` DISABLE KEYS */;
INSERT INTO `anbaorenyuan` VALUES (21,'2026-03-03 11:37:19','106','陈明','123456','女','13512345678','upload/anbaorenyuan_touxiang1.jpg','是','',0),(22,'2026-03-03 11:37:19','101','王明','123456','女','13445678901','upload/anbaorenyuan_touxiang2.jpg','是','',0),(23,'2026-03-03 11:37:19','102','张雨','123456','男','13589012345','upload/anbaorenyuan_touxiang3.jpg','是','',0),(24,'2026-03-03 11:37:19','105','王静','123456','女','13456789012','upload/anbaorenyuan_touxiang4.jpg','是','',0),(25,'2026-03-03 11:37:19','107','刘芳','123456','女','13489012345','upload/anbaorenyuan_touxiang5.jpg','是','',0),(26,'2026-03-03 11:37:19','104','李军','123456','男','13490123456','upload/anbaorenyuan_touxiang6.jpg','是','',0),(27,'2026-03-03 11:37:19','103','王强','123456','男','13567890123','upload/anbaorenyuan_touxiang7.jpg','是','',0),(28,'2026-03-03 11:37:19','108','刘洋','123456','女','13523456789','upload/anbaorenyuan_touxiang8.jpg','是','',0),(1772538112940,'2026-03-03 11:41:52','11','李四','11','男','13511459866','upload/1772538111810_232.jpg','是','管理员审核通过注册',0);
/*!40000 ALTER TABLE `anbaorenyuan` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `anquanzhishi`
--

DROP TABLE IF EXISTS `anquanzhishi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `anquanzhishi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `zhishimingcheng` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '知识名称',
  `zhishileixing` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '知识类型',
  `zhishishipin` longtext COLLATE utf8mb4_unicode_ci COMMENT '知识视频',
  `anli` longtext COLLATE utf8mb4_unicode_ci COMMENT '案例',
  `yufangcuoshi` longtext COLLATE utf8mb4_unicode_ci COMMENT '预防措施',
  `zhishineirong` longtext COLLATE utf8mb4_unicode_ci COMMENT '知识内容',
  `zhishifengmian` longtext COLLATE utf8mb4_unicode_ci COMMENT '知识封面',
  `faburiqi` date DEFAULT NULL COMMENT '发布日期',
  `jifen` double DEFAULT NULL COMMENT '学习积分',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='安全知识';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `anquanzhishi`
--

LOCK TABLES `anquanzhishi` WRITE;
/*!40000 ALTER TABLE `anquanzhishi` DISABLE KEYS */;
INSERT INTO `anquanzhishi` VALUES (1,'2026-03-03 11:37:19','网络诈骗防范','网络安全','','','警惕钓鱼网站核实陌生信息不随意转账','包括诈骗类型辨别防范技巧维权方式等','upload/anquanzhishi_网络诈骗防范1.jpg,upload/anquanzhishi_网络诈骗防范2.jpg,upload/anquanzhishi_网络诈骗防范3.jpg','2025-08-05',150),(2,'2026-03-03 11:37:19','网络账户安全','网络安全','','','设置复杂密码定期更换密码开启双重认证','涵盖密码设置技巧账户防护异常处理等','upload/anquanzhishi_网络账户安全1.jpg,upload/anquanzhishi_网络账户安全2.jpg,upload/anquanzhishi_网络账户安全3.jpg','2022-09-10',115),(3,'2026-03-03 11:37:19','校园霸凌防范','校园安全','','','远离不良群体及时向老师求助学会自我保护','包括霸凌识别求助方式自我防护技巧等','upload/anquanzhishi_校园霸凌防范1.jpg,upload/anquanzhishi_校园霸凌防范2.jpg,upload/anquanzhishi_校园霸凌防范3.jpg','2022-05-18',82),(4,'2026-03-03 11:37:19','网络信息安全','网络安全','','','不泄露隐私信息谨慎点击陌生链接','包括隐私保护链接辨别信息加密等内容','upload/anquanzhishi_网络信息安全1.jpg,upload/anquanzhishi_网络信息安全2.jpg,upload/anquanzhishi_网络信息安全3.jpg','2023-04-27',171),(5,'2026-03-03 11:37:19','居家防盗安全','居家安全','','','门窗上锁贵重物品妥善存放安装监控报警器','讲解防盗设施使用陌生人应对应急报警等','upload/anquanzhishi_居家防盗安全1.jpg,upload/anquanzhishi_居家防盗安全2.jpg,upload/anquanzhishi_居家防盗安全3.jpg','2023-04-10',134),(6,'2026-03-03 11:37:19','乘车安全','出行安全','','','系好安全带不乘非法营运车辆儿童用安全座椅','包括乘车规范应急逃生儿童乘车注意事项等','upload/anquanzhishi_乘车安全1.jpg,upload/anquanzhishi_乘车安全2.jpg,upload/anquanzhishi_乘车安全3.jpg','2023-07-11',69),(7,'2026-03-03 11:37:19','居家用电安全','居家安全','','','定期检查电线电器远离水源使用电器不私拉乱接电线','涵盖用电规范故障处理应急断电等内容','upload/anquanzhishi_居家用电安全1.jpg,upload/anquanzhishi_居家用电安全2.jpg,upload/anquanzhishi_居家用电安全3.jpg','2023-02-25',52),(8,'2026-03-03 11:37:19','道路行人安全','出行安全','','','走人行道过马路走斑马线不闯红灯','涵盖交通规则过马路技巧风险规避等','upload/anquanzhishi_道路行人安全1.jpg,upload/anquanzhishi_道路行人安全2.jpg,upload/anquanzhishi_道路行人安全3.jpg','2022-05-18',144),(9,'2026-03-03 11:44:49','发布安全知识','可添加知识类型','upload/1772538259571_154.mp4','upload/1772538267843_450.xlsx','预防措施\n','<p>知识内容</p><p><br></p><p><br></p><p><br></p><p><br></p><p><br></p><p><br></p><p><br></p>','upload/1772538278183_882.jpg','2026-03-03',100);
/*!40000 ALTER TABLE `anquanzhishi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `chatmessage`
--

DROP TABLE IF EXISTS `chatmessage`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `chatmessage` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `uid` bigint(20) NOT NULL COMMENT '用户ID',
  `fid` bigint(20) NOT NULL COMMENT '好友用户ID',
  `content` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '内容',
  `format` int(11) DEFAULT NULL COMMENT '格式(1:文字，2:图片)',
  `isread` int(11) DEFAULT '0' COMMENT '消息已读(0:未读，1:已读)',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='消息表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `chatmessage`
--

LOCK TABLES `chatmessage` WRITE;
/*!40000 ALTER TABLE `chatmessage` DISABLE KEYS */;
INSERT INTO `chatmessage` VALUES (1,'2026-03-03 11:56:53',1772538112940,1772538069561,'可与学生在线沟通',1,1),(2,'2026-03-03 12:00:36',1,1772538112940,'可以与安保人员在线沟通',1,1),(3,'2026-03-03 12:03:15',1772538112940,1,'回复管理员，安保人员也可以与管理员沟通',1,0),(4,'2026-03-03 12:04:09',1772538069561,1772538112940,'收到',1,0);
/*!40000 ALTER TABLE `chatmessage` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `config`
--

DROP TABLE IF EXISTS `config`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `config` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(100) NOT NULL COMMENT '配置参数名称',
  `value` varchar(200) DEFAULT NULL COMMENT '配置参数值',
  `url` varchar(500) DEFAULT NULL COMMENT 'url',
  `type` int(11) DEFAULT NULL COMMENT '参数类型',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=34 DEFAULT CHARSET=utf8 COMMENT='配置文件';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `config`
--

LOCK TABLES `config` WRITE;
/*!40000 ALTER TABLE `config` DISABLE KEYS */;
INSERT INTO `config` VALUES (1,'picture1','upload/picture1.jpg',NULL,1),(2,'picture2','upload/picture2.jpg',NULL,1),(3,'picture3','upload/picture3.jpg',NULL,1),(10,'gaode','{\"key\":\"7a7b5d185ffd9ca30f582ff9349716ea\",\"code\":\"8848c1c64023c00cf192ce109b97243c\"}',NULL,2),(11,'baidu','{\"appId\":\"49214550\",\"apiKey\":\"7Otjpv2kn0ljQk45qXOXh5MO\",\"secretKey\":\"BMfbXRbTIVaB4C3SbRTtGqDv1wHDvyXS\"}',NULL,2),(13,'aliyun','{\"accessKeyId\":\"LTAI5tFUSkPQR7FpEY8U7tY7\",\"accessKeySecret\":\"ZJrNPnyem4IT5HGOWPxl8nx7GRINw9\"}',NULL,2),(21,'bLoginBackgroundImg','',NULL,3),(22,'bRegisterBackgroundImg','',NULL,3),(23,'bIndexBackgroundImg','',NULL,3),(24,'bTopLogo','',NULL,3),(25,'bHomeLogo','',NULL,3),(29,'appLoginBackgroundImg','',NULL,3),(30,'appRegisterBackgroudImg','',NULL,3),(31,'appLoginLogo','',NULL,3),(32,'appRegLogo','',NULL,3),(33,'wx','{\"appid\":\"\",\"secret\":\"\"}',NULL,2);
/*!40000 ALTER TABLE `config` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `friend`
--

DROP TABLE IF EXISTS `friend`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `friend` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `uid` bigint(20) NOT NULL COMMENT '用户ID',
  `fid` bigint(20) NOT NULL COMMENT '好友用户ID',
  `name` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '名称',
  `picture` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '图片',
  `role` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '角色',
  `tablename` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '表名',
  `alias` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '别名',
  `type` int(11) DEFAULT '0' COMMENT '类型(0:好友申请，1:好友，2:消息)',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='好友表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `friend`
--

LOCK TABLES `friend` WRITE;
/*!40000 ALTER TABLE `friend` DISABLE KEYS */;
INSERT INTO `friend` VALUES (1,'2026-03-03 11:56:53',1772538112940,1772538069561,'22','upload/1772538037978_283.jpg',NULL,'xuesheng',NULL,2),(2,'2026-03-03 11:56:53',1772538069561,1772538112940,'11','upload/1772538111810_232.jpg',NULL,'anbaorenyuan',NULL,2),(3,'2026-03-03 12:00:36',1,1772538112940,'11','upload/1772538111810_232.jpg',NULL,'anbaorenyuan',NULL,2),(4,'2026-03-03 12:00:36',1772538112940,1,'admin','upload/image1.jpg',NULL,'users',NULL,2);
/*!40000 ALTER TABLE `friend` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `jiankongshebei`
--

DROP TABLE IF EXISTS `jiankongshebei`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `jiankongshebei` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `shebeibianhao` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '设备编号',
  `shebeimingcheng` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '设备名称',
  `shebeileixing` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '设备类型',
  `shebeixiangqing` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '设备详情',
  `anzhuangweizhi` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '安装位置',
  `jiankongtupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '监控图片',
  `peizhishipin` longtext COLLATE utf8mb4_unicode_ci COMMENT '配置视频',
  `shebeizhuangtai` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '设备状态',
  `gengxinshijian` datetime NOT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `shebeibianhao` (`shebeibianhao`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='监控设备';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `jiankongshebei`
--

LOCK TABLES `jiankongshebei` WRITE;
/*!40000 ALTER TABLE `jiankongshebei` DISABLE KEYS */;
INSERT INTO `jiankongshebei` VALUES (1,'2026-03-03 11:37:20','14','学生公寓3号楼楼下监控','高清枪机','安装于学生公寓3号楼楼下覆盖楼下活动区域','学校东门小巷','upload/jiankongshebei_安讯士AxisQ9216-LV8MP多传感器摄像机1.jpg,upload/jiankongshebei_安讯士AxisQ9216-LV8MP多传感器摄像机2.jpg,upload/jiankongshebei_安讯士AxisQ9216-LV8MP多传感器摄像机3.jpg','','在线','2026-03-03 19:37:20'),(2,'2026-03-03 11:37:20','18','食堂后厨门口监控','高清枪机','安装于食堂后厨门口负责后厨人员进出及卫生监控','女生宿舍302室','upload/jiankongshebei_大华DH-HFW2831T-ZAS-I2800万4G太阳能球机1.jpg,upload/jiankongshebei_大华DH-HFW2831T-ZAS-I2800万4G太阳能球机2.jpg,upload/jiankongshebei_大华DH-HFW2831T-ZAS-I2800万4G太阳能球机3.jpg','','在线','2026-03-03 19:37:20'),(3,'2026-03-03 11:37:20','6','食堂一楼就餐区监控','半球摄像机','安装于食堂一楼就餐区负责就餐区域秩序监控','学校第一食堂','upload/jiankongshebei_乔安JA-C7360°全景摄像头1.jpg,upload/jiankongshebei_乔安JA-C7360°全景摄像头2.jpg,upload/jiankongshebei_乔安JA-C7360°全景摄像头3.jpg','','在线','2026-03-03 19:37:20'),(4,'2026-03-03 11:37:20','9','学生公寓2号楼楼道监控','红外摄像机','安装于学生公寓2号楼各楼层楼道夜间清晰监控','高三教学楼3楼走廊','upload/jiankongshebei_萤石CS-C6Wi-4G云台机1.jpg,upload/jiankongshebei_萤石CS-C6Wi-4G云台机2.jpg,upload/jiankongshebei_萤石CS-C6Wi-4G云台机3.jpg','','在线','2026-03-03 19:37:20'),(5,'2026-03-03 11:37:20','5','校园主干道东段监控','高清枪机','安装于校园主干道东段覆盖道路通行情况','体育器材室','upload/jiankongshebei_乔安JA-C94G太阳能球机1.jpg,upload/jiankongshebei_乔安JA-C94G太阳能球机2.jpg,upload/jiankongshebei_乔安JA-C94G太阳能球机3.jpg','','在线','2026-03-03 19:37:20'),(6,'2026-03-03 11:37:20','1','一号教学楼走廊监控','高清枪机','安装于一号教学楼一楼走廊负责走廊区域实时监控','校园贴吧','upload/jiankongshebei_大华DH-IPC-HDW2831T-S-I2400万全彩夜视筒机1.jpg,upload/jiankongshebei_大华DH-IPC-HDW2831T-S-I2400万全彩夜视筒机2.jpg,upload/jiankongshebei_大华DH-IPC-HDW2831T-S-I2400万全彩夜视筒机3.jpg','','在线','2026-03-03 19:37:20'),(7,'2026-03-03 11:37:20','4','二号实验楼楼梯间监控','红外摄像机','安装于二号实验楼各楼层楼梯间夜间可正常监控','微信朋友圈','upload/jiankongshebei_萤石CS-CV310-A0-8B4WFR4G双摄全景鹰眼摄像头1.jpg,upload/jiankongshebei_萤石CS-CV310-A0-8B4WFR4G双摄全景鹰眼摄像头2.jpg,upload/jiankongshebei_萤石CS-CV310-A0-8B4WFR4G双摄全景鹰眼摄像头3.jpg','','在线','2026-03-03 19:37:20'),(8,'2026-03-03 11:37:20','3','学生公寓1号楼门口监控','高清球机','安装于学生公寓1号楼一楼入口负责门口人员进出监控','化学实验室','upload/jiankongshebei_华为智选小豚当家T53K双摄版摄像头1.jpg,upload/jiankongshebei_华为智选小豚当家T53K双摄版摄像头2.jpg,upload/jiankongshebei_华为智选小豚当家T53K双摄版摄像头3.jpg','','在线','2026-03-03 19:37:20'),(9,'2026-03-03 11:47:33','1772538385241','添加设备信息','添加设备类型','设备详情','操场','upload/1772538443321_362.jpg','upload/1772538452154_814.mp4','在线','2026-03-03 19:46:25');
/*!40000 ALTER TABLE `jiankongshebei` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `news`
--

DROP TABLE IF EXISTS `news`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `news` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `title` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '标题',
  `introduction` longtext COLLATE utf8mb4_unicode_ci COMMENT '简介',
  `picture` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '图片',
  `content` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '内容',
  `name` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '发布人',
  `headportrait` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='安全公告';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `news`
--

LOCK TABLES `news` WRITE;
/*!40000 ALTER TABLE `news` DISABLE KEYS */;
INSERT INTO `news` VALUES (1,'2026-03-03 11:37:20','电梯困人应急救援演练','我在大学一年级那一年，毫无悬念地把自己吃成了一个胖子。不是那种巨大的胖子，而是介于正规的肥胖和臃肿之间的尴尬体型，比标准体型重了15斤。于是，我的整个大学生活变成了电影《蝴蝶效应》系列，那只蝴蝶重达15斤','upload/news_picture1.jpg','<p>我在大学一年级那一年，毫无悬念地把自己吃成了一个胖子。不是那种巨大的胖子，而是介于正规的肥胖和臃肿之间的尴尬体型，比标准体型重了15斤。于是，我的整个大学生活变成了电影《蝴蝶效应》系列，那只蝴蝶重达15斤。</p><p>  首先，我皈依了减肥。我可以整整一天滴水不进，然后第二天中午，一个小时之内连续去三个食堂吃午饭，每次都是两荤一素、一两米饭加一瓶大可乐，像是一个人孢子分裂出了三个暴食症患者。其次，因为要么饿得百爪挠心，要么撑得寝食难安，我变成了一个昼夜颠倒的人，再加上觉得自己邋遢难看，不愿见人，便逃掉了很多课。其三，逃课的空虚让我花了大量时间网购，击败了全国90%以上的电商消费者，和快递员结下了深厚的友谊。我买的大多数是衣服，衣服又穿不进，羞愤难当，继续皈依减肥。总之，那是我非常不快乐的几年。因为难以接受自己，所以蜷缩着，拒绝他人。</p><p>    我很久之后才知道，人用来自憎的大脑边缘系统，在童年时就已经形成。可是，用来开导自己、原谅自己、使自己变得强大的智慧，却往往在我们本该成熟的年纪依然不具备。每一世代的年轻人都是脆弱的、敏感的、容易受他人影响的。而对于正年轻的一代来说，这个挑战异乎寻常的艰难。</p><p> 电影《楚门的世界》中提出了一个假设以及相应的解答:当一个人活在所有人的窥探之下，他应该怎么办?答案是:他逃走，获得自由。然而，如果所有人活在所有人的窥探之下，那又该如何逃避?这不是假设，而是正在悄然发生的现实。我们无时无刻不在朋友圈、微博、贴吧、个人主页上展现自己的生活，同时，也在同样的平台上窥探他人的生活。我们无时无刻不在评估他人，同时，也在接受他人的评估。“个性张扬”只是狐假虎威的外衣，为的是掩饰自卑与自恋此起彼伏、相爱相杀的脆弱。我们羡慕嫉妒他人，也努力把自己的生活修饰得让他人羡慕嫉妒。我们对他人的意见过于敏感，无法忍受不被“点赞”的人生。</p><p>  社交网络的核心在于“社交”，社交的动力，是出于人们无法忍受孤独;人们之所以无法忍受孤独，是因为人们无法拷问自己。可是，总有一天，我们要站在镜子前，发现我们并不是自己创造出来的那个有趣、可爱、有吸引力、有能力的人。那么，你还喜欢镜子里的自己吗?或者，镜子里的你还喜欢自己吗?这个世界是否称赞你、羡慕你、爱你，在某种程度上是个不断膨胀的谎言。关键的问题在于，你是否对自己足够诚实，并且接受诚实之后的不完美。</p><p>   失去的痛苦、被拒绝的痛苦、被伤害的痛苦、分别的痛苦，它们如此显眼地横在前行的路上，让人想逃遁到那个充满着“赞”的虚幻世界里。然而，我们是人，走在一条从摇篮到坟墓的路上，年轻在途中，衰老在途中。必须和真实的世界发生联系，而不是兀自为尚未发生的事情恐惧;必须和真实的人发生各种关系，而不是如一座座只能遥远眺望的孤岛。</p><p>那些杀不死我们的，它们有时并不会让我们更加强大，而只是成为一段诗意或自嘲的记忆。趁着年轻，输得起，看得开，去经历。那些杀不死我们的，它们在混沌而无序的未来里，并不能成为我们手中的武器，却为我们的存活，增加了反抗脆弱与敏感的韧性。</p>','朱琳','upload/news_headportrait1.jpg'),(2,'2026-03-03 11:37:20','火灾应急疏散演练','大学之青春，人生之春，人生之王，人生之华也，宝贵的时光我们理当去珍惜。然而，当我们在青春布满藤墓的围墙上缓慢的攀行时;依旧游离在青春摇摆不定的尾巴上时;奋力想抓却抓不住，用力一扯，却又是散落一地的音符时;我们是否该回头思考了。零零碎碎的记忆，偶尔会闪过寂寞的长空，飘然在无际的苍穹，仅仅留下几颗闪烁的残星让我们自己深思，青春易逝，好比东逝的水—去不复还','upload/news_picture2.jpg','<p>  大学之青春，人生之春，人生之王，人生之华也，宝贵的时光我们理当去珍惜。然而，当我们在青春布满藤墓的围墙上缓慢的攀行时;依旧游离在青春摇摆不定的尾巴上时;奋力想抓却抓不住，用力一扯，却又是散落一地的音符时;我们是否该回头思考了。零零碎碎的记忆，偶尔会闪过寂寞的长空，飘然在无际的苍穹，仅仅留下几颗闪烁的残星让我们自己深思，青春易逝，好比东逝的水—去不复还。</p><p>  青春是属于我们的，是人生最最美好的时光。我们应该好好把握住现在象牙塔的点点滴滴。大学对于我们来说很重要，这里充满了好奇、机遇和挑战。当我懵懵懂懂的走过了两年才突然发现原来大学是这样的，每个人有不同的选择，有不同的理想，也有不同的人生。但是无论怎样都是一个博学的过程，学做人，学知识，学生活..…...春是疯狂的，是充满激情的，是奋斗的，最重要的是我们要坚定我们的梦想，为了梦想付出一切，为了梦想坚持到底，这才是真正的青春。青春的梦想就是黑夜里的灯塔在我们迷茫时给予我们方向，就是力量的源泉在我们身陷逆境时给予我们最大的动力，就是爱的港湾在我们屡次失败时给予我们受伤的心灵以安慰。因此无论何时何地，都不能忘却心里坚守的那份沉甸甸的梦想。</p><p>   青春的梦想很简单，可能是梦想成为学习的佼佼者让GPA无限趋于4.0，可能是梦想成为学生工作的杰出者当上主席为自己的从政事业奠定基础，也可能是梦想成为运动场上的超级明星拥有大量的球迷粉丝，也可能是梦想成为职场达人，面试无压力，就业有保障...….或许你觉得这些都算不上梦想，其实梦想并不分大小和轻重，不能说只有中国梦才算是梦想，梦想就是这样每个人有不同的定位，但都是值得去追逐的，去为之奋斗的。()拥有了梦想，就有了坚定的信念，海风再大海浪再大，也无法扼杀我们追逐胜利的信念。信念给我们坚持的勇气，勇气赐我们昂扬的斗志，斗志带我们摆脱厄运;拥有了梦想，就能化压力为动力，梦想会时刻在鞭策我们，鼓励我们，让我们审视自己，发现不足，奋力补救，让自己保持不懈的前进动力;拥有了梦想，我们就不会在迷茫的路上更加迷茫，我们就能在青春之歌复杂的五线谱中听到动人的旋律。</p><p>   我们是大学生，是祖国的未来，是民族复兴的脊梁，面对如此重任，怎么能不胸怀大志，坚定梦想，在青春的道路上奋斗。“恰同学少年，风华正茂，书生意气，挥斥方道。”青春是黄金时段，我们要以梦想为方向，扬帆起航，努力拼搏，给我们即将失去的青春以最好的结局。人因梦想而伟大，让我们一起奏响青春的梦想之歌，为各自的梦想努力进发吧!</p>','罗琳','upload/news_headportrait2.jpg'),(3,'2026-03-03 11:37:20','防汛排水应急演练','公元前一世纪，凯撒大帝率领他的军队抵达了英格兰，他决心要赢得这场战争，不管遇到什么情况都不会退却。为了让士兵们明白自己必胜的决心和信心，也为了断绝士兵们逃跑退缩的念头，凯撒命令士兵将运载他们的所有船只都烧毁。这使得军队的士气受到了莫大的鼓舞。后来他们获胜了','upload/news_picture3.jpg','<p>  公元前一世纪，凯撒大帝率领他的军队抵达了英格兰，他决心要赢得这场战争，不管遇到什么情况都不会退却。为了让士兵们明白自己必胜的决心和信心，也为了断绝士兵们逃跑退缩的念头，凯撒命令士兵将运载他们的所有船只都烧毁。这使得军队的士气受到了莫大的鼓舞。后来他们获胜了。</p><p>  很多人在处理重要问题的时候，总是喜欢把这些问题暂且搁置在一边，等以后再做。他们没有决定的勇气和魄力，总是在着手做事的时候想给自己留一条后路，以免没有出路。对于他们来说，退路就是出路。但是，事实证明，这样是不会有任何成就的。</p><p>背水一战、破釜沉舟的军队往往能获得胜利。同样，一个做事不留退路、一心向前的人，不管遇到什么困难和障碍，他都不会后退，因为他没有路可以退。而那些人在为自己准备退路的同时就是在后退，他们立志不坚，把精力和时间投入到退缩的准备上，这种人绝不会获得成功。</p><p>  一个人能否成功，关键在于他意志力的强弱。意志坚强的人不管遇到什么困难和障碍，都会百折不挠，想方设法地克服;意志薄弱的人一遇到麻烦，甚至在挫折还没有到来之前，他们就开始庸人自扰，彷徨失措，把精力都放在如何规避问题上，放在为自己铺设后路上。当困难一个接一个来时，他们就一步接一步后退，最后他们终将无路可退。</p><p>现实生活中，到处都充斥着这样的青年，他们富有上进心，希望有一番成就和作为，但是他们意志薄弱，没有必胜的决心，不敢破釜沉舟;他们始终左摇右摆，没有坚定的信念，一遇到挫折和困难，马上就缩回了进取的手和脚。这样的人，这样的心态，最后遭受失败也不足为奇。</p><p>   不给自己留后路，让自己没有回旋的余地，方能竭尽全力，锐意进取，就算遇到千万困难，也不会退缩，因为回头也没有路了，不如不顾一切地前进，还能找到一线希望。有了这样一种“拼命”和“豁出去”了的信念，才能彻彻底底地消除心中的恐惧、犹豫、胆怯。当一个人不给自己任何退路的时候，他就什么都不怕了，勇气、信心、热忱等从心底油然而生，到最后自然能“置之死地而后生”。</p><p>    面对严峻的问题和重要环节，周全而细致地考虑问题的各个方面也是应该的，但是过多地权衡，前怕狼后怕虎，一会儿这样一会儿那样，最终却还是原样，可以肯定地说，你不会有任何进展，甚至还会变得—塌糊涂。</p><p>出路和退路不是同义词，而是反义词，留退路就没有出路，因此，你应该只找出路，不留退路。大学生励志青春文章:培养积极的思维模式。</p>','周杰','upload/news_headportrait3.jpg'),(4,'2026-03-03 11:37:20','防汛应急演练','最近和几名大一的学生聊天，几名同学认为身边的人普遍都很迷茫，不知道该干什么，业余时间要么是对着电脑、要么是抱着手机刷微博。我问道:“为什么不找点事情做做，制定一个计划，哪怕是锻炼身体也好?4年也可以把身体锻炼得结实些。”当然，我也清楚，我的这些建议对他们来说，未必能有多大用。许多学生因为意志不坚定，没有老师的监督、逼迫，根本就无法做到','upload/news_picture4.jpg','<p>  最近和几名大一的学生聊天，几名同学认为身边的人普遍都很迷茫，不知道该干什么，业余时间要么是对着电脑、要么是抱着手机刷微博。我问道:“为什么不找点事情做做，制定一个计划，哪怕是锻炼身体也好?4年也可以把身体锻炼得结实些。”当然，我也清楚，我的这些建议对他们来说，未必能有多大用。许多学生因为意志不坚定，没有老师的监督、逼迫，根本就无法做到。</p><p>   这让我想到前段时间蹿红网络的“悔过励志帖”——《同学，我大四了》，作者回首自己的大学4年，他感叹投入精力“充其量不过40%”︰每天上网时间少则4个小时，多则10个小时;考试永远是画画重点，在高呼“60分万岁”中与奖学金无缘。作者借自己求职受挫，写帖子以警醒后来人，不要等毕业时再后悔，就业难不仅仅是大学、社会的问题，也是自身的问题。</p><p>  也许，这样的大学生不是一个两个，而是一个群体。然而，我总是怀疑这样的励志帖，甚至教师在课堂上苦口婆心地劝说，能对现实中的大学和大学生起到多大的影响和作用，很多时候恐怕只有“三分钟热度”的效应。毕竟，现实的窘境不是一天积累起来的，从小学到高中，学生们的学习都是被动地接受应试，隐藏着功利性的目的，也许从没有为主动学习感到过快乐，而在高中时代，有的教师甚至打出这样的励志宣言:等你考上大学，你就可以想干什么干什么了..…..乎，高中时代的目标是很清晰的，就是为了考上大学，而在一些高中生的眼里，大学甚至就好比是天堂，进了大学的门就可以放轻松了。</p><p> 此前，有很多声音都认为大学越来越像培训机构，功利性学习正在整个大学蔓延，考证热、过早地职业化都是大学功利性学习最好的表现形式。在这种批判的声音中，“培训机构”总有被贬低的意味，难与大学之学术思想殿堂的高雅相媲美。但是，在这种批判的背后，还有一个现实问题被遮蔽，那就是很多大学生对自己的学习、对大学生活没有任何目标。</p><p>暨南大学舆情研究中心曾就“当代广州大学生生活与思想现状”作过详细的问卷调查，其中，接受调查的广州高校在读本科生共有191份有效样本，就“读大学的原因”、“大学第一印象”、“专业选择首要因素”等问题制作问卷调查并进行分析。结果显示，在未来规划方面，73.3%的同学表示只有粗略的想法，并无非常明确的目标。</p><p>  如果说功利化的学习毕竟还有一个前进的目标，至少能体现出一种为了目标而奋斗的精神和奔头，而没有任何目标，漫无目的地混日子则更可怕，它体现的是一种虚无、意义的缺失。说实话，没有引导学生树立明确的奋斗目标、进而指引学生为之努力的大学，学生很难找到努力的方向，也找不到努力的意义，这还不如“培训机构”来得实在、来得有效用，至少，培训机构的目标很清晰，它能够给学生们一个实实在在看得见的效果，而没有任何目标、浑浑噩噩的大学生活，也许只会给很多学生带来悔过。</p><p>无论如何，混日子的大学生活是不可取的。一方面，高校应该在新生入学的时候，作好目标和方向的引导，甚至贯穿大学4年的学习过程;另一方面，还在迷途的大学生，应尽早为自己找个前进的方向，作好自我规划，对自己的未来和前途负责。</p>','谢伟','upload/news_headportrait4.jpg'),(5,'2026-03-03 11:37:20','突发停电应急演练','最坚强的人，是以宽容的态度面对自己缺点的人，而懦弱的人，则不敢面对自己的缺点，最终自暴自弃，葬送自己。只要有进取心，我们都能从失败的领域中，发现到达成功的途径;只要有自信心，我们身上的每一个缺陷，也都可以成为与众不同的优点','upload/news_picture5.jpg','<p>  最坚强的人，是以宽容的态度面对自己缺点的人，而懦弱的人，则不敢面对自己的缺点，最终自暴自弃，葬送自己。只要有进取心，我们都能从失败的领域中，发现到达成功的途径;只要有自信心，我们身上的每一个缺陷，也都可以成为与众不同的优点。</p><p>曾经有人特地赶赴日本，向三宅一生服装设计大师请教如何设计出独具一格的服装款式。三宅一生大师提出两个很有意思的观点:一是，设计的衣服，其实都是没有全部完成的，其余的创作空间，则是留给穿衣服的人去完成的;二是，选择布料时，会请厂商提供纺织、印染失败的布料，从这些“残次”的作品中寻找泉涌般的创作灵感，设计出最具独创性的作品。</p><p>这样一来，顾客才能穿出自己的风格，并使得同一件衣服，在不同的人身上，能有不同的效果。而且，以这样的概念设计出来的衣服，也不容易失败。正是因为这两个观点，三宅一生所设计的服装总是独一无二地能够引领世界潮流。</p><p>  在艺术家的眼中，任何事物都是创作的最好材料，不管是枯木还是残破的布料，对他们而言，都是最具生命力的事物，在他们手中都能画腐朽为神奇。</p><p>朽木也能精雕，更何况我们自己。那些看起来弯曲、盘旋、似乎毫无用处的木料，往往最终能成为艺术品的原材料，因为这种不同，才特别珍贵。花点心思，身上的缺点也能变成独特的优点，就像艺术家们一般，顺着曲折的木头，创造出与众不同、完美无缺的惊世杰作。</p><p>励志文章3:一生学习，成就一生无知的人并不是没有学问的人，而是不明了自己的人。当一个有学问的人信赖书本、知识和权威，借着它们而了解自己，那么他便是愚蠢的。了解是由自我认识而来，而自我认识乃是一个人明白他自己的整个心理过程。因此，教育的真正意义是自我了解，因为整个生活是汇聚于我们每个人的身心的最高“机密”。</p><p>   目前我们所谓的教育，只是由书本聚集见闻、知识，这是任何懂得阅读的人都办得到的。这种教育提供了一条巧妙的逃避自我之途，如同其他所有的逃避方式一样，它无可避免地制造出有增无减的苦难。冲突和混乱是由于我们和他人、事物、概念之间差错的关系而产生，除非我们了解此项关系而改变它，否则，知识的学习和堆砌，各种技能的获取，都只会将我们导向更深的混乱和毁灭。</p><p> 我们将子女送入学校，学习一些技能，并希望借此来带动整个家庭的长久繁荣，至少在家长们年老的时候有养老保险，有稳定的照顾。我们对孩子最急切的渴望，就是将他塑造成一个能在一个领域中出类拔萃之人，希望给予他一个安全的经济地位。物质的获得有时候并不难，然而，技术的训练能使我们了解自己吗?</p><p>虽然，懂得念书写字、学习土木工程或其他某种职业，是必需的，然而技术能给予我们了解生活的能力吗?技术，无疑是次要的;如果技术是我们惟一奋力以求的东西，那么我们就摒弃了生活中最主要的东西了。</p><p>    生活，是痛苦、喜悦、美、丑、爱等多种感受的综合，一旦我们将它整体地加以了解，那么这项了解在各方面都会创出它应有的技术。不过，相反的说法就不是真的了∶技术永远无法产生创造性的了解。</p><p>如果过分强调技术，我们便毁灭了人。磨练技能和效率，然而对生活却不了解，对思想、欲望的行踪不能领悟，只会使我们变得日益残暴无情，以致于触发战争，危害了我们肉体上的安全。由于我们的教育过重于单单培养技术，已经制造出许多科学家、数学家、造桥工程师、征服太空的人，但这些人了解生活的整体过程吗?一个专家能把生活本身完整地体验感受表达出来吗?或者他真的体验到生活了吗?有时候，当他不是专家时，反而更能直指生活的本质。一颗能够给予人辉煌一生的企图心，首先应当是一颗敏感的善良的热情的心，让我们对周围的一切保持孩童一样旺盛的好奇心。我们应当渴望了解新奇的事物，渴望探索未知的领域。只有在这种理念的支配下，我们才能不断地、孜孜以求地、乐此不疲地提升自己的认知和理解能力，改善自我，从而更接近成功的巅峰。</p>','刘强','upload/news_headportrait5.jpg'),(6,'2026-03-03 11:37:20','防盗窃应急演练','上天对每个老实人都是公平的，每个人每一天都是二十四个小时，每个人的所有时间都是一生;同时上天对每个老实人又是不公平的，给每一个人的时间不都是二十四个小时，给每一个人的所有时间不都是一生。这之间的区别就在于有无远大目标','upload/news_picture6.jpg','<p>  上天对每个老实人都是公平的，每个人每一天都是二十四个小时，每个人的所有时间都是一生;同时上天对每个老实人又是不公平的，给每一个人的时间不都是二十四个小时，给每一个人的所有时间不都是一生。这之间的区别就在于有无远大目标。</p><p>    有大目标的人，生活永远是积极的，他们会朝着自己的目标不断前进;没有大目标的老实人浑浑噩噩，不思进取，最后被生活淘汰。</p><p> 从前有个叫阿巴格的人生活在内蒙古草原上。有一次，年少的阿巴格和爸爸在草原上迷了路，阿巴格又累又怕，到最后快走不动了。爸爸就从兜里掏出五枚硬币，把一枚硬币埋在草地里，把其余四枚放在阿巴格的手上，说:“人生有五枚金币，童年、少年、青年、中年、老年各有一枚，你现在才用了一枚，就是埋在草地里的那一枚，你不能把五枚都扔在草原里，你要一点点地用，每一次都用出不同来，这样才不枉人生一世。今天我们一定要走出草原，你将来也一定要走出草原。世界很大，人活着，就要多走些地方，多看看，不要让你的金币没有用就扔掉。”在父亲的鼓励下，阿巴格走出了草原。长大后，阿巴格离开了家乡，成了一名十分优秀的船长。</p><p>  目标是与一个人的愿望相联系的，是对未来的一种设想，它往往和目前的行动不直接联系。但目标又不能脱离现实的生活，现实生活中的某些现象如果符合了个人的需要，与个人的世界观一致，这些现实的因素就会以个人目标的形式表现出来。目标总是对现实生活的重新加工，舍弃其中某些成分，又对某些因素给予强调的过程，但它必须以对客观规律的认识为基础，符合客观规律。</p><p> 能实现自己目标的老实人，对他个人而言，他是一个成功者，也是个幸福者。目标是成功的必要条件，虽然仅仅拥有目标，你不一定能取得成功;但是如果没有目标，成功对你而言就无从谈起。</p><p>远大的美好目标能吸引人努力为实现它而奋斗不止。</p>','宋琳','upload/news_headportrait6.jpg'),(7,'2026-03-03 11:37:20','危险品应急处置演练','自信是成功的前提，你拥有自信，就拥有成功的一半机会。相信自己是最棒的就一定会成就一定的事业。拥有自信的人之所以会心想事成、走向成功，是因为他们都有着巨大无比的潜能等着去开发;消极失败的心态之所以会使人怯弱无能、走向失败，是因为它使人放弃潜能的开发，让潜能在那里沉睡、白白浪费','upload/news_picture7.jpg','<p>自信是成功的前提，你拥有自信，就拥有成功的一半机会。相信自己是最棒的就一定会成就一定的事业。拥有自信的人之所以会心想事成、走向成功，是因为他们都有着巨大无比的潜能等着去开发;消极失败的心态之所以会使人怯弱无能、走向失败，是因为它使人放弃潜能的开发，让潜能在那里沉睡、白白浪费。</p><p>我们大家都知道的人大脑拥有140亿个脑细胞，但我们思维意识只利用了脑细胞的很少部分，如能将更多的脑细胞从睡眠中激活出来，人的思维意识将更加强大。如果我们都能充满自信，就能创造人间奇迹，亦能创造一个最好的自己。</p><p> 一个人相信自己是什么，就会是什么。一个人心里怎样想，就会成为怎样的人。这从心里学上讲是有一定的道理的。我们每一个人心里都有一幅心里蓝图，或是一幅自画像，有人称它为运作结果。如果你想象的是做最好的你，那么你就会在你内心的荧光屏上看到一个踌躇满志、不断进取、勇于开拓创新的自我。同时还会经常收到我做的很好，我以后还会做的更好之类的信息，这样你注定会成为一个最好的你。美国哲学家爱默生说:“人的一生正如他一天中所想的那样，你怎么想，怎么期待，就有怎样的人生。”美国有名的钢铁大王安德鲁·卡耐基就是一个充分发挥自己创造机会的楷模。他12岁时由英格兰移居美国，先是在一家纺织厂做工人，当时他的目标是“做全厂最出色的工人。”因为他经常这样想，以这样做，最终他实现了他的目标。后来命运有安排他当邮递员，他想的是怎样成为“全美最杰出的邮递员。”结果他的这一目标也实现了。他的一生总是根据自己所处的环境和地位塑造最佳的自己，他的座右铭就是“相信自己是最棒的。“</p><p>做一个最好的自己，不一定非要当什么“家”，也不一定非要出什么“名”，更不要与别人比高低、比大小。就像人的手指，有大有小，有长有短，他们各有所长，各有所短，你能说拇指比食指好吗?决定最好的你，既不是你拥有的物质财富的多少，也不是你身份的贵贱，关键是看你是否拥有实现自己理想的强烈愿望的程度，看你身上的潜力能否充分发挥。人们熟知的一些英雄模范，就是在平凡的工作岗位上充分发挥人的创新能力，做好自己身边的每一件小事，创造了做好的自己。</p><p>“塑造一个最好的自己”，这个目标人人都可以实现。你只意识到自己是大自然的一分子，坚信自己拥有“无限的能力”与“无限的可能”，这种坚定的信心能帮助你创造和谐的心理、生理韵律，建立起自己理想的自我形象，体现自己人格行为应该具有的魅力。</p>','吴敏','upload/news_headportrait7.jpg'),(8,'2026-03-03 11:37:20','拥挤踩踏应急处置演练','一段时间以前，一位在港的大陆学生，因为学业的压力、前途的渺茫等诸多原因，选择了自杀。在讨论和反思的潮流中，有一位毕业生在校内网匿名发表了自己的故事。他说，自己当年在学校也曾经面临绝境，一文不名。他选择了做“乞丐学生”，坚持着念完了课程。回忆的一些情节让我印象深刻，比如，平时偷偷住电梯间，蓬头垢面如乞丐;实在很饿，学校举办餐会的时候默默进场埋头大吃','upload/news_picture8.jpg','<p>  一段时间以前，一位在港的大陆学生，因为学业的压力、前途的渺茫等诸多原因，选择了自杀。在讨论和反思的潮流中，有一位毕业生在校内网匿名发表了自己的故事。他说，自己当年在学校也曾经面临绝境，一文不名。他选择了做“乞丐学生”，坚持着念完了课程。回忆的一些情节让我印象深刻，比如，平时偷偷住电梯间，蓬头垢面如乞丐;实在很饿，学校举办餐会的时候默默进场埋头大吃。</p><p>“峣峣者易折，皎皎者易污。”能够从内地高校到香港读书的学子，都是一些很优秀的年轻人。不知道曾经高居象牙塔的书生，怎样狠下心，咬牙面对那一个天渊般的落差，以及旁人的目光和议论。</p><p>  说到这里，很像一个《读者》式的励志故事。但是这种励志故事从来就不缺乏感动人的力量，因为虽然光明的尾巴不是人人都能够拥有，但是人人都有梦想，面对实现过程中的困难，其奋斗或者说挣扎，却常常和平凡如你我的人们相遇。</p><p>    《当幸福来敲门/The Pursuit of Happyness》就是这样偶然被看到，又感动了我的电影。黑人克里斯是一名普普通通的医疗器械推销员，妻子忍受不了经济上的压力离开了他，留下5岁的儿子克里斯托夫和他相依为命。克里斯银行账户里只剩下21块钱，因为没钱付房租，他和儿子被撵出了公寓。费尽周折，克里斯赢得了在一家着名股票投资公司实习的机会，但是实习期间没有薪水，而且最终只有一人可以成功进入公司。</p><p>    学妹曾经告诉我一个故事，让我每次想到都觉得莫名恐怖。她说，她硕士毕业去广东求职，一个中学要招几个老师，结果南来北往的硕士博士挤了快有一个礼堂。可想而知，竞争有多么残酷。看来，中外求职者都面临着同样的挑战。但是克里斯和许多“80后”的大学毕业生不同，他更加坚韧:为了节省时间，上班时候不喝水，以避免上厕所。以疯狂的速度给客户打电话，打完一个，直接按挂机键就拨下一个电话。白天，克里斯忍受着一次又一次被拒绝的失望，带着微笑在公司和客户之间穿梭。回家，则要带着儿子穿过污秽的街道，忍受房东的咆哮。</p><p>    终于，交不起房租的父子俩流落街头。克里斯和儿子在午夜地铁里相对无言，儿子不能理解为什么不能回家住，爸爸却开始玩游戏:“我们通过时光机，到达古代了!”儿子立刻兴奋地配合起来，环顾左右。父子俩在“恐龙”的追杀下，逃到了一个“山洞”里，“山洞”是什么呢，其实是一间男厕所。克里斯搂着熟睡的儿子，坐靠在厕所的墙面。午夜的灯光很惨白，这个消瘦的、营养不良的父亲，默默地流下了泪水。</p><p>    父子俩依旧为了幸福到来而努力。他们开始住收容所，面对有限的床位，这个奔跑起来像猎豹一样的人，有时候得把草原上的爆发力运用到打架上面来。儿子在简陋的收容所床上睡着了，父亲还在埋头修理推销的医疗器械，或者翻那本厚厚的笔试全书。</p><p>   钱包磨损得厉害，而且，太瘪了，每张钱都很熟悉。老板要借5块钱，犹豫再三，摩挚着纸币，最终还是把钱送了出去。卖血。鲜血在塑料袋里面渗开，那是一个男人所能奉献的最后。拿着卖血的钱，克里斯仍然去买电子元件。一点点的希望，都要去坚持。</p><p>对于父母，最心酸的事儿是什么呢?就是子女的一点可怜的愿望得不到满足。克里斯托夫的惟一的玩偶“美国英雄”，在一次挤车的过程中掉到了地上。5岁的男孩悲伤欲绝，克里斯坚硬的表情下，读出的是面对困难的凶狠和惨痛。但是，无论多么深切的无望，都没有摧毁父子间的亲情与他们的信念，他们相信幸福总会落到自己的身上。“你是个好爸爸”，克里斯托夫跟着爸爸四处流浪，可是孩子的心灵，衡量的砝码和天使是—样的。</p><p>  克里斯最终成为了投资公司的员工，看似冷漠的白人老板们，此时显出他们的些微温情。他忍住了泪水，颤抖着拿起自己的物品，走入了茫茫人海。在熙熙攘攘的人群中间，克里斯举起手，为自己鼓掌，那无声的，一下下重重的掌声，是在为自己喝彩。其实，克里斯托夫的“美国英雄”并没有失落。</p><p>  这是一个非常典型的“美国梦”:一个人通过自己的努力，可以实现自己的梦想，幸福，会来敲门。很多人往往会关注对于梦想的树立，而往往忽略过程的艰辛。特别是，当面对一个看似无望的现实的时候，有多少人会坚持，多少人会放弃呢?生活总是在不断地修正，并且提醒我们，顺应大潮的人总是较有可能抵达成功的彼岸。可是，确实是有些人，愿意逆流而上。我相信，这是导演对于逆行者的一点鼓励。</p><p>那个香港的匿名毕业生后来博士毕业，找到了一份不错的工作，有了漂亮的妻子和可爱的孩子。这个强人在帖子里说，有什么坚持不下来的呢?只要有梦想</p>','何敏','upload/news_headportrait8.jpg'),(9,'2026-03-03 11:48:47','发布公告信息','你想要的生活，需要自己去争取，努力的意义，是让自己有更多选择。\n保持学习的热情，保持对世界的好奇，人生的精彩，永远在路上。\n勇敢去尝试，去突破，哪怕只是小小的一步，也能离梦想更近一点。\n格局决定结局，眼界决定境界，放宽心，才能看到更广阔的世界。\n把每一次挑战都当作成长的机会，全力以赴，才能不负时光。\n自律的背后，是自由和底气，坚持下去，你会感谢现在努力的自己。','upload/1772538517172_15.png','<p>你想要的生活，需要自己去争取，努力的意义，是让自己有更多选择。</p><p>保持学习的热情，保持对世界的好奇，人生的精彩，永远在路上。</p><p>勇敢去尝试，去突破，哪怕只是小小的一步，也能离梦想更近一点。</p><p>格局决定结局，眼界决定境界，放宽心，才能看到更广阔的世界。</p><p>把每一次挑战都当作成长的机会，全力以赴，才能不负时光。</p><p>自律的背后，是自由和底气，坚持下去，你会感谢现在努力的自己。</p>','管理员','');
/*!40000 ALTER TABLE `news` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `popupremind`
--

DROP TABLE IF EXISTS `popupremind`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `popupremind` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `userid` bigint(20) NOT NULL COMMENT '发布人id',
  `role` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '角色',
  `title` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '标题',
  `type` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '个人' COMMENT '类型',
  `brief` longtext COLLATE utf8mb4_unicode_ci COMMENT '简介',
  `content` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '内容',
  `remindtime` datetime DEFAULT NULL COMMENT '提醒时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=15 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='弹窗提醒';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `popupremind`
--

LOCK TABLES `popupremind` WRITE;
/*!40000 ALTER TABLE `popupremind` DISABLE KEYS */;
INSERT INTO `popupremind` VALUES (9,'2026-03-03 11:49:38',1,'','巡逻任务开始提醒','全局','巡逻任务开始提醒','<p>巡逻任务开始提醒</p>','2026-03-03 19:49:31'),(10,'2026-03-03 11:51:16',1772538069561,NULL,'知识学习','个人','审核通过','你提交的“知识学习”申请审核通过','2026-03-03 19:51:17'),(11,'2026-03-03 11:55:35',1772538069561,NULL,'事件上报','个人','审核通过','你提交的“事件上报”申请审核通过','2026-03-03 19:55:35'),(12,'2026-03-03 11:56:09',1772538069561,NULL,'巡查打卡','个人','审核通过','你提交的“巡查打卡”申请审核通过','2026-03-03 19:56:09'),(13,'2026-03-03 11:56:27',1772538069561,NULL,'投诉与建议','个人','审核通过','你提交的“投诉与建议”申请审核通过','2026-03-03 19:56:27'),(14,'2026-03-03 12:01:56',1772538112940,NULL,'任务完成','个人','审核通过','你提交的“任务完成”申请审核通过','2026-03-03 20:01:56');
/*!40000 ALTER TABLE `popupremind` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `renwuwancheng`
--

DROP TABLE IF EXISTS `renwuwancheng`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `renwuwancheng` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `renwubianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '任务编号',
  `xunluoluxian` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '巡逻路线',
  `renwufengmian` longtext COLLATE utf8mb4_unicode_ci COMMENT '任务封面',
  `renwushijian` date DEFAULT NULL COMMENT '任务时间',
  `wanchengshijian` date DEFAULT NULL COMMENT '完成时间',
  `renwujieguo` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '任务结果',
  `beizhu` longtext COLLATE utf8mb4_unicode_ci COMMENT '备注',
  `anbaozhanghao` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '安保账号',
  `anbaoxingming` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '安保姓名',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='任务完成';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `renwuwancheng`
--

LOCK TABLES `renwuwancheng` WRITE;
/*!40000 ALTER TABLE `renwuwancheng` DISABLE KEYS */;
INSERT INTO `renwuwancheng` VALUES (1,'2026-03-03 11:37:20','任务编号1','巡逻路线1','upload/renwuwancheng_学生公寓安全巡查1.jpg,upload/renwuwancheng_学生公寓安全巡查2.jpg,upload/renwuwancheng_学生公寓安全巡查3.jpg','2026-03-03','2026-03-03','线路正常','备注1','106','陈明','是',''),(2,'2026-03-03 11:37:20','任务编号2','巡逻路线2','upload/renwuwancheng_运动场地设施巡查1.jpg,upload/renwuwancheng_运动场地设施巡查2.jpg,upload/renwuwancheng_运动场地设施巡查3.jpg','2026-03-03','2026-03-03','线路正常','备注2','101','王明','是',''),(3,'2026-03-03 11:37:20','任务编号3','巡逻路线3','upload/renwuwancheng_校园门禁秩序巡查1.jpg,upload/renwuwancheng_校园门禁秩序巡查2.jpg,upload/renwuwancheng_校园门禁秩序巡查3.jpg','2026-03-03','2026-03-03','线路正常','备注3','102','张雨','是',''),(4,'2026-03-03 11:37:20','任务编号4','巡逻路线4','upload/renwuwancheng_图书馆安全巡查1.jpg,upload/renwuwancheng_图书馆安全巡查2.jpg,upload/renwuwancheng_图书馆安全巡查3.jpg','2026-03-03','2026-03-03','线路正常','备注4','105','王静','是',''),(5,'2026-03-03 11:37:20','任务编号5','巡逻路线5','upload/renwuwancheng_消防设施专项巡查1.jpg,upload/renwuwancheng_消防设施专项巡查2.jpg,upload/renwuwancheng_消防设施专项巡查3.jpg','2026-03-03','2026-03-03','线路正常','备注5','107','刘芳','是',''),(6,'2026-03-03 11:37:20','任务编号6','巡逻路线6','upload/renwuwancheng_食堂卫生安全巡查1.jpg,upload/renwuwancheng_食堂卫生安全巡查2.jpg,upload/renwuwancheng_食堂卫生安全巡查3.jpg','2026-03-03','2026-03-03','线路正常','备注6','104','李军','是',''),(7,'2026-03-03 11:37:20','任务编号7','巡逻路线7','upload/renwuwancheng_监控设备运行巡查1.jpg,upload/renwuwancheng_监控设备运行巡查2.jpg,upload/renwuwancheng_监控设备运行巡查3.jpg','2026-03-03','2026-03-03','线路正常','备注7','103','王强','是',''),(8,'2026-03-03 11:37:20','任务编号8','巡逻路线8','upload/renwuwancheng_校园周边安全巡查1.jpg,upload/renwuwancheng_校园周边安全巡查2.jpg,upload/renwuwancheng_校园周边安全巡查3.jpg','2026-03-03','2026-03-03','线路正常','备注8','108','刘洋','是',''),(9,'2026-03-03 11:58:52','1772538332271','发布巡逻任务','upload/1772538350679_742.jpg','2026-03-03','2026-03-03','线路异常','<p>线路有异常</p>','11','李四','是','审核通过任务完成，并回复异常处理结果');
/*!40000 ALTER TABLE `renwuwancheng` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `shebeileixing`
--

DROP TABLE IF EXISTS `shebeileixing`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `shebeileixing` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `shebeileixing` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '设备类型',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='设备类型';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `shebeileixing`
--

LOCK TABLES `shebeileixing` WRITE;
/*!40000 ALTER TABLE `shebeileixing` DISABLE KEYS */;
INSERT INTO `shebeileixing` VALUES (1,'2026-03-03 11:37:20','高清枪机'),(2,'2026-03-03 11:37:20','高清枪机'),(3,'2026-03-03 11:37:20','半球摄像机'),(4,'2026-03-03 11:37:20','红外摄像机'),(5,'2026-03-03 11:37:20','高清枪机'),(6,'2026-03-03 11:37:20','高清枪机'),(7,'2026-03-03 11:37:20','红外摄像机'),(8,'2026-03-03 11:37:20','高清球机'),(9,'2026-03-03 11:46:19','添加设备类型');
/*!40000 ALTER TABLE `shebeileixing` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `shebeixunjian`
--

DROP TABLE IF EXISTS `shebeixunjian`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `shebeixunjian` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `shebeibianhao` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '设备编号',
  `shebeimingcheng` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '设备名称',
  `shebeileixing` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '设备类型',
  `anzhuangweizhi` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '安装位置',
  `jiankongtupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '监控图片',
  `xunjianshijian` datetime NOT NULL COMMENT '巡检时间',
  `xunjianshebeizhuangtai` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '巡检设备状态',
  `xunjianneirong` longtext COLLATE utf8mb4_unicode_ci COMMENT '巡检内容',
  `yichangmiaoshu` longtext COLLATE utf8mb4_unicode_ci COMMENT '异常描述',
  `anbaozhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '安保账号',
  `anbaoxingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '安保姓名',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='设备巡检';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `shebeixunjian`
--

LOCK TABLES `shebeixunjian` WRITE;
/*!40000 ALTER TABLE `shebeixunjian` DISABLE KEYS */;
INSERT INTO `shebeixunjian` VALUES (1,'2026-03-03 11:37:20','14','学生公寓3号楼楼下监控','高清枪机','学校东门小巷','upload/shebeixunjian_安讯士AxisQ9216-LV8MP多传感器摄像机1.jpg,upload/shebeixunjian_安讯士AxisQ9216-LV8MP多传感器摄像机2.jpg,upload/shebeixunjian_安讯士AxisQ9216-LV8MP多传感器摄像机3.jpg','2022-02-28 17:16:48','正常','安装于学生公寓3号楼楼下覆盖楼下活动区域','转向与悬挂检修','106','陈明'),(2,'2026-03-03 11:37:20','18','食堂后厨门口监控','高清枪机','女生宿舍302室','upload/shebeixunjian_大华DH-HFW2831T-ZAS-I2800万4G太阳能球机1.jpg,upload/shebeixunjian_大华DH-HFW2831T-ZAS-I2800万4G太阳能球机2.jpg,upload/shebeixunjian_大华DH-HFW2831T-ZAS-I2800万4G太阳能球机3.jpg','2023-01-03 08:12:45','正常','安装于食堂后厨门口负责后厨人员进出及卫生监控','定期检查底盘与轮胎','101','王明'),(3,'2026-03-03 11:37:20','6','食堂一楼就餐区监控','半球摄像机','学校第一食堂','upload/shebeixunjian_乔安JA-C7360°全景摄像头1.jpg,upload/shebeixunjian_乔安JA-C7360°全景摄像头2.jpg,upload/shebeixunjian_乔安JA-C7360°全景摄像头3.jpg','2025-07-25 07:38:56','正常','安装于食堂一楼就餐区负责就餐区域秩序监控','全面车况检测','102','张雨'),(4,'2026-03-03 11:37:20','9','学生公寓2号楼楼道监控','红外摄像机','高三教学楼3楼走廊','upload/shebeixunjian_萤石CS-C6Wi-4G云台机1.jpg,upload/shebeixunjian_萤石CS-C6Wi-4G云台机2.jpg,upload/shebeixunjian_萤石CS-C6Wi-4G云台机3.jpg','2025-08-23 13:41:26','正常','安装于学生公寓2号楼各楼层楼道夜间清晰监控','制动系统深度保养','105','王静'),(5,'2026-03-03 11:37:20','5','校园主干道东段监控','高清枪机','体育器材室','upload/shebeixunjian_乔安JA-C94G太阳能球机1.jpg,upload/shebeixunjian_乔安JA-C94G太阳能球机2.jpg,upload/shebeixunjian_乔安JA-C94G太阳能球机3.jpg','2022-04-08 16:27:50','正常','安装于校园主干道东段覆盖道路通行情况','检查空调与电路','107','刘芳'),(6,'2026-03-03 11:37:20','1','一号教学楼走廊监控','高清枪机','校园贴吧','upload/shebeixunjian_大华DH-IPC-HDW2831T-S-I2400万全彩夜视筒机1.jpg,upload/shebeixunjian_大华DH-IPC-HDW2831T-S-I2400万全彩夜视筒机2.jpg,upload/shebeixunjian_大华DH-IPC-HDW2831T-S-I2400万全彩夜视筒机3.jpg','2022-09-10 15:19:42','正常','安装于一号教学楼一楼走廊负责走廊区域实时监控','重点维护制动系统','104','李军'),(7,'2026-03-03 11:37:20','4','二号实验楼楼梯间监控','红外摄像机','微信朋友圈','upload/shebeixunjian_萤石CS-CV310-A0-8B4WFR4G双摄全景鹰眼摄像头1.jpg,upload/shebeixunjian_萤石CS-CV310-A0-8B4WFR4G双摄全景鹰眼摄像头2.jpg,upload/shebeixunjian_萤石CS-CV310-A0-8B4WFR4G双摄全景鹰眼摄像头3.jpg','2025-08-30 18:07:51','正常','安装于二号实验楼各楼层楼梯间夜间可正常监控','轮胎与悬挂系统维护','103','王强'),(8,'2026-03-03 11:37:20','3','学生公寓1号楼门口监控','高清球机','化学实验室','upload/shebeixunjian_华为智选小豚当家T53K双摄版摄像头1.jpg,upload/shebeixunjian_华为智选小豚当家T53K双摄版摄像头2.jpg,upload/shebeixunjian_华为智选小豚当家T53K双摄版摄像头3.jpg','2024-09-02 15:47:31','正常','安装于学生公寓1号楼一楼入口负责门口人员进出监控','发动机与油路检查','108','刘洋'),(9,'2026-03-03 11:59:23','1772538385241','添加设备信息','添加设备类型','操场','upload/1772538443321_362.jpg','2026-03-03 19:59:05','正常','<p>设备巡检</p>','<p>无异常</p>','11','李四'),(10,'2026-03-03 11:59:41','3','学生公寓1号楼门口监控','高清球机','化学实验室','upload/jiankongshebei_华为智选小豚当家T53K双摄版摄像头1.jpg,upload/jiankongshebei_华为智选小豚当家T53K双摄版摄像头2.jpg,upload/jiankongshebei_华为智选小豚当家T53K双摄版摄像头3.jpg','2026-03-03 19:59:27','故障','<p>设备不通电</p>','<p>设备不通电</p>','11','李四');
/*!40000 ALTER TABLE `shebeixunjian` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `shijianfenpei`
--

DROP TABLE IF EXISTS `shijianfenpei`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `shijianfenpei` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `shijianmingcheng` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '事件名称',
  `shijianleixing` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '事件类型',
  `xianchangtupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '现场图片',
  `shijianmiaoshu` longtext COLLATE utf8mb4_unicode_ci COMMENT '事件描述',
  `shangbaoshijian` date DEFAULT NULL COMMENT '上报时间',
  `chulizhuangtai` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '处理状态',
  `fenpeishijian` date DEFAULT NULL COMMENT '分配时间',
  `xueshengxuehao` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生学号',
  `xueshengxingming` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生姓名',
  `anbaozhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '安保账号',
  `anbaoxingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '安保姓名',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='事件分配';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `shijianfenpei`
--

LOCK TABLES `shijianfenpei` WRITE;
/*!40000 ALTER TABLE `shijianfenpei` DISABLE KEYS */;
INSERT INTO `shijianfenpei` VALUES (1,'2026-03-03 11:37:20','宿舍违规使用大功率电器','用电安全','upload/shijianfenpei_宿舍违规使用大功率电器1.jpg,upload/shijianfenpei_宿舍违规使用大功率电器2.jpg,upload/shijianfenpei_宿舍违规使用大功率电器3.jpg','宿舍内违规使用电煮锅，触发宿舍用电预警系统','2026-03-03','已处理','2026-03-03','008','黄晓彤','106','陈明'),(2,'2026-03-03 11:37:20','教学楼消防通道堵塞','消防安全','upload/shijianfenpei_教学楼消防通道堵塞1.jpg,upload/shijianfenpei_教学楼消防通道堵塞2.jpg,upload/shijianfenpei_教学楼消防通道堵塞3.jpg','课间发现教学楼消防通道被杂物堵塞，影响应急疏散','2026-03-03','已处理','2026-03-03','007','周雪','101','王明'),(3,'2026-03-03 11:37:20','校园电动车违规充电','治安安全','upload/shijianfenpei_校园电动车违规充电1.jpg,upload/shijianfenpei_校园电动车违规充电2.jpg,upload/shijianfenpei_校园电动车违规充电3.jpg','有学生私拉电线给电动车充电，存在触电起火风险','2026-03-03','已处理','2026-03-03','006','高雪','102','张雨'),(4,'2026-03-03 11:37:20','体育课篮球运动扭伤','运动安全','upload/shijianfenpei_体育课篮球运动扭伤1.jpg,upload/shijianfenpei_体育课篮球运动扭伤2.jpg,upload/shijianfenpei_体育课篮球运动扭伤3.jpg','学生打篮球时落地不稳，脚踝急性扭伤','2026-03-03','已处理','2026-03-03','002','朱琳','105','王静'),(5,'2026-03-03 11:37:20','课间楼道追逐打闹摔伤','人身安全','upload/shijianfenpei_课间楼道追逐打闹摔伤1.jpg,upload/shijianfenpei_课间楼道追逐打闹摔伤2.jpg,upload/shijianfenpei_课间楼道追逐打闹摔伤3.jpg','两名学生课间追逐碰撞摔倒，导致轻微擦伤','2026-03-03','已处理','2026-03-03','003','陈浩','107','刘芳'),(6,'2026-03-03 11:37:20','操场健身器材损坏','设施安全','upload/shijianfenpei_操场健身器材损坏1.jpg,upload/shijianfenpei_操场健身器材损坏2.jpg,upload/shijianfenpei_操场健身器材损坏3.jpg','单杠连接处螺丝松动，器材晃动存在坠落风险','2026-03-03','已处理','2026-03-03','005','刘浩然','104','李军'),(7,'2026-03-03 11:37:20','化学实验室酒精泄漏','实验室安全','upload/shijianfenpei_化学实验室酒精泄漏1.jpg,upload/shijianfenpei_化学实验室酒精泄漏2.jpg,upload/shijianfenpei_化学实验室酒精泄漏3.jpg','实验操作失误导致少量酒精泄漏，无人员受伤','2026-03-03','已处理','2026-03-03','004','李思远','103','王强'),(8,'2026-03-03 11:37:20','校门口私家车违规停靠','交通安全','upload/shijianfenpei_校门口私家车违规停靠1.jpg,upload/shijianfenpei_校门口私家车违规停靠2.jpg,upload/shijianfenpei_校门口私家车违规停靠3.jpg','放学时段私家车违规停靠校门口，阻碍交通通行','2026-03-03','已处理','2026-03-03','001','刘芳','108','刘洋'),(9,'2026-03-03 11:55:43','校园运动会摔伤','运动安全','upload/1772538801304_43.jpg','<p>受伤了</p>','2026-03-03','已处理','2026-03-03','22','张三','11','李四');
/*!40000 ALTER TABLE `shijianfenpei` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `shijianjilu`
--

DROP TABLE IF EXISTS `shijianjilu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `shijianjilu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `shijianmingcheng` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '事件名称',
  `shijianleixing` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '事件类型',
  `xianchangtupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '现场图片',
  `shijianmiaoshu` longtext COLLATE utf8mb4_unicode_ci COMMENT '事件描述',
  `shangbaoshijian` date DEFAULT NULL COMMENT '上报时间',
  `chulishijian` datetime DEFAULT NULL COMMENT '处理时间',
  `chulijieguo` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '处理结果',
  `chulineirong` longtext COLLATE utf8mb4_unicode_ci COMMENT '处理内容',
  `xueshengxuehao` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生学号',
  `xueshengxingming` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生姓名',
  `anbaozhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '安保账号',
  `anbaoxingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '安保姓名',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='事件记录';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `shijianjilu`
--

LOCK TABLES `shijianjilu` WRITE;
/*!40000 ALTER TABLE `shijianjilu` DISABLE KEYS */;
INSERT INTO `shijianjilu` VALUES (1,'2026-03-03 11:37:20','宿舍违规使用大功率电器','用电安全','upload/shijianjilu_宿舍违规使用大功率电器1.jpg,upload/shijianjilu_宿舍违规使用大功率电器2.jpg,upload/shijianjilu_宿舍违规使用大功率电器3.jpg','宿舍内违规使用电煮锅，触发宿舍用电预警系统','2026-03-03','2026-03-03 19:37:20','已完成','没收违规电器，对宿舍全员开展用电安全宣讲','008','黄晓彤','106','陈明'),(2,'2026-03-03 11:37:20','教学楼消防通道堵塞','消防安全','upload/shijianjilu_教学楼消防通道堵塞1.jpg,upload/shijianjilu_教学楼消防通道堵塞2.jpg,upload/shijianjilu_教学楼消防通道堵塞3.jpg','课间发现教学楼消防通道被杂物堵塞，影响应急疏散','2026-03-03','2026-03-03 19:37:20','已完成','立即组织后勤人员清理杂物，张贴警示标识，排查全楼通道','007','周雪','101','王明'),(3,'2026-03-03 11:37:20','校园电动车违规充电','治安安全','upload/shijianjilu_校园电动车违规充电1.jpg,upload/shijianjilu_校园电动车违规充电2.jpg,upload/shijianjilu_校园电动车违规充电3.jpg','有学生私拉电线给电动车充电，存在触电起火风险','2026-03-03','2026-03-03 19:37:20','已完成','没收违规插线板，对学生进行安全教育，规范充电区域管理','006','高雪','102','张雨'),(4,'2026-03-03 11:37:20','体育课篮球运动扭伤','运动安全','upload/shijianjilu_体育课篮球运动扭伤1.jpg,upload/shijianjilu_体育课篮球运动扭伤2.jpg,upload/shijianjilu_体育课篮球运动扭伤3.jpg','学生打篮球时落地不稳，脚踝急性扭伤','2026-03-03','2026-03-03 19:37:20','已完成','体育老师现场冰敷处理，护送校医室进一步诊治','002','朱琳','105','王静'),(5,'2026-03-03 11:37:20','课间楼道追逐打闹摔伤','人身安全','upload/shijianjilu_课间楼道追逐打闹摔伤1.jpg,upload/shijianjilu_课间楼道追逐打闹摔伤2.jpg,upload/shijianjilu_课间楼道追逐打闹摔伤3.jpg','两名学生课间追逐碰撞摔倒，导致轻微擦伤','2026-03-03','2026-03-03 19:37:20','已完成','校医现场包扎处理，对学生进行行为安全教育','003','陈浩','107','刘芳'),(6,'2026-03-03 11:37:20','操场健身器材损坏','设施安全','upload/shijianjilu_操场健身器材损坏1.jpg,upload/shijianjilu_操场健身器材损坏2.jpg,upload/shijianjilu_操场健身器材损坏3.jpg','单杠连接处螺丝松动，器材晃动存在坠落风险','2026-03-03','2026-03-03 19:37:20','已完成','联系维修人员紧固螺丝，暂停使用并设置警示围栏','005','刘浩然','104','李军'),(7,'2026-03-03 11:37:20','化学实验室酒精泄漏','实验室安全','upload/shijianjilu_化学实验室酒精泄漏1.jpg,upload/shijianjilu_化学实验室酒精泄漏2.jpg,upload/shijianjilu_化学实验室酒精泄漏3.jpg','实验操作失误导致少量酒精泄漏，无人员受伤','2026-03-03','2026-03-03 19:37:20','已完成','关闭通风设备，用干布擦拭清理，开展实验安全再培训','004','李思远','103','王强'),(8,'2026-03-03 11:37:20','校门口私家车违规停靠','交通安全','upload/shijianjilu_校门口私家车违规停靠1.jpg,upload/shijianjilu_校门口私家车违规停靠2.jpg,upload/shijianjilu_校门口私家车违规停靠3.jpg','放学时段私家车违规停靠校门口，阻碍交通通行','2026-03-03','2026-03-03 19:37:20','已完成','安保人员疏导车辆，划定临时停靠区域，加强值守','001','刘芳','108','刘洋'),(9,'2026-03-03 11:57:40','校园运动会摔伤','运动安全','upload/1772538801304_43.jpg','<p>受伤了</p>','2026-03-03','2026-03-03 19:57:27','已完成','<p>已处理完好</p>','22','张三','11','李四');
/*!40000 ALTER TABLE `shijianjilu` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `shijianleixing`
--

DROP TABLE IF EXISTS `shijianleixing`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `shijianleixing` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `shijianleixing` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '事件类型',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='事件类型';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `shijianleixing`
--

LOCK TABLES `shijianleixing` WRITE;
/*!40000 ALTER TABLE `shijianleixing` DISABLE KEYS */;
INSERT INTO `shijianleixing` VALUES (1,'2026-03-03 11:37:19','用电安全'),(2,'2026-03-03 11:37:19','消防安全'),(3,'2026-03-03 11:37:19','治安安全'),(4,'2026-03-03 11:37:19','运动安全'),(5,'2026-03-03 11:37:19','人身安全'),(6,'2026-03-03 11:37:19','设施安全'),(7,'2026-03-03 11:37:19','实验室安全'),(8,'2026-03-03 11:37:19','交通安全'),(9,'2026-03-03 11:45:05','添加事件类型');
/*!40000 ALTER TABLE `shijianleixing` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `shijianshangbao`
--

DROP TABLE IF EXISTS `shijianshangbao`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `shijianshangbao` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `shijianmingcheng` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '事件名称',
  `shijianleixing` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '事件类型',
  `xianchangtupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '现场图片',
  `shijianmiaoshu` longtext COLLATE utf8mb4_unicode_ci COMMENT '事件描述',
  `shipin` longtext COLLATE utf8mb4_unicode_ci COMMENT '视频',
  `yuyin` longtext COLLATE utf8mb4_unicode_ci COMMENT '语音',
  `shangbaoshijian` date DEFAULT NULL COMMENT '上报时间',
  `xueshengxuehao` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生学号',
  `xueshengxingming` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生姓名',
  `jifen` double DEFAULT NULL COMMENT '获得积分',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  `longitude` double DEFAULT NULL COMMENT '经度',
  `latitude` double DEFAULT NULL COMMENT '纬度',
  `fulladdress` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '地址',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='事件上报';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `shijianshangbao`
--

LOCK TABLES `shijianshangbao` WRITE;
/*!40000 ALTER TABLE `shijianshangbao` DISABLE KEYS */;
INSERT INTO `shijianshangbao` VALUES (1,'2026-03-03 11:37:20','宿舍违规使用大功率电器','用电安全','upload/shijianshangbao_宿舍违规使用大功率电器1.jpg,upload/shijianshangbao_宿舍违规使用大功率电器2.jpg,upload/shijianshangbao_宿舍违规使用大功率电器3.jpg','宿舍内违规使用电煮锅，触发宿舍用电预警系统','','','2025-08-05','008','黄晓彤',150,'是','',1,1,'宇宙银河系地球1号'),(2,'2026-03-03 11:37:20','教学楼消防通道堵塞','消防安全','upload/shijianshangbao_教学楼消防通道堵塞1.jpg,upload/shijianshangbao_教学楼消防通道堵塞2.jpg,upload/shijianshangbao_教学楼消防通道堵塞3.jpg','课间发现教学楼消防通道被杂物堵塞，影响应急疏散','','','2022-09-10','007','周雪',115,'是','',2,2,'宇宙银河系地球2号'),(3,'2026-03-03 11:37:20','校园电动车违规充电','治安安全','upload/shijianshangbao_校园电动车违规充电1.jpg,upload/shijianshangbao_校园电动车违规充电2.jpg,upload/shijianshangbao_校园电动车违规充电3.jpg','有学生私拉电线给电动车充电，存在触电起火风险','','','2022-05-18','006','高雪',82,'是','',3,3,'宇宙银河系地球3号'),(4,'2026-03-03 11:37:20','体育课篮球运动扭伤','运动安全','upload/shijianshangbao_体育课篮球运动扭伤1.jpg,upload/shijianshangbao_体育课篮球运动扭伤2.jpg,upload/shijianshangbao_体育课篮球运动扭伤3.jpg','学生打篮球时落地不稳，脚踝急性扭伤','','','2023-04-27','002','朱琳',171,'是','',4,4,'宇宙银河系地球4号'),(5,'2026-03-03 11:37:20','课间楼道追逐打闹摔伤','人身安全','upload/shijianshangbao_课间楼道追逐打闹摔伤1.jpg,upload/shijianshangbao_课间楼道追逐打闹摔伤2.jpg,upload/shijianshangbao_课间楼道追逐打闹摔伤3.jpg','两名学生课间追逐碰撞摔倒，导致轻微擦伤','','','2023-04-10','003','陈浩',134,'是','',5,5,'宇宙银河系地球5号'),(6,'2026-03-03 11:37:20','操场健身器材损坏','设施安全','upload/shijianshangbao_操场健身器材损坏1.jpg,upload/shijianshangbao_操场健身器材损坏2.jpg,upload/shijianshangbao_操场健身器材损坏3.jpg','单杠连接处螺丝松动，器材晃动存在坠落风险','','','2023-07-11','005','刘浩然',69,'是','',6,6,'宇宙银河系地球6号'),(7,'2026-03-03 11:37:20','化学实验室酒精泄漏','实验室安全','upload/shijianshangbao_化学实验室酒精泄漏1.jpg,upload/shijianshangbao_化学实验室酒精泄漏2.jpg,upload/shijianshangbao_化学实验室酒精泄漏3.jpg','实验操作失误导致少量酒精泄漏，无人员受伤','','','2023-02-25','004','李思远',52,'是','',7,7,'宇宙银河系地球7号'),(8,'2026-03-03 11:37:20','校门口私家车违规停靠','交通安全','upload/shijianshangbao_校门口私家车违规停靠1.jpg,upload/shijianshangbao_校门口私家车违规停靠2.jpg,upload/shijianshangbao_校门口私家车违规停靠3.jpg','放学时段私家车违规停靠校门口，阻碍交通通行','','','2022-05-18','001','刘芳',144,'是','',8,8,'宇宙银河系地球8号'),(9,'2026-03-03 11:54:00','校园运动会摔伤','运动安全','upload/1772538801304_43.jpg','<p>受伤了</p>','upload/1772538804953_794.mp4','upload/1772538812795_521.mp3','2026-03-03','22','张三',100,'是','审核通过上报',116.07722,24.283678,'广东省梅州市梅县区府前大道26号');
/*!40000 ALTER TABLE `shijianshangbao` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `smsregistercode`
--

DROP TABLE IF EXISTS `smsregistercode`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `smsregistercode` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `mobile` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '手机',
  `role` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '角色',
  `code` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '验证码',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='短信验证码';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `smsregistercode`
--

LOCK TABLES `smsregistercode` WRITE;
/*!40000 ALTER TABLE `smsregistercode` DISABLE KEYS */;
INSERT INTO `smsregistercode` VALUES (1,'2026-03-03 11:37:20','手机1','角色1','验证码1'),(2,'2026-03-03 11:37:20','手机2','角色2','验证码2'),(3,'2026-03-03 11:37:20','手机3','角色3','验证码3'),(4,'2026-03-03 11:37:20','手机4','角色4','验证码4'),(5,'2026-03-03 11:37:20','手机5','角色5','验证码5'),(6,'2026-03-03 11:37:20','手机6','角色6','验证码6'),(7,'2026-03-03 11:37:20','手机7','角色7','验证码7'),(8,'2026-03-03 11:37:20','手机8','角色8','验证码8'),(9,'2026-03-03 11:40:46','13511459866','学生','561231');
/*!40000 ALTER TABLE `smsregistercode` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `storeup`
--

DROP TABLE IF EXISTS `storeup`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `storeup` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `refid` bigint(20) DEFAULT NULL COMMENT '商品id',
  `tablename` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '表名',
  `name` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '名称',
  `picture` longtext COLLATE utf8mb4_unicode_ci COMMENT '图片',
  `type` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '1' COMMENT '类型',
  `inteltype` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '推荐类型',
  `remark` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=18 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='收藏表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `storeup`
--

LOCK TABLES `storeup` WRITE;
/*!40000 ALTER TABLE `storeup` DISABLE KEYS */;
INSERT INTO `storeup` VALUES (1,'2026-03-03 11:42:33',1772538112940,1,'popupremind','标题1',NULL,'61',NULL,NULL),(2,'2026-03-03 11:42:33',1772538112940,2,'popupremind','标题2',NULL,'61',NULL,NULL),(3,'2026-03-03 11:42:33',1772538112940,3,'popupremind','标题3',NULL,'61',NULL,NULL),(4,'2026-03-03 11:42:33',1772538112940,4,'popupremind','标题4',NULL,'61',NULL,NULL),(5,'2026-03-03 11:42:33',1772538112940,5,'popupremind','标题5',NULL,'61',NULL,NULL),(6,'2026-03-03 11:42:33',1772538112940,6,'popupremind','标题6',NULL,'61',NULL,NULL),(7,'2026-03-03 11:42:33',1772538112940,7,'popupremind','标题7',NULL,'61',NULL,NULL),(8,'2026-03-03 11:42:33',1772538112940,8,'popupremind','标题8',NULL,'61',NULL,NULL),(9,'2026-03-03 11:51:57',1772538069561,9,'popupremind','巡逻任务开始提醒',NULL,'61',NULL,NULL),(10,'2026-03-03 11:51:59',1772538069561,10,'popupremind','知识学习',NULL,'61',NULL,NULL),(11,'2026-03-03 11:56:34',1772538112940,11,'popupremind','事件上报',NULL,'61',NULL,NULL),(12,'2026-03-03 11:56:34',1772538112940,12,'popupremind','巡查打卡',NULL,'61',NULL,NULL),(13,'2026-03-03 11:56:34',1772538112940,13,'popupremind','投诉与建议',NULL,'61',NULL,NULL),(14,'2026-03-03 12:02:45',1772538112940,14,'popupremind','任务完成',NULL,'61',NULL,NULL),(15,'2026-03-03 12:04:05',1772538069561,11,'popupremind','事件上报',NULL,'61',NULL,NULL),(16,'2026-03-03 12:04:06',1772538069561,12,'popupremind','巡查打卡',NULL,'61',NULL,NULL),(17,'2026-03-03 12:04:07',1772538069561,13,'popupremind','投诉与建议',NULL,'61',NULL,NULL);
/*!40000 ALTER TABLE `storeup` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `syslog`
--

DROP TABLE IF EXISTS `syslog`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `syslog` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `username` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户名',
  `operation` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户操作',
  `method` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '请求方法',
  `params` longtext COLLATE utf8mb4_unicode_ci COMMENT '请求参数',
  `time` bigint(20) DEFAULT NULL COMMENT '请求时长(毫秒)',
  `ip` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'IP地址',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=61 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='系统日志';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `syslog`
--

LOCK TABLES `syslog` WRITE;
/*!40000 ALTER TABLE `syslog` DISABLE KEYS */;
/*!40000 ALTER TABLE `syslog` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `systemintro`
--

DROP TABLE IF EXISTS `systemintro`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `systemintro` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `title` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '标题',
  `subtitle` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '副标题',
  `content` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '内容',
  `picture1` longtext COLLATE utf8mb4_unicode_ci COMMENT '图片1',
  `picture2` longtext COLLATE utf8mb4_unicode_ci COMMENT '图片2',
  `picture3` longtext COLLATE utf8mb4_unicode_ci COMMENT '图片3',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='系统简介';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `systemintro`
--

LOCK TABLES `systemintro` WRITE;
/*!40000 ALTER TABLE `systemintro` DISABLE KEYS */;
INSERT INTO `systemintro` VALUES (1,'2026-03-03 11:37:20','系统简介','SYSTEM INTRODUCTION','在平静的海平面上，每个人都可以成为领航员。但如果只有阳光而没有阴影，只有欢乐而没有痛苦，那就不是完整的人生。就拿最幸福的人来说吧——他的幸福是一团纠结的纱线。痛苦和幸福轮番而至，让我们悲喜交集，甚至死亡都让人生更加可爱。人在生命的严肃时刻，在悲伤与丧亲的阴影下，才最接近真实的自我。在生活和事业的各个方面，才智的功能远不如性格，头脑的功能远不如心性，天分远不如自制力、毅力与教养。我始终认为内心开始过严肃生活的人，他外在的生活会开始变得更为俭朴。在一个奢侈浪费的年代，但愿我能让世人了解：人类真正的需求是多么的稀少。不重蹈覆辙才是真正的醒悟。比别人优秀并无任何高贵之处，真正的高贵在于超越从前的自我。','upload/systemintro_picture1.jpg','upload/systemintro_picture2.jpg','upload/systemintro_picture3.jpg');
/*!40000 ALTER TABLE `systemintro` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `token`
--

DROP TABLE IF EXISTS `token`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `token` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `username` varchar(100) NOT NULL COMMENT '用户名',
  `tablename` varchar(100) DEFAULT NULL COMMENT '表名',
  `role` varchar(100) DEFAULT NULL COMMENT '角色',
  `token` varchar(255) NOT NULL COMMENT '密码',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '新增时间',
  `expiratedtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '过期时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8 COMMENT='token表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `token`
--

LOCK TABLES `token` WRITE;
/*!40000 ALTER TABLE `token` DISABLE KEYS */;
INSERT INTO `token` VALUES (1,1772538069561,'22','xuesheng','学生','0inz8gitq6opoxmu05qq1dm1zp16lo22','2026-03-03 11:41:14','2026-03-03 13:03:47'),(2,1,'admin','users','管理员','cgslhjm19qwp6rx2bjuppc36dfuhs4qu','2026-03-03 11:42:04','2026-03-03 13:00:13'),(3,1772538112940,'11','anbaorenyuan','管理员','ckwhy4u911c908lwvvlbcrh6pt4wy40h','2026-03-03 11:42:33','2026-03-03 13:02:46');
/*!40000 ALTER TABLE `token` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `tousuyujianyi`
--

DROP TABLE IF EXISTS `tousuyujianyi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `tousuyujianyi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `tousubianhao` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '投诉编号',
  `biaoti` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '标题',
  `leixing` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '类型',
  `fengmian` longtext COLLATE utf8mb4_unicode_ci COMMENT '封面',
  `neirong` longtext COLLATE utf8mb4_unicode_ci COMMENT '内容',
  `fabushijian` date DEFAULT NULL COMMENT '发布时间',
  `xueshengxuehao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生学号',
  `xueshengxingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生姓名',
  `isanon` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '是否匿名',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`),
  UNIQUE KEY `tousubianhao` (`tousubianhao`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='投诉与建议';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `tousuyujianyi`
--

LOCK TABLES `tousuyujianyi` WRITE;
/*!40000 ALTER TABLE `tousuyujianyi` DISABLE KEYS */;
INSERT INTO `tousuyujianyi` VALUES (1,'2026-03-03 11:37:20','XM08CP765432','食堂菜品价格标注不清晰','投诉','upload/tousuyujianyi_fengmian1.jpg,upload/tousuyujianyi_fengmian2.jpg,upload/tousuyujianyi_fengmian3.jpg','食堂一楼快餐窗口部分菜品未标明价格，学生点餐时易产生误会','2025-08-05','008','黄晓彤','是','是',''),(2,'2026-03-03 11:37:20','XM18CP736455','校园共享单车乱停乱放','投诉','upload/tousuyujianyi_fengmian2.jpg,upload/tousuyujianyi_fengmian3.jpg,upload/tousuyujianyi_fengmian4.jpg','教学楼门口、宿舍楼下共享单车随意堆放，堵塞人行道','2022-09-10','007','周雪','是','是',''),(3,'2026-03-03 11:37:20','XM10CP543210','操场塑胶跑道多处破损','投诉','upload/tousuyujianyi_fengmian3.jpg,upload/tousuyujianyi_fengmian4.jpg,upload/tousuyujianyi_fengmian5.jpg','操场北侧塑胶跑道有多处开裂和凸起，运动时容易崴脚','2022-05-18','006','高雪','是','是',''),(4,'2026-03-03 11:37:20','XM20CP554637','教学楼卫生间水龙头损坏','投诉','upload/tousuyujianyi_fengmian4.jpg,upload/tousuyujianyi_fengmian5.jpg,upload/tousuyujianyi_fengmian6.jpg','教学楼3楼西侧卫生间多个水龙头无法关闭，持续漏水','2023-04-27','002','朱琳','是','是',''),(5,'2026-03-03 11:37:20','XM03CP675432','图书馆自习室占座现象严重','投诉','upload/tousuyujianyi_fengmian5.jpg,upload/tousuyujianyi_fengmian6.jpg,upload/tousuyujianyi_fengmian7.jpg','图书馆3楼自习室常有学生用书本占座却长时间无人，浪费座位资源','2023-04-10','003','陈浩','是','是',''),(6,'2026-03-03 11:37:20','XM12CP321098','校园网高峰期网速卡顿','投诉','upload/tousuyujianyi_fengmian6.jpg,upload/tousuyujianyi_fengmian7.jpg,upload/tousuyujianyi_fengmian8.jpg','每晚7-10点宿舍区域校园网网速极慢，无法正常观看网课和提交作业','2023-07-11','005','刘浩然','是','是',''),(7,'2026-03-03 11:37:20','XM19CP645546','医务室药品储备不足','投诉','upload/tousuyujianyi_fengmian7.jpg,upload/tousuyujianyi_fengmian8.jpg,upload/tousuyujianyi_fengmian1.jpg','校医务室常见的感冒药、退烧药经常断货，学生小病无法及时就诊','2023-02-25','004','李思远','是','是',''),(8,'2026-03-03 11:37:20','XM06CP987654','教室多媒体设备老化','投诉','upload/tousuyujianyi_fengmian8.jpg,upload/tousuyujianyi_fengmian1.jpg,upload/tousuyujianyi_fengmian2.jpg','2号教学楼多个教室投影仪画面模糊，音响有杂音，影响听课效果','2022-05-18','001','刘芳','是','是',''),(9,'2026-03-03 11:55:04','1772538869290','校园安全不够严谨投诉','投诉','upload/1772538894825_96.png','<p>安全投诉</p>','2026-03-03','22','张三','是','是','审核通过投诉并回复处理结果');
/*!40000 ALTER TABLE `tousuyujianyi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `urgenthelp`
--

DROP TABLE IF EXISTS `urgenthelp`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `urgenthelp` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `username` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '求助用户',
  `helptime` datetime DEFAULT NULL COMMENT '求助时间',
  `urgentcontact` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '紧急联系人',
  `urgentphone` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '紧急联系电话',
  `helpcontent` longtext COLLATE utf8mb4_unicode_ci COMMENT '求助内容',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '回复内容',
  `userid` bigint(20) DEFAULT NULL COMMENT '用户id',
  `longitude` double DEFAULT NULL COMMENT '经度',
  `latitude` double DEFAULT NULL COMMENT '纬度',
  `fulladdress` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '地址',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='紧急救助';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `urgenthelp`
--

LOCK TABLES `urgenthelp` WRITE;
/*!40000 ALTER TABLE `urgenthelp` DISABLE KEYS */;
INSERT INTO `urgenthelp` VALUES (9,'2026-03-03 11:54:25','22','2026-03-03 19:54:15','丽丽','13511459866','可发布紧急救助','回复学生的紧急救助，并安排附近的安保人员处理',NULL,116.08245,24.26539,'广东省梅州市梅县区程江镇府东一路梅州市梅县区人民政府');
/*!40000 ALTER TABLE `urgenthelp` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `users` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `username` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户名',
  `password` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码',
  `role` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '管理员' COMMENT '角色',
  `image` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='管理员';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES (1,'2026-03-03 11:37:20','admin','admin','管理员','upload/image1.jpg');
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `xuesheng`
--

DROP TABLE IF EXISTS `xuesheng`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `xuesheng` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `xueshengxuehao` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '学生学号',
  `xueshengxingming` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '学生姓名',
  `mima` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码',
  `xingbie` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '性别',
  `banji` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '班级',
  `touxiang` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `urgentcontact` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '紧急联系人',
  `urgentphone` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '紧急联系电话',
  `jifen` double DEFAULT NULL COMMENT '积分',
  `mobile` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号',
  `status` int(11) DEFAULT '0' COMMENT '状态',
  `openid` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '微信openid',
  `nickname` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '微信昵称',
  `avatarurl` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '微信头像',
  PRIMARY KEY (`id`),
  UNIQUE KEY `xueshengxuehao` (`xueshengxuehao`)
) ENGINE=InnoDB AUTO_INCREMENT=1772538069562 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='学生';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `xuesheng`
--

LOCK TABLES `xuesheng` WRITE;
/*!40000 ALTER TABLE `xuesheng` DISABLE KEYS */;
INSERT INTO `xuesheng` VALUES (11,'2026-03-03 11:37:19','008','黄晓彤','123456','女','福建省福州市鼓楼区东街口1号','upload/xuesheng_touxiang1.jpg','朱琳','13512345678',111,'13823888881',0,'','',''),(12,'2026-03-03 11:37:19','007','周雪','123456','女','湖南省长沙市芙蓉区五一大道358号','upload/xuesheng_touxiang2.jpg','罗琳','13445678901',130,'13823888882',0,'','',''),(13,'2026-03-03 11:37:19','006','高雪','123456','男','北京市朝阳区建国路88号','upload/xuesheng_touxiang3.jpg','周杰','13589012345',101,'13823888883',0,'','',''),(14,'2026-03-03 11:37:19','002','朱琳','123456','女','山西省太原市小店区亲贤街99号','upload/xuesheng_touxiang4.jpg','谢伟','13456789012',173,'13823888884',0,'','',''),(15,'2026-03-03 11:37:19','003','陈浩','123456','女','四川省成都市锦江区红星路35号','upload/xuesheng_touxiang5.jpg','刘强','13489012345',182,'13823888885',0,'','',''),(16,'2026-03-03 11:37:19','005','刘浩然','123456','男','湖北省武汉市江汉区解放大道690号','upload/xuesheng_touxiang6.jpg','宋琳','13490123456',88,'13823888886',0,'','',''),(17,'2026-03-03 11:37:19','004','李思远','123456','男','安徽省合肥市庐阳区长江中路98号','upload/xuesheng_touxiang7.jpg','吴敏','13567890123',195,'13823888887',0,'','',''),(18,'2026-03-03 11:37:19','001','刘芳','123456','女','云南省昆明市五华区北京路155号','upload/xuesheng_touxiang8.jpg','何敏','13523456789',178,'13823888888',0,'','',''),(1772538069561,'2026-03-03 11:41:09','22','张三','22','女','高三2班','upload/1772538037978_283.jpg','丽丽','13511459866',300,'13511459866',0,'','','');
/*!40000 ALTER TABLE `xuesheng` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `xunchadaka`
--

DROP TABLE IF EXISTS `xunchadaka`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `xunchadaka` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `renwumingcheng` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '任务名称',
  `xunchaweizhi` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '巡查位置',
  `renwufengmian` longtext COLLATE utf8mb4_unicode_ci COMMENT '任务封面',
  `xunchashijian` date DEFAULT NULL COMMENT '巡查时间',
  `dakashijian` datetime DEFAULT NULL COMMENT '打卡时间',
  `dakadingwei` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '打卡定位',
  `xunchaguiji` longtext COLLATE utf8mb4_unicode_ci COMMENT '巡查轨迹',
  `xueshengxuehao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生学号',
  `xueshengxingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生姓名',
  `jifen` double DEFAULT NULL COMMENT '获得积分',
  `crossuserid` bigint(20) DEFAULT NULL COMMENT '跨表用户id',
  `crossrefid` bigint(20) DEFAULT NULL COMMENT '跨表主键id',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='巡查打卡';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `xunchadaka`
--

LOCK TABLES `xunchadaka` WRITE;
/*!40000 ALTER TABLE `xunchadaka` DISABLE KEYS */;
INSERT INTO `xunchadaka` VALUES (1,'2026-03-03 11:37:20','学生公寓安全巡查','学生公寓1-4栋','upload/xunchadaka_学生公寓安全巡查1.jpg,upload/xunchadaka_学生公寓安全巡查2.jpg,upload/xunchadaka_学生公寓安全巡查3.jpg','2026-03-03','2026-03-03 19:37:20','打卡定位1','公寓大门→各楼层楼道→宿舍公共区','008','黄晓彤',150,1,1,'是',''),(2,'2026-03-03 11:37:20','运动场地设施巡查','田径场球类场地','upload/xunchadaka_运动场地设施巡查1.jpg,upload/xunchadaka_运动场地设施巡查2.jpg,upload/xunchadaka_运动场地设施巡查3.jpg','2026-03-03','2026-03-03 19:37:20','打卡定位2','操场入口→器材区→观众看台','007','周雪',115,2,2,'是',''),(3,'2026-03-03 11:37:20','校园门禁秩序巡查','校园主入口及侧门','upload/xunchadaka_校园门禁秩序巡查1.jpg,upload/xunchadaka_校园门禁秩序巡查2.jpg,upload/xunchadaka_校园门禁秩序巡查3.jpg','2026-03-03','2026-03-03 19:37:20','打卡定位3','校门闸机→值班室→访客登记处','006','高雪',82,3,3,'是',''),(4,'2026-03-03 11:37:20','图书馆安全巡查','图书馆各楼层书库','upload/xunchadaka_图书馆安全巡查1.jpg,upload/xunchadaka_图书馆安全巡查2.jpg,upload/xunchadaka_图书馆安全巡查3.jpg','2026-03-03','2026-03-03 19:37:20','打卡定位4','图书馆大厅→阅览区→书库消防点','002','朱琳',171,4,4,'是',''),(5,'2026-03-03 11:37:20','消防设施专项巡查','教学楼1-5层','upload/xunchadaka_消防设施专项巡查1.jpg,upload/xunchadaka_消防设施专项巡查2.jpg,upload/xunchadaka_消防设施专项巡查3.jpg','2026-03-03','2026-03-03 19:37:20','打卡定位5','教学楼入口→每层走廊→消防栓点位','003','陈浩',134,5,5,'是',''),(6,'2026-03-03 11:37:20','食堂卫生安全巡查','第一食堂后厨','upload/xunchadaka_食堂卫生安全巡查1.jpg,upload/xunchadaka_食堂卫生安全巡查2.jpg,upload/xunchadaka_食堂卫生安全巡查3.jpg','2026-03-03','2026-03-03 19:37:20','打卡定位6','食堂前厅→后厨→食材储物间','005','刘浩然',69,6,6,'是',''),(7,'2026-03-03 11:37:20','监控设备运行巡查','监控中心及外围点位','upload/xunchadaka_监控设备运行巡查1.jpg,upload/xunchadaka_监控设备运行巡查2.jpg,upload/xunchadaka_监控设备运行巡查3.jpg','2026-03-03','2026-03-03 19:37:20','打卡定位7','监控室→室外重点监控点位','004','李思远',52,7,7,'是',''),(8,'2026-03-03 11:37:20','校园周边安全巡查','校门口及周边路段','upload/xunchadaka_校园周边安全巡查1.jpg,upload/xunchadaka_校园周边安全巡查2.jpg,upload/xunchadaka_校园周边安全巡查3.jpg','2026-03-03','2026-03-03 19:37:20','打卡定位8','校门口→人行道→公交站点','001','刘芳',144,8,8,'是',''),(9,'2026-03-03 11:52:46','添加巡查任务','图书馆','upload/1772538479800_839.png','2026-03-03','2026-03-03 19:52:29','116.08228;24.268276;广东省梅州市梅县区府东二路7号','<p>测试测试</p>','22','张三',100,1772538069561,9,'是','审核通过巡查任务');
/*!40000 ALTER TABLE `xunchadaka` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `xuncharenwu`
--

DROP TABLE IF EXISTS `xuncharenwu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `xuncharenwu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `renwumingcheng` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '任务名称',
  `xunchaweizhi` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '巡查位置',
  `xunchaneirong` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '巡查内容',
  `xunchashijian` date DEFAULT NULL COMMENT '巡查时间',
  `renwufengmian` longtext COLLATE utf8mb4_unicode_ci COMMENT '任务封面',
  `jifen` double DEFAULT NULL COMMENT '打卡积分',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='巡查任务';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `xuncharenwu`
--

LOCK TABLES `xuncharenwu` WRITE;
/*!40000 ALTER TABLE `xuncharenwu` DISABLE KEYS */;
INSERT INTO `xuncharenwu` VALUES (1,'2026-03-03 11:37:20','学生公寓安全巡查','学生公寓1-4栋','排查宿舍违规用电楼道杂物堆积','2025-08-05','upload/xuncharenwu_学生公寓安全巡查1.jpg,upload/xuncharenwu_学生公寓安全巡查2.jpg,upload/xuncharenwu_学生公寓安全巡查3.jpg',150),(2,'2026-03-03 11:37:20','运动场地设施巡查','田径场球类场地','检查体育器材防护栏地面防滑','2022-09-10','upload/xuncharenwu_运动场地设施巡查1.jpg,upload/xuncharenwu_运动场地设施巡查2.jpg,upload/xuncharenwu_运动场地设施巡查3.jpg',115),(3,'2026-03-03 11:37:20','校园门禁秩序巡查','校园主入口及侧门','核验门禁设备访客登记规范','2022-05-18','upload/xuncharenwu_校园门禁秩序巡查1.jpg,upload/xuncharenwu_校园门禁秩序巡查2.jpg,upload/xuncharenwu_校园门禁秩序巡查3.jpg',82),(4,'2026-03-03 11:37:20','图书馆安全巡查','图书馆各楼层书库','排查消防设施用电安全通道畅通','2023-04-27','upload/xuncharenwu_图书馆安全巡查1.jpg,upload/xuncharenwu_图书馆安全巡查2.jpg,upload/xuncharenwu_图书馆安全巡查3.jpg',171),(5,'2026-03-03 11:37:20','消防设施专项巡查','教学楼1-5层','检查灭火器应急灯消防栓完好性','2023-04-10','upload/xuncharenwu_消防设施专项巡查1.jpg,upload/xuncharenwu_消防设施专项巡查2.jpg,upload/xuncharenwu_消防设施专项巡查3.jpg',134),(6,'2026-03-03 11:37:20','食堂卫生安全巡查','第一食堂后厨','检查食材保鲜餐具消毒卫生死角','2023-07-11','upload/xuncharenwu_食堂卫生安全巡查1.jpg,upload/xuncharenwu_食堂卫生安全巡查2.jpg,upload/xuncharenwu_食堂卫生安全巡查3.jpg',69),(7,'2026-03-03 11:37:20','监控设备运行巡查','监控中心及外围点位','测试摄像头存储设备画面清晰度','2023-02-25','upload/xuncharenwu_监控设备运行巡查1.jpg,upload/xuncharenwu_监控设备运行巡查2.jpg,upload/xuncharenwu_监控设备运行巡查3.jpg',52),(8,'2026-03-03 11:37:20','校园周边安全巡查','校门口及周边路段','检查交通标识流浪人员设施破损','2022-05-18','upload/xuncharenwu_校园周边安全巡查1.jpg,upload/xuncharenwu_校园周边安全巡查2.jpg,upload/xuncharenwu_校园周边安全巡查3.jpg',144),(9,'2026-03-03 11:48:11','添加巡查任务','图书馆','<p>安全巡查</p>','2026-03-03','upload/1772538479800_839.png',100);
/*!40000 ALTER TABLE `xuncharenwu` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `xunluorenwu`
--

DROP TABLE IF EXISTS `xunluorenwu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `xunluorenwu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `renwubianhao` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '任务编号',
  `xunluoluxian` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '巡逻路线',
  `renwufengmian` longtext COLLATE utf8mb4_unicode_ci COMMENT '任务封面',
  `renwushijian` date DEFAULT NULL COMMENT '任务时间',
  `renwuneirong` longtext COLLATE utf8mb4_unicode_ci COMMENT '任务内容',
  `renwuzhuangtai` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '任务状态',
  `anbaozhanghao` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '安保账号',
  `anbaoxingming` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '安保姓名',
  PRIMARY KEY (`id`),
  UNIQUE KEY `renwubianhao` (`renwubianhao`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='巡逻任务';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `xunluorenwu`
--

LOCK TABLES `xunluorenwu` WRITE;
/*!40000 ALTER TABLE `xunluorenwu` DISABLE KEYS */;
INSERT INTO `xunluorenwu` VALUES (1,'2026-03-03 11:37:20','RW-005','学生公寓安全巡查','upload/xunluorenwu_学生公寓安全巡查1.jpg,upload/xunluorenwu_学生公寓安全巡查2.jpg,upload/xunluorenwu_学生公寓安全巡查3.jpg','2025-08-05','排查宿舍违规用电楼道杂物堆积','已处理','106','陈明'),(2,'2026-03-03 11:37:20','RW-002','运动场地设施巡查','upload/xunluorenwu_运动场地设施巡查1.jpg,upload/xunluorenwu_运动场地设施巡查2.jpg,upload/xunluorenwu_运动场地设施巡查3.jpg','2022-09-10','检查体育器材防护栏地面防滑','已处理','101','王明'),(3,'2026-03-03 11:37:20','RW-009','校园门禁秩序巡查','upload/xunluorenwu_校园门禁秩序巡查1.jpg,upload/xunluorenwu_校园门禁秩序巡查2.jpg,upload/xunluorenwu_校园门禁秩序巡查3.jpg','2022-05-18','核验门禁设备访客登记规范','已处理','102','张雨'),(4,'2026-03-03 11:37:20','RW-007','图书馆安全巡查','upload/xunluorenwu_图书馆安全巡查1.jpg,upload/xunluorenwu_图书馆安全巡查2.jpg,upload/xunluorenwu_图书馆安全巡查3.jpg','2023-04-27','排查消防设施用电安全通道畅通','已处理','105','王静'),(5,'2026-03-03 11:37:20','RW-008','消防设施专项巡查','upload/xunluorenwu_消防设施专项巡查1.jpg,upload/xunluorenwu_消防设施专项巡查2.jpg,upload/xunluorenwu_消防设施专项巡查3.jpg','2023-04-10','检查灭火器应急灯消防栓完好性','已处理','107','刘芳'),(6,'2026-03-03 11:37:20','RW-006','食堂卫生安全巡查','upload/xunluorenwu_食堂卫生安全巡查1.jpg,upload/xunluorenwu_食堂卫生安全巡查2.jpg,upload/xunluorenwu_食堂卫生安全巡查3.jpg','2023-07-11','检查食材保鲜餐具消毒卫生死角','已处理','104','李军'),(7,'2026-03-03 11:37:20','RW-004','监控设备运行巡查','upload/xunluorenwu_监控设备运行巡查1.jpg,upload/xunluorenwu_监控设备运行巡查2.jpg,upload/xunluorenwu_监控设备运行巡查3.jpg','2023-02-25','测试摄像头存储设备画面清晰度','已处理','103','王强'),(8,'2026-03-03 11:37:20','RW-010','校园周边安全巡查','upload/xunluorenwu_校园周边安全巡查1.jpg,upload/xunluorenwu_校园周边安全巡查2.jpg,upload/xunluorenwu_校园周边安全巡查3.jpg','2022-05-18','检查交通标识流浪人员设施破损','已处理','108','刘洋'),(9,'2026-03-03 11:45:58','1772538332271','发布巡逻任务','upload/1772538350679_742.jpg','2026-03-03','任务内容任务内容任务内容任务内容','已处理','11','李四');
/*!40000 ALTER TABLE `xunluorenwu` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `zhishileixing`
--

DROP TABLE IF EXISTS `zhishileixing`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `zhishileixing` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `zhishileixing` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '知识类型',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='知识类型';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `zhishileixing`
--

LOCK TABLES `zhishileixing` WRITE;
/*!40000 ALTER TABLE `zhishileixing` DISABLE KEYS */;
INSERT INTO `zhishileixing` VALUES (1,'2026-03-03 11:37:19','网络安全'),(2,'2026-03-03 11:37:19','网络安全'),(3,'2026-03-03 11:37:19','校园安全'),(4,'2026-03-03 11:37:19','网络安全'),(5,'2026-03-03 11:37:19','居家安全'),(6,'2026-03-03 11:37:19','出行安全'),(7,'2026-03-03 11:37:19','居家安全'),(8,'2026-03-03 11:37:19','出行安全'),(9,'2026-03-03 11:43:50','可添加知识类型');
/*!40000 ALTER TABLE `zhishileixing` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `zhishixuexi`
--

DROP TABLE IF EXISTS `zhishixuexi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `zhishixuexi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `zhishimingcheng` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '知识名称',
  `zhishileixing` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '知识类型',
  `jifen` double DEFAULT NULL COMMENT '获得积分',
  `zhishifengmian` longtext COLLATE utf8mb4_unicode_ci COMMENT '知识封面',
  `xuexishijian` date DEFAULT NULL COMMENT '学习时间',
  `xuexineirong` longtext COLLATE utf8mb4_unicode_ci COMMENT '学习内容',
  `xueshengxuehao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生学号',
  `xueshengxingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生姓名',
  `crossuserid` bigint(20) DEFAULT NULL COMMENT '跨表用户id',
  `crossrefid` bigint(20) DEFAULT NULL COMMENT '跨表主键id',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='知识学习';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `zhishixuexi`
--

LOCK TABLES `zhishixuexi` WRITE;
/*!40000 ALTER TABLE `zhishixuexi` DISABLE KEYS */;
INSERT INTO `zhishixuexi` VALUES (1,'2026-03-03 11:37:19','网络诈骗防范','网络安全',150,'upload/zhishixuexi_网络诈骗防范1.jpg,upload/zhishixuexi_网络诈骗防范2.jpg,upload/zhishixuexi_网络诈骗防范3.jpg','2025-08-05','包括诈骗类型辨别防范技巧维权方式等','008','黄晓彤',1,1,'是',''),(2,'2026-03-03 11:37:19','网络账户安全','网络安全',115,'upload/zhishixuexi_网络账户安全1.jpg,upload/zhishixuexi_网络账户安全2.jpg,upload/zhishixuexi_网络账户安全3.jpg','2022-09-10','涵盖密码设置技巧账户防护异常处理等','007','周雪',2,2,'是',''),(3,'2026-03-03 11:37:19','校园霸凌防范','校园安全',82,'upload/zhishixuexi_校园霸凌防范1.jpg,upload/zhishixuexi_校园霸凌防范2.jpg,upload/zhishixuexi_校园霸凌防范3.jpg','2022-05-18','包括霸凌识别求助方式自我防护技巧等','006','高雪',3,3,'是',''),(4,'2026-03-03 11:37:19','网络信息安全','网络安全',171,'upload/zhishixuexi_网络信息安全1.jpg,upload/zhishixuexi_网络信息安全2.jpg,upload/zhishixuexi_网络信息安全3.jpg','2023-04-27','包括隐私保护链接辨别信息加密等内容','002','朱琳',4,4,'是',''),(5,'2026-03-03 11:37:19','居家防盗安全','居家安全',134,'upload/zhishixuexi_居家防盗安全1.jpg,upload/zhishixuexi_居家防盗安全2.jpg,upload/zhishixuexi_居家防盗安全3.jpg','2023-04-10','讲解防盗设施使用陌生人应对应急报警等','003','陈浩',5,5,'是',''),(6,'2026-03-03 11:37:19','乘车安全','出行安全',69,'upload/zhishixuexi_乘车安全1.jpg,upload/zhishixuexi_乘车安全2.jpg,upload/zhishixuexi_乘车安全3.jpg','2023-07-11','包括乘车规范应急逃生儿童乘车注意事项等','005','刘浩然',6,6,'是',''),(7,'2026-03-03 11:37:19','居家用电安全','居家安全',52,'upload/zhishixuexi_居家用电安全1.jpg,upload/zhishixuexi_居家用电安全2.jpg,upload/zhishixuexi_居家用电安全3.jpg','2023-02-25','涵盖用电规范故障处理应急断电等内容','004','李思远',7,7,'是',''),(8,'2026-03-03 11:37:19','道路行人安全','出行安全',144,'upload/zhishixuexi_道路行人安全1.jpg,upload/zhishixuexi_道路行人安全2.jpg,upload/zhishixuexi_道路行人安全3.jpg','2022-05-18','涵盖交通规则过马路技巧风险规避等','001','刘芳',8,8,'是',''),(9,'2026-03-03 11:50:31','发布安全知识','可添加知识类型',100,'upload/1772538278183_882.jpg','2026-03-03','<p>测试测试</p>','22','张三',1772538069561,9,'是','审核通过知识学习');
/*!40000 ALTER TABLE `zhishixuexi` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-03-03 20:40:05
