package com.umeng.analytics.pro;

import android.text.TextUtils;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ca {
    public static final String a = "resolve.umeng.com";
    public static final int b = 15000;
    private static ce c = null;
    private static volatile int d = -1;

    public /* synthetic */ ca(ca$1 ca_1) {
        this();
    }

    private String c() {
        String str = com.umeng.commonsdk.statistics.common.f.a() ? "https://resolve.umeng.com/resolve?htls=1" : "https://resolve.umeng.com/resolve";
        if (c == null) {
            c = ce.b();
        }
        cc ccVar = new cc(str, cc$a.GET, null, c);
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 发送domain下发请求。");
        return ccVar.a(15000, "");
    }

    public synchronized String a(String str) {
        String str2 = "";
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        c();
        String strC = ce.b().c();
        if (!TextUtils.isEmpty(strC)) {
            str2 = "https://" + strC + "/" + str;
        }
        return str2;
    }

    public synchronized boolean b() {
        try {
            if (d < 0) {
                String strImprintProperty = UMEnvelopeBuild.imprintProperty(UMGlobalContext.getAppContext(), "cj_domain", "0");
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> cj_domain读取值：" + strImprintProperty);
                if (SdkVersion.MINI_VERSION.equalsIgnoreCase(strImprintProperty)) {
                    d = 1;
                } else {
                    d = 0;
                }
            }
            return d <= 0;
        } catch (Throwable th) {
            throw th;
        }
    }

    private ca() {
    }

    private static String c(String str) {
        try {
            return new URL(str).getHost();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static ca a() {
        return ca$a.a;
    }

    public static String a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            return "https://" + str + "/" + str2;
        }
        return "";
    }

    public static String b(String str) {
        try {
            String strC = c(str);
            return str.substring(str.indexOf(strC) + strC.length() + 1);
        } catch (Throwable unused) {
            return "";
        }
    }
}
