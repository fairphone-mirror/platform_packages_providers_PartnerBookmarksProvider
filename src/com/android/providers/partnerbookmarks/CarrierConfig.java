package com.android.providers.partnerbookmarks;

/**
 *
 *
 * <pre>
 *     author : zhangtianwen
 *     e-mail : tianwen.zhang@t2mobile.com
 *     time   : 2021/07/29
 *     desc   :
 *     version: 1.0
 * </pre>
 */
public enum CarrierConfig {
    Netherlands(new String[] {"20416"});

    public String[] mccMnc;

    CarrierConfig(String[] mccMnc) {
        this.mccMnc = mccMnc;
    }
}
