package com.amap.api.services.core;

import android.content.Context;
import com.amap.api.col.s.at;
import com.amap.api.col.s.bt;
import com.amap.api.col.s.bx;
import com.amap.api.col.s.ca;
import com.amap.api.col.s.i;
import com.amap.api.col.s.j;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ServiceSettings {
    public static final String CHINESE = "zh-CN";
    public static final String ENGLISH = "en";
    public static final int HTTP = 1;
    public static final int HTTPS = 2;
    private static ServiceSettings c;
    private String a = "zh-CN";
    private int b = 1;
    private int d = 20000;
    private int e = 20000;

    private ServiceSettings() {
    }

    public static ServiceSettings getInstance() {
        ServiceSettings serviceSettings = c;
        if (serviceSettings != null) {
            return serviceSettings;
        }
        ServiceSettings serviceSettings2 = new ServiceSettings();
        c = serviceSettings2;
        return serviceSettings2;
    }

    public static synchronized void updatePrivacyAgree(Context context, boolean z) {
        ca.a(context, z, i.a(false));
    }

    public static synchronized void updatePrivacyShow(Context context, boolean z, boolean z2) {
        ca.a(context, z, z2, i.a(false));
    }

    public void destroyInnerAsynThreadPool() {
        try {
            at.b();
        } catch (Throwable th) {
            j.a(th, "ServiceSettings", "destroyInnerAsynThreadPool");
        }
    }

    public int getConnectionTimeOut() {
        return this.d;
    }

    public String getLanguage() {
        return this.a;
    }

    public int getProtocol() {
        return this.b;
    }

    public int getSoTimeOut() {
        return this.e;
    }

    public void setApiKey(String str) {
        bt.a(str);
    }

    public void setConnectionTimeOut(int i) {
        if (i < 5000) {
            this.d = 5000;
        } else if (i > 30000) {
            this.d = 30000;
        } else {
            this.d = i;
        }
    }

    public void setLanguage(String str) {
        this.a = str;
    }

    public void setProtocol(int i) {
        this.b = i;
        bx.a().a(this.b == 2);
    }

    public void setSoTimeOut(int i) {
        if (i < 5000) {
            this.e = 5000;
        } else if (i > 30000) {
            this.e = 30000;
        } else {
            this.e = i;
        }
    }
}
