package com.umeng.commonsdk.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences$Editor;
import android.text.TextUtils;
import com.umeng.analytics.pro.bg;
import com.umeng.commonsdk.UMConfigureImpl;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.idtracking.i;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class c$1 implements Runnable {
    final /* synthetic */ Context a;
    final /* synthetic */ boolean b;

    public c$1(Context context, boolean z) {
        this.a = context;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            SharedPreferences sharedPreferences = this.a.getSharedPreferences(i.a, 0);
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strA = bg.a(this.a);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (!TextUtils.isEmpty(strA) && sharedPreferences != null) {
                SharedPreferences$Editor sharedPreferences$EditorEdit = sharedPreferences.edit();
                sharedPreferences$EditorEdit.putString(i.c, (jCurrentTimeMillis2 - jCurrentTimeMillis) + "");
                sharedPreferences$EditorEdit.commit();
            }
            if (sharedPreferences != null) {
                SharedPreferences$Editor sharedPreferences$EditorEdit2 = sharedPreferences.edit();
                sharedPreferences$EditorEdit2.putString(i.b, strA);
                sharedPreferences$EditorEdit2.commit();
                UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: write oaid to sp complete.");
            }
            if (DeviceConfig.isHonorDevice() && sharedPreferences != null) {
                SharedPreferences$Editor sharedPreferences$EditorEdit3 = sharedPreferences.edit();
                sharedPreferences$EditorEdit3.putString(com.umeng.commonsdk.statistics.idtracking.c.b, strA);
                sharedPreferences$EditorEdit3.commit();
                UMRTLog.i(UMRTLog.RTLOG_TAG, "[ncc]: write oaid to sp complete.");
            }
            if (this.b) {
                UMConfigureImpl.removeInterruptFlag();
            }
        } catch (Throwable unused) {
        }
    }
}
