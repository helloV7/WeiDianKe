	package com.hzkj.wdk;

	import android.app.Application;
    import android.os.Vibrator;

    import com.umeng.socialize.PlatformConfig;

    public class MyApplication extends Application {
        public Vibrator mVibrator;
        @Override
        public void onCreate() {
            super.onCreate();

            //处理系统异常（崩溃后不显示错误弹出框）
    		//CrashHandler crashHandler = CrashHandler.getInstance();
    		//crashHandler.init(getApplicationContext());
        }

        //各个平台的配置，建议放在全局Application或者程序入口
        {
            //v信 YOUR_WEIXIN_APP_ID,YOUR_WEIXIN_APP_SECRET
            PlatformConfig.setWeixin("YOUR_WEIXIN_APP_ID", "YOUR_WEIXIN_APP_SECRET");
            //PlatformConfig.setWeixin("YOUR_WEIXIN_APP_ID", "YOUR_WEIXIN_APP_SECRET");
            //豆瓣RENREN平台目前只能在服务器端配置
            //新浪微博
            //PlatformConfig.setSinaWeibo("3921700954", "04b48b094faeb16683c32669824ebdad");
            //易信
           // PlatformConfig.setYixin("yxc0614e80c9304c11b0391514d09f13bf");
            //PlatformConfig.setQQZone("YOUR_QQ_APP_ID", "YOUR_QQ_APP_KEY");
            //PlatformConfig.setQQZone("YOUR_QQ_APP_ID", "YOUR_QQ_APP_KEY");
            PlatformConfig.setQQZone("YOUR_QQ_APP_ID","YOUR_QQ_APP_KEY");
            //PlatformConfig.setTencentWB("YOUR_QQ_APP_ID", "YOUR_QQ_APP_KEY");
//            PlatformConfig.setTwitter("3aIN7fuF685MuZ7jtXkQxalyi", "MK6FEYG63eWcpDFgRYw4w9puJhzDl0tyuqWjZ3M7XJuuG7mMbO");
            //PlatformConfig.setAlipay("2015111700822536");
//            PlatformConfig.setLaiwang("laiwangd497e70d4", "d497e70d4c3e4efeab1381476bac4c5e");
//            PlatformConfig.setPinterest("1439206");

        }

    }
