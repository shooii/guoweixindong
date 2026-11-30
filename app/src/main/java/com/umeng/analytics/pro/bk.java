package com.umeng.analytics.pro;

import android.content.Context;
import android.content.Intent;
import android.provider.Settings$Global;
import android.provider.Settings$Secure;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
class bk implements bf {
    private static String a = "";

    public static /* synthetic */ String b(String str) {
        a = str;
        return str;
    }

    private static boolean c(String str) {
        return (TextUtils.isEmpty(str) || str.equalsIgnoreCase("00000000-0000-0000-0000-000000000000")) ? false : true;
    }

    @Override // com.umeng.analytics.pro.bf
    public String a(Context context) {
        if (context == null) {
            return null;
        }
        try {
            if (!Boolean.parseBoolean(Settings$Secure.getString(context.getContentResolver(), "oaid_limit_state"))) {
                String string = Settings$Global.getString(context.getContentResolver(), "oaid");
                if (c(string)) {
                    a = string;
                    return string;
                }
            }
        } catch (Throwable unused) {
        }
        bk$a bk_a = new bk$a(null);
        Intent intent = new Intent();
        intent.setAction("com.hihonor.id.HnOaIdService");
        intent.setPackage("com.hihonor.id");
        if (context.bindService(intent, bk_a, 1)) {
            try {
                d$b.a(bk_a.a()).a(new bk$b(null));
                return a;
            } catch (Exception unused2) {
            } finally {
                context.unbindService(bk_a);
            }
        }
        return null;
    }

    public static /* synthetic */ boolean a(String str) {
        return c(str);
    }
}
