package com.android.providers.partnerbookmarks;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import android.os.SystemProperties;

import java.util.HashMap;
import java.util.Map;


/**
 * <pre>
 *     author : zhangtianwen
 *     e-mail : tianwen.zhang@t2mobile.com
 *     time   : 2021/07/27
 *     desc   : yi hou zai you hua . xian zai mei shi jian gao le
 *     version: 1.0
 * </pre>
 */
public class CarrierBrowserUtils {

    private static final String TAG = "CarrierBrowserUtils";

    public static String GID1 = "";

    public static String HOME_PAGE = "www.google.com";

    public static String[] BOOK_MARKS = {};

    private static final String[] EMPTY = {};
    private static final String DEFAULT_HOME_PAGE = "www.google.com";

    /**
     * DE & CS
     */
    private static final String[] DE_MCC_MNC = {"26201", "26206"};
    private static final String[] DE_GID1 = {"01FF", "02FF", "03FF", "04FF", "99FF", "4BFF"};
    private static final String[] CS_GID1 = {"44FF"};
    private static final String[] CS_BOOKMARKS =
            {
                    "congstar.de", "https://www.congstar.de",
                    "Kundencenter", "https://www.congstar.de/meincongstar/",
                    "congstar Forum", "http://www.congstar-forum.de/"
            };
    private static final String CS_HOME_PAGE = "https://www.congstar.de";

    /**
     * HR & BB
     */
    private static final String[] HR_MCC_MNC = {"21901", "21920"};
    private static final String[] HR_GID1 = {"01FF", "02FF", "03FF", "99FF", "FFFF"};
    private static final String[] BB_GID1 = {"10FF", "11FF", "12FF"};
    private static final String[] BB_BOOKMARKS =
            {
                    "bonbon Twitter", "http://www.twitter.com/mojbonbon",
                    "bonbon Facebook", "http://www.facebook.com/mojbonbon",
            };
    private static final String BB_HOMEPAGE = "http://m.bonbon.hr/";


    /**
     * T-Mobile Netherlands & TELE2
     */
    private static final String[] NL_MCC_MNC = {"20416"};
    private static final String[] NL_GID1 = {"FFFF"};
    private static final String[] TELE2_GID1 = {"8FFF", "4E4C"};
    private static final String TELE2_HOMEPAGE = "https://www.tele2.nl";

    private static final Map<String[], String> TELE2_HOMEPAGE_CONFIG = new HashMap<String[], String>() {

    };

    public static boolean isGidCustom(Context context) {
        return isGidCustom(getMccMnc(context));
    }

    public static boolean isGidCustom(String mccMnc) {
        return containString(DE_MCC_MNC, mccMnc) || containString(HR_MCC_MNC, mccMnc) || containString(NL_MCC_MNC, mccMnc);
    }

    public static CharSequence[] getBookmarksArray(Context context) {
//        String gid1 = GID1;
//        Log.d("CustomerService", "getBookmarksArray gid = " + gid1);
//        if (containString(DE_MCC_MNC, getMccMnc(context))) {
//            if (containString(DE_GID1, gid1)) {
//                return context.getResources().getTextArray(R.array.bookmarks);
//            } else if (containString(CS_GID1, gid1)) {
//                return CS_BOOKMARKS;
//            } else {
//                return EMPTY;
//            }
//        } else if (containString(HR_MCC_MNC, getMccMnc(context))) {
//            if (containString(HR_GID1, gid1)) {
//                return context.getResources().getTextArray(R.array.bookmarks);
//            } else if (containString(BB_GID1, gid1)) {
//                return BB_BOOKMARKS;
//            } else {
//                return EMPTY;
//            }
//        } else if (containString(NL_MCC_MNC, getMccMnc(context))) {
//            Log.d("CustomerService","111111111");
//            if (containString(TELE2_GID1, gid1)) {
//                Log.d("CustomerService","222222222");
//                return EMPTY;
//            }
//        }
//        return context.getResources().getTextArray(R.array.bookmarks);
        String[] bookmarks = BOOK_MARKS;
        return bookmarks;
    }

    public static String getHomePage(Context context) {
//        try {
//            Thread.sleep(500);
//        } catch (Exception e) {
//            Log.d("CustomerService", "crash e = " + e.getMessage());
//        }
//        String gid1 = GID1;
//        Log.d("CustomerService", "getHomePage gid = " + gid1);
//        if (containString(DE_MCC_MNC, getMccMnc(context))) {
//            if (containString(DE_GID1, gid1)) {
//                return context.getResources().getString(R.string.home_page);
//            } else if (containString(CS_GID1, gid1)) {
//                return CS_HOME_PAGE;
//            } else {
//                return DEFAULT_HOME_PAGE;
//            }
//        } else if (containString(HR_MCC_MNC, getMccMnc(context))) {
//            if (containString(HR_GID1, gid1)) {
//                return context.getResources().getString(R.string.home_page);
//            } else if (containString(BB_GID1, gid1)) {
//                return BB_HOMEPAGE;
//            } else {
//                return DEFAULT_HOME_PAGE;
//            }
//        } else if (containString(NL_MCC_MNC, getMccMnc(context))) {
//            if (containString(TELE2_GID1, gid1)) {
//                return TELE2_HOMEPAGE;
//            } else if (containString(NL_GID1, gid1)) {
//                return context.getResources().getString(R.string.home_page);
//            } else {
//                return DEFAULT_HOME_PAGE;
//            }
//        }
//        return DEFAULT_HOME_PAGE;

        try {
            Thread.sleep(500);
        } catch (Exception e) {
            Log.d("CustomerService", "crash e = " + e.getMessage());
        }
        String homePage = HOME_PAGE;
        if (TextUtils.isEmpty(homePage)) {
            return DEFAULT_HOME_PAGE;
        }else {
            return homePage;
        }

    }


    public static String getMccMnc(Context context) {
        String mccmnc = "";
        String propMcc = SystemProperties.get("gsm.sim.operator.numeric");
        if (propMcc != null && propMcc.length() > 4) {
            mccmnc = propMcc.substring(0, 5);
            Log.d("CustomerService", "mccmnc = " + mccmnc);
        }
        return mccmnc;
    }

    public static String getGId1(Context context){
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(TelephonyManager.class);
        String subGid1 = "";
        String gid1 = "";
        try {
            gid1 = telephonyManager.getGroupIdLevel1();
        } catch (Exception e) {
            Log.d(TAG, "getGId1 = " + e.getMessage());
        }
        if (gid1.length() > 2) {
            subGid1 = gid1.substring(0, 4);
            Log.d(TAG, "getGId1 = " + gid1);
        }
        return subGid1;
    }

    private static boolean containString(String[] container, String string) {
        if (TextUtils.isEmpty(string)) {
            return false;
        }
        for (String s : container) {
            if (s.equals(string)) {
                return true;
            }
        }
        return false;
    }

}
