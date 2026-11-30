package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.commonsdk.service.UMGlobalContext;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ct implements cp {
    private int a;

    public ct(int i) {
        this.a = i;
    }

    @Override // com.umeng.analytics.pro.cp
    public boolean a() {
        SharedPreferences sharedPreferencesA;
        try {
            Context appContext = UMGlobalContext.getAppContext();
            return (appContext == null || (sharedPreferencesA = cz.a(appContext)) == null || sharedPreferencesA.getInt("cl_count", 0) < this.a) ? false : true;
        } catch (Throwable unused) {
        }
    }

    @Override // com.umeng.analytics.pro.cp
    public boolean b() {
        return !a();
    }

    @Override // com.umeng.analytics.pro.cp
    public long c() {
        return 0L;
    }
}
