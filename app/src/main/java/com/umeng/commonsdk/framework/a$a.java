package com.umeng.commonsdk.framework;

import android.os.FileObserver;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.stateless.b;
import com.umeng.commonsdk.statistics.common.ULog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class a$a extends FileObserver {
    public a$a(String str) {
        super(str);
    }

    @Override // android.os.FileObserver
    public void onEvent(int i, String str) {
        if ((i & 8) != 8) {
            return;
        }
        ULog.d("--->>> envelope file created >>> " + str);
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> envelope file created >>> " + str);
        a.a(b.a);
    }
}
