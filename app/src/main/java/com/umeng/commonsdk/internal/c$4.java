package com.umeng.commonsdk.internal;

import android.content.SharedPreferences;
import android.content.SharedPreferences$Editor;
import android.text.TextUtils;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.listener.OnGetOaidListener;
import com.umeng.commonsdk.statistics.idtracking.i;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class c$4 implements OnGetOaidListener {
    final /* synthetic */ c a;

    public c$4(c cVar) {
        this.a = cVar;
    }

    @Override // com.umeng.commonsdk.listener.OnGetOaidListener
    public void onGetOaid(String str) {
        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> OAID云控参数更新(不采集->采集)：采集完成");
        if (TextUtils.isEmpty(str)) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> oaid返回null或者空串，不需要 伪冷启动。");
            return;
        }
        try {
            SharedPreferences sharedPreferences = c.a(this.a).getSharedPreferences(i.a, 0);
            if (sharedPreferences != null) {
                SharedPreferences$Editor sharedPreferences$EditorEdit = sharedPreferences.edit();
                sharedPreferences$EditorEdit.putString(i.b, str);
                sharedPreferences$EditorEdit.commit();
            }
        } catch (Throwable unused) {
        }
        UMWorkDispatch.sendEvent(c.a(this.a), a.w, b.a(c.a(this.a)).a(), null);
    }
}
