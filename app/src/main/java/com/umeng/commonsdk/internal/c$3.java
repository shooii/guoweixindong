package com.umeng.commonsdk.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences$Editor;
import android.text.TextUtils;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.listener.OnGetOaidListener;
import com.umeng.commonsdk.statistics.idtracking.i;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class c$3 implements OnGetOaidListener {
    final /* synthetic */ Context a;

    public c$3(Context context) {
        this.a = context;
    }

    @Override // com.umeng.commonsdk.listener.OnGetOaidListener
    public void onGetOaid(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = this.a.getSharedPreferences(i.a, 0);
            if (sharedPreferences == null || sharedPreferences.getString(i.b, "").equalsIgnoreCase(str)) {
                return;
            }
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 更新本地缓存OAID");
            SharedPreferences$Editor sharedPreferences$EditorEdit = sharedPreferences.edit();
            sharedPreferences$EditorEdit.putString(i.b, str);
            sharedPreferences$EditorEdit.commit();
        } catch (Throwable unused) {
        }
    }
}
