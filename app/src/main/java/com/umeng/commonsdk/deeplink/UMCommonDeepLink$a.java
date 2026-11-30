package com.umeng.commonsdk.deeplink;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst$Notification;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class UMCommonDeepLink$a {
    final Context a;
    final String b;
    final String c;
    final String d;
    final String e;
    volatile boolean f = false;

    public UMCommonDeepLink$a(Context context, String str, String str2, String str3, String str4) {
        this.a = context;
        this.b = str;
        this.c = str2;
        this.d = TextUtils.isEmpty(str3) ? RemoteMessageConst$Notification.URL : str3;
        this.e = str4;
    }
}
