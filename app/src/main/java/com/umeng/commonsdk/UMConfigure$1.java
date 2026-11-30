package com.umeng.commonsdk;

import android.content.Context;
import android.os.Looper;
import android.widget.Toast;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class UMConfigure$1 extends Thread {
    final /* synthetic */ Context a;

    public UMConfigure$1(Context context) {
        this.a = context;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            Looper.prepare();
            Toast.makeText(this.a, "SDK 初始化失败，请检查是否集成umeng-asms-1.2.X.aar库。", 1).show();
            Looper.loop();
        } catch (Throwable unused) {
        }
    }
}
