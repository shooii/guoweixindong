package com.huawei.hms.push;

import android.app.Notification$BigTextStyle;
import android.app.Notification$Builder;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class j {
    public static void a(Notification$Builder notification$Builder, String str, o oVar) {
        Notification$BigTextStyle notification$BigTextStyle = new Notification$BigTextStyle();
        if (!TextUtils.isEmpty(oVar.g())) {
            notification$BigTextStyle.setBigContentTitle(oVar.g());
        }
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            notification$BigTextStyle.bigText(str);
        }
        notification$Builder.setStyle(notification$BigTextStyle);
    }

    public static k a(o oVar) {
        return (oVar.v() < 0 || oVar.v() >= k.values().length) ? k.STYLE_DEFAULT : k.values()[oVar.v()];
    }
}
