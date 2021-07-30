package com.android.providers.partnerbookmarks;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;

import com.android.settings.t2mCustomer.ISettingsInterface;

/**
 * <pre>
 *     author : zhangtianwen
 *     e-mail : tianwen.zhang@t2mobile.com
 *     time   : 2021/07/29
 *     desc   :
 *     version: 1.0
 * </pre>
 */
public class BookmarksApplication extends Application {

    private ISettingsInterface mSettingsAidl;


    @Override
    public void onCreate() {
        super.onCreate();
        bindSettingsService();
    }


    private ServiceConnection osc = new ServiceConnection() {
        public void onServiceConnected(ComponentName classname, IBinder obj) {

            mSettingsAidl = ISettingsInterface.Stub.asInterface(obj);

            try {
                Bundle bundle = mSettingsAidl.getCustomerCarrierConfig();
                String[] bookmarks = bundle.getStringArray("bookmarks");
                if (bookmarks != null && bookmarks.length > 0) {
                    CarrierBrowserUtils.BOOK_MARKS = bookmarks;
                    for (String bookmark : bookmarks) {
                        Log.d("CustomerService", "proxy get data!! book marks = " + bookmark);
                    }
                }

                String homePage = bundle.getString("home_page");
                if (!TextUtils.isEmpty(homePage)) {
                    CarrierBrowserUtils.HOME_PAGE = homePage;
                    Log.d("CustomerService", "proxy get data!! home page = " + homePage);
                }

                String gid1 = bundle.getString("gid1");
                if (!TextUtils.isEmpty(gid1)) {
                    CarrierBrowserUtils.GID1 = gid1;
                    Log.d("CustomerService", "proxy get data!! gid1 = " + gid1);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

        }

        public void onServiceDisconnected(ComponentName classname) {
            mSettingsAidl = null;
        }
    };


    public void bindSettingsService() {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(
                "com.android.settings", "com.android.settings.t2mCustomer.CustomerService"));
        bindService(intent, osc, Context.BIND_AUTO_CREATE);
    }

}
