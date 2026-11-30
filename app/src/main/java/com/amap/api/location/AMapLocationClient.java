package com.amap.api.location;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import defpackage.al5;
import defpackage.br5;
import defpackage.br5$e;
import defpackage.cr5;
import defpackage.dq5;
import defpackage.wq5;
import defpackage.xp5;
import defpackage.zm5;
import defpackage.zp5;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AMapLocationClient {
    Context a;
    zm5 b;

    public AMapLocationClient(Context context) throws Exception {
        a(context);
        try {
            if (context == null) {
                throw new IllegalArgumentException("Context参数不能为null");
            }
            Context applicationContext = context.getApplicationContext();
            this.a = applicationContext;
            zp5.b(applicationContext);
            this.b = new zm5(this.a, null, null);
        } catch (Throwable th) {
            xp5.h(th, "AMClt", "ne1");
        }
    }

    private static void a(Context context) throws Exception {
        cr5 cr5VarD = br5.d(context, xp5.q());
        if (cr5VarD.a == br5$e.SuccessCode) {
            return;
        }
        Log.e("AMapLocationClient", cr5VarD.b);
        throw new Exception(cr5VarD.b);
    }

    public static String getDeviceId(Context context) {
        return wq5.X(context);
    }

    public static void setApiKey(String str) {
        try {
            AMapLocationClientOption.a = str;
        } catch (Throwable th) {
            xp5.h(th, "AMClt", "sKey");
        }
    }

    public static void setHost(String str) {
        if (TextUtils.isEmpty(str)) {
            al5.a = -1;
            str = "";
        } else {
            al5.a = 1;
        }
        al5.b = str;
    }

    public static void updatePrivacyAgree(Context context, boolean z) {
        br5.i(context, z, xp5.q());
    }

    public static void updatePrivacyShow(Context context, boolean z, boolean z2) {
        br5.j(context, z, z2, xp5.q());
    }

    public void disableBackgroundLocation(boolean z) {
        try {
            zm5 zm5Var = this.b;
            if (zm5Var != null) {
                zm5Var.E(z);
            }
        } catch (Throwable th) {
            xp5.h(th, "AMClt", "dBackL");
        }
    }

    public void enableBackgroundLocation(int i, Notification notification) {
        try {
            zm5 zm5Var = this.b;
            if (zm5Var != null) {
                zm5Var.e(i, notification);
            }
        } catch (Throwable th) {
            xp5.h(th, "AMClt", "eBackL");
        }
    }

    public AMapLocation getLastKnownLocation() {
        try {
            zm5 zm5Var = this.b;
            if (zm5Var != null) {
                return zm5Var.g0();
            }
            return null;
        } catch (Throwable th) {
            xp5.h(th, "AMClt", "gLastL");
            return null;
        }
    }

    public void getReGeoLocation(AMapLocation aMapLocation) {
        zm5 zm5Var = this.b;
        if (zm5Var != null) {
            zm5Var.n(aMapLocation);
        }
    }

    public String getVersion() {
        return "6.4.9";
    }

    public boolean isStarted() {
        try {
            zm5 zm5Var = this.b;
            if (zm5Var != null) {
                return zm5Var.F();
            }
            return false;
        } catch (Throwable th) {
            xp5.h(th, "AMClt", "isS");
            return false;
        }
    }

    public void onDestroy() {
        try {
            zm5 zm5Var = this.b;
            if (zm5Var != null) {
                zm5Var.a0();
            }
        } catch (Throwable th) {
            xp5.h(th, "AMClt", "onDy");
        }
    }

    public void setLocationListener(AMapLocationListener aMapLocationListener) {
        try {
            if (aMapLocationListener == null) {
                throw new IllegalArgumentException("listener参数不能为null");
            }
            zm5 zm5Var = this.b;
            if (zm5Var != null) {
                zm5Var.r(aMapLocationListener);
            }
        } catch (Throwable th) {
            xp5.h(th, "AMClt", "sLocL");
        }
    }

    public void setLocationOption(AMapLocationClientOption aMapLocationClientOption) {
        try {
            if (aMapLocationClientOption == null) {
                throw new IllegalArgumentException("LocationManagerOption参数不能为null");
            }
            zm5 zm5Var = this.b;
            if (zm5Var != null) {
                zm5Var.q(aMapLocationClientOption);
            }
            if (aMapLocationClientOption.b) {
                aMapLocationClientOption.b = false;
                JSONObject jSONObject = new JSONObject();
                if (!TextUtils.isEmpty(aMapLocationClientOption.c)) {
                    jSONObject.put("amap_loc_scenes_type", aMapLocationClientOption.c);
                }
                dq5.n(this.a, "O019", jSONObject);
            }
        } catch (Throwable th) {
            xp5.h(th, "AMClt", "sLocnO");
        }
    }

    public void setReGeoLocationCallback(IReGeoLocationCallback iReGeoLocationCallback) {
        zm5 zm5Var = this.b;
        if (zm5Var != null) {
            zm5Var.s(iReGeoLocationCallback);
        }
    }

    public void startAssistantLocation(WebView webView) {
        try {
            zm5 zm5Var = this.b;
            if (zm5Var != null) {
                zm5Var.m(webView);
            }
        } catch (Throwable th) {
            xp5.h(th, "AMClt", "sttAssL1");
        }
    }

    public void startLocation() {
        try {
            zm5 zm5Var = this.b;
            if (zm5Var != null) {
                zm5Var.J();
            }
        } catch (Throwable th) {
            xp5.h(th, "AMClt", "stl");
        }
    }

    public void stopAssistantLocation() {
        try {
            zm5 zm5Var = this.b;
            if (zm5Var != null) {
                zm5Var.k0();
            }
        } catch (Throwable th) {
            xp5.h(th, "AMClt", "stAssL");
        }
    }

    public void stopLocation() {
        try {
            zm5 zm5Var = this.b;
            if (zm5Var != null) {
                zm5Var.U();
            }
        } catch (Throwable th) {
            xp5.h(th, "AMClt", "stl");
        }
    }

    public void unRegisterLocationListener(AMapLocationListener aMapLocationListener) {
        try {
            zm5 zm5Var = this.b;
            if (zm5Var != null) {
                zm5Var.N(aMapLocationListener);
            }
        } catch (Throwable th) {
            xp5.h(th, "AMClt", "unRL");
        }
    }

    public AMapLocationClient(Context context, Intent intent) throws Exception {
        a(context);
        try {
            if (context == null) {
                throw new IllegalArgumentException("Context参数不能为null");
            }
            this.a = context.getApplicationContext();
            this.b = new zm5(this.a, intent, null);
        } catch (Throwable th) {
            xp5.h(th, "AMClt", "ne2");
        }
    }

    public AMapLocationClient(Looper looper, Context context) throws Exception {
        a(context);
        try {
            if (context == null) {
                throw new IllegalArgumentException("Context参数不能为null");
            }
            this.a = context.getApplicationContext();
            this.b = new zm5(this.a, null, looper);
        } catch (Throwable th) {
            xp5.h(th, "AMClt", "ne3");
        }
    }
}
