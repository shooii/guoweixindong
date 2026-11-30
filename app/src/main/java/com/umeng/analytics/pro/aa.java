package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences$Editor;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.UMUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
class aa implements z {
    private long a = AnalyticsConfig.kContinueSessionMillis;

    @Override // com.umeng.analytics.pro.z
    public String a(Context context) {
        String appkey = UMUtils.getAppkey(context);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (appkey == null) {
            tl5.a("Appkey is null or empty, Please check!");
            return null;
        }
        return UMUtils.MD5(jCurrentTimeMillis + appkey + "02:00:00:00:00:00");
    }

    @Override // com.umeng.analytics.pro.z
    public long a() {
        return this.a;
    }

    @Override // com.umeng.analytics.pro.z
    public void a(long j) {
        this.a = j;
    }

    @Override // com.umeng.analytics.pro.z
    public boolean a(long j, long j2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return (j == 0 || jCurrentTimeMillis - j >= this.a) && j2 > 0 && jCurrentTimeMillis - j2 > this.a;
    }

    @Override // com.umeng.analytics.pro.z
    public void a(Context context, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            SharedPreferences$Editor sharedPreferences$EditorEdit = PreferenceWrapper.getDefault(context).edit();
            sharedPreferences$EditorEdit.putString("session_id", str);
            sharedPreferences$EditorEdit.putLong(x.b, 0L);
            sharedPreferences$EditorEdit.putLong(x.e, jCurrentTimeMillis);
            sharedPreferences$EditorEdit.putLong(x.f, 0L);
            sharedPreferences$EditorEdit.commit();
        } catch (Exception unused) {
        }
    }
}
