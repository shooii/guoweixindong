package com.huawei.hms.push;

import android.R$drawable;
import android.app.Notification$Builder;
import android.content.Context;
import android.content.pm.PackageManager$NameNotFoundException;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import com.huawei.hms.android.HwBuildEx$VERSION;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class h {
    public static Bitmap a(Context context, o oVar) {
        if (context != null && oVar != null) {
            try {
                if (HwBuildEx$VERSION.EMUI_SDK_INT >= 11) {
                    HMSLog.i("PushSelfShowLog", "huawei phone, and emui5.0, need not show large icon.");
                    return null;
                }
                if (!"com.huawei.android.pushagent".equals(oVar.j())) {
                    HMSLog.i("PushSelfShowLog", "get left bitmap from " + oVar.j());
                    return ((BitmapDrawable) context.getPackageManager().getApplicationIcon(oVar.j())).getBitmap();
                }
            } catch (PackageManager$NameNotFoundException unused) {
                HMSLog.e("PushSelfShowLog", "build left icon occur NameNotFoundException.");
            } catch (Exception unused2) {
                HMSLog.e("PushSelfShowLog", "build left icon occur Exception.");
            }
        }
        return null;
    }

    private static int b(Context context, o oVar) {
        int iA = 0;
        if (context == null || oVar == null) {
            HMSLog.i("PushSelfShowLog", "enter getSmallIconId, context or msg is null");
            return 0;
        }
        if (!TextUtils.isEmpty(oVar.l())) {
            String[] strArrSplit = oVar.l().split("/");
            if (strArrSplit.length == 3) {
                iA = s.a(context, strArrSplit[1], strArrSplit[2]);
            }
        }
        if (iA == 0) {
            iA = s.a(context, "com.huawei.messaging.default_notification_icon");
        }
        return iA != 0 ? iA : a(context);
    }

    private static int a(Context context) {
        int i = context.getApplicationInfo().icon;
        if (i != 0) {
            return i;
        }
        int identifier = context.getResources().getIdentifier("btn_star_big_on", "drawable", "android");
        HMSLog.d("PushSelfShowLog", "icon is btn_star_big_on ");
        if (identifier != 0) {
            return identifier;
        }
        HMSLog.d("PushSelfShowLog", "icon is sym_def_app_icon ");
        return R$drawable.sym_def_app_icon;
    }

    public static void a(Context context, Notification$Builder notification$Builder, o oVar) {
        if (context != null && notification$Builder != null && oVar != null) {
            notification$Builder.setSmallIcon(b(context, oVar));
        } else {
            HMSLog.e("PushSelfShowLog", "msg is null");
        }
    }
}
