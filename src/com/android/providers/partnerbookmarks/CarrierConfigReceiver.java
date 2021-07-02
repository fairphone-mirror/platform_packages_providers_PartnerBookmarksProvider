package com.android.providers.partnerbookmarks;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

/**
 *
 *
 * <pre>
 *     author : zhangtianwen
 *     e-mail : tianwen.zhang@t2mobile.com
 *     time   : 2021/07/30
 *     desc   :
 *     version: 1.0
 * </pre>
 */
public class CarrierConfigReceiver extends BroadcastReceiver {

    public CarrierConfigReceiver() {
        super();
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        Log.d("CustomerService", "CarrierConfigReceiver onReceive");
    }
}
