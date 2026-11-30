package com.amap.api.mapcore2d;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import cn.jpush.android.service.WakedResultReceiver;
import com.autonavi.amap.mapcore2d.Inner_3dMap_location;
import com.autonavi.amap.mapcore2d.Inner_3dMap_locationOption;
import com.autonavi.amap.mapcore2d.Inner_3dMap_locationOption$Inner_3dMap_Enum_LocationProtocol;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class gi {
    Context a;
    private go e;
    private gn f;
    private gq h;
    private ConnectivityManager i;
    private gs j;
    private Inner_3dMap_locationOption l;
    private gi$a g = null;
    boolean b = false;
    private StringBuilder k = new StringBuilder();
    String c = null;
    private gg m = null;
    long d = 0;
    private final String n = "\"status\":\"0\"";
    private final String o = "</body></html>";

    public gi(Context context) {
        this.a = null;
        this.e = null;
        this.f = null;
        this.h = null;
        this.i = null;
        this.j = null;
        this.l = null;
        try {
            Context applicationContext = context.getApplicationContext();
            this.a = applicationContext;
            gy.b(applicationContext);
            a(this.a);
            this.l = new Inner_3dMap_locationOption();
            if (this.e == null) {
                go goVar = new go(this.a, (WifiManager) gy.a(this.a, "wifi"));
                this.e = goVar;
                goVar.a(this.b);
            }
            if (this.f == null) {
                this.f = new gn(this.a);
            }
            if (this.h == null) {
                this.h = gq.a(this.a);
            }
            if (this.i == null) {
                this.i = (ConnectivityManager) gy.a(this.a, "connectivity");
            }
            this.j = new gs();
            c();
        } catch (Throwable th) {
            gu.a(th, "MapNetLocation", "<init>");
        }
    }

    private void c() {
        try {
            if (this.g == null) {
                this.g = new gi$a(this, (byte) 0);
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
            intentFilter.addAction("android.net.wifi.SCAN_RESULTS");
            this.a.registerReceiver(this.g, intentFilter);
            this.e.b(false);
            this.f.f();
        } catch (Throwable th) {
            gu.a(th, "MapNetLocation", "initBroadcastListener");
        }
    }

    private gg d() throws Exception {
        byte[] bArr;
        String str;
        StringBuilder sb;
        StringBuilder sb2;
        StringBuilder sb3;
        StringBuilder sb4;
        String str2;
        gg ggVar = new gg("");
        go goVar = this.e;
        if (goVar != null && goVar.g()) {
            ggVar.setErrorCode(15);
            return ggVar;
        }
        try {
            gs gsVar = this.j;
            if (gsVar == null) {
                gsVar = new gs();
                this.j = gsVar;
            }
            gsVar.a(this.a, this.l.isNeedAddress(), this.l.isOffset(), this.f, this.e, this.i, this.c);
            gj gjVar = new gj();
            try {
                try {
                    ey eyVarA = this.h.a(this.h.a(this.a, this.j.a(), gu.a()));
                    if (eyVarA != null) {
                        bArr = eyVarA.a;
                        str = eyVarA.c;
                    } else {
                        bArr = null;
                        str = "";
                    }
                    if (bArr == null || bArr.length == 0) {
                        ggVar.setErrorCode(4);
                        this.k.append("please check the network");
                        if (!TextUtils.isEmpty(str)) {
                            this.k.append(" #csid:" + str);
                        }
                        ggVar.setLocationDetail(this.k.toString());
                        return ggVar;
                    }
                    String str3 = new String(bArr, "UTF-8");
                    if (str3.contains("\"status\":\"0\"")) {
                        return gjVar.a(str3, this.a, eyVarA);
                    }
                    if (str3.contains("</body></html>")) {
                        ggVar.setErrorCode(5);
                        go goVar2 = this.e;
                        if (goVar2 == null || !goVar2.a(this.i)) {
                            sb4 = this.k;
                            str2 = "request may be intercepted";
                        } else {
                            sb4 = this.k;
                            str2 = "make sure you are logged in to the network";
                        }
                        sb4.append(str2);
                        if (!TextUtils.isEmpty(str)) {
                            this.k.append(" #csid:" + str);
                        }
                        ggVar.setLocationDetail(this.k.toString());
                        return ggVar;
                    }
                    byte[] bArrA = gp.a(bArr);
                    if (bArrA == null) {
                        ggVar.setErrorCode(5);
                        this.k.append("decrypt response data error");
                        if (!TextUtils.isEmpty(str)) {
                            this.k.append(" #csid:" + str);
                        }
                        ggVar.setLocationDetail(this.k.toString());
                        return ggVar;
                    }
                    gg ggVarA = gjVar.a(bArrA);
                    if (ggVarA != null) {
                        this.c = ggVarA.a();
                        if (ggVarA.getErrorCode() == 0) {
                            if (gk.a(ggVarA)) {
                                ggVarA.e();
                                if (ggVarA.getErrorCode() == 0 && ggVarA.getLocationType() == 0) {
                                    if ("-5".equals(ggVarA.d()) || WakedResultReceiver.CONTEXT_KEY.equals(ggVarA.d()) || WakedResultReceiver.WAKE_TYPE_KEY.equals(ggVarA.d()) || "14".equals(ggVarA.d()) || "24".equals(ggVarA.d()) || "-1".equals(ggVarA.d())) {
                                        ggVarA.setLocationType(5);
                                    } else {
                                        ggVarA.setLocationType(6);
                                    }
                                    this.k.append(ggVarA.d());
                                    if (!TextUtils.isEmpty(str)) {
                                        sb = this.k;
                                        sb2 = new StringBuilder(" #csid:");
                                        sb2.append(str);
                                        sb.append(sb2.toString());
                                    }
                                }
                            } else {
                                String strB = ggVarA.b();
                                ggVarA.setErrorCode(6);
                                StringBuilder sb5 = this.k;
                                StringBuilder sb6 = new StringBuilder("location faile retype:");
                                sb6.append(ggVarA.d());
                                sb6.append(" rdesc:");
                                if (strB == null) {
                                    strB = "null";
                                }
                                sb6.append(strB);
                                sb5.append(sb6.toString());
                                if (!TextUtils.isEmpty(str)) {
                                    sb = this.k;
                                    sb2 = new StringBuilder(" #csid:");
                                    sb2.append(str);
                                    sb.append(sb2.toString());
                                }
                            }
                            sb3 = this.k;
                        } else if (!TextUtils.isEmpty(str)) {
                            sb3 = new StringBuilder();
                            sb3.append(ggVarA.getLocationDetail());
                            sb3.append(" #csid:");
                            sb3.append(str);
                        }
                        return ggVarA;
                    }
                    ggVarA = new gg("");
                    ggVarA.setErrorCode(5);
                    this.k.append("location is null");
                    if (!TextUtils.isEmpty(str)) {
                        sb = this.k;
                        sb2 = new StringBuilder(" #csid:");
                        sb2.append(str);
                        sb.append(sb2.toString());
                    }
                    sb3 = this.k;
                    ggVarA.setLocationDetail(sb3.toString());
                    return ggVarA;
                } catch (Throwable th) {
                    gu.a(th, "MapNetLocation", "getApsLoc req");
                    ggVar.setErrorCode(4);
                    this.k.append("please check the network");
                    ggVar.setLocationDetail(this.k.toString());
                    return ggVar;
                }
            } catch (Throwable th2) {
                gu.a(th2, "MapNetLocation", "getApsLoc buildV4Dot2");
                ggVar.setErrorCode(3);
                this.k.append("buildV4Dot2 error " + th2.getMessage());
                ggVar.setLocationDetail(this.k.toString());
                return ggVar;
            }
        } catch (Throwable th3) {
            gu.a(th3, "MapNetLocation", "getApsLoc");
            this.k.append("get parames error:" + th3.getMessage());
            ggVar.setErrorCode(3);
            ggVar.setLocationDetail(this.k.toString());
            return ggVar;
        }
    }

    public final Inner_3dMap_location a() {
        if (this.k.length() > 0) {
            StringBuilder sb = this.k;
            sb.delete(0, sb.length());
        }
        if (a(this.d) && gk.a(this.m)) {
            return this.m;
        }
        this.d = gy.b();
        if (this.a == null) {
            this.k.append("context is null");
            Inner_3dMap_location inner_3dMap_location = new Inner_3dMap_location("");
            inner_3dMap_location.setErrorCode(1);
            inner_3dMap_location.setLocationDetail(this.k.toString());
            return inner_3dMap_location;
        }
        try {
            this.f.f();
        } catch (Throwable th) {
            gu.a(th, "MapNetLocation", "getLocation getCgiListParam");
        }
        try {
            this.e.b(true);
        } catch (Throwable th2) {
            gu.a(th2, "MapNetLocation", "getLocation getScanResultsParam");
        }
        try {
            gg ggVarD = d();
            this.m = ggVarD;
            this.m = a(ggVarD, new String[0]);
        } catch (Throwable th3) {
            gu.a(th3, "MapNetLocation", "getLocation getScanResultsParam");
        }
        return this.m;
    }

    public final void b() {
        gi$a gi_a;
        this.b = false;
        this.c = null;
        try {
            Context context = this.a;
            if (context != null && (gi_a = this.g) != null) {
                context.unregisterReceiver(gi_a);
            }
            gn gnVar = this.f;
            if (gnVar != null) {
                gnVar.g();
            }
            go goVar = this.e;
            if (goVar != null) {
                goVar.h();
            }
            this.g = null;
        } catch (Throwable unused) {
            this.g = null;
        }
    }

    public static /* synthetic */ go a(gi giVar) {
        return giVar.e;
    }

    private static gg a(gg ggVar, String... strArr) {
        if (strArr == null || strArr.length == 0) {
            return gc.a().a(ggVar);
        }
        if (strArr[0].equals("shake")) {
            return gc.a().a(ggVar);
        }
        if (!strArr[0].equals("fusion")) {
            return ggVar;
        }
        gc.a();
        return gc.b(ggVar);
    }

    private void a(Context context) {
        try {
            if (context.checkCallingOrSelfPermission(db.c("EYW5kcm9pZC5wZXJtaXNzaW9uLldSSVRFX1NFQ1VSRV9TRVRUSU5HUw==")) == 0) {
                this.b = true;
            }
        } catch (Throwable unused) {
        }
    }

    public final void a(Inner_3dMap_locationOption inner_3dMap_locationOption) {
        this.l = inner_3dMap_locationOption;
        if (inner_3dMap_locationOption == null) {
            inner_3dMap_locationOption = new Inner_3dMap_locationOption();
            this.l = inner_3dMap_locationOption;
        }
        try {
            go goVar = this.e;
            inner_3dMap_locationOption.isWifiActiveScan();
            goVar.c(this.l.isWifiScan());
        } catch (Throwable unused) {
        }
        try {
            this.h.a(this.l.getHttpTimeOut(), this.l.getLocationProtocol().equals(Inner_3dMap_locationOption$Inner_3dMap_Enum_LocationProtocol.HTTPS));
        } catch (Throwable unused2) {
        }
    }

    private boolean a(long j) {
        if (gy.b() - j < 800) {
            return (gk.a(this.m) ? gy.a() - this.m.getTime() : 0L) <= 10000;
        }
        return false;
    }
}
