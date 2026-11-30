package com.umeng.commonsdk.stateless;

import android.content.Context;
import android.os.Looper;
import android.widget.Toast;
import com.umeng.commonsdk.debug.UMLogCommon;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class UMSLEnvelopeBuild$1 extends Thread {
    final /* synthetic */ Context a;
    final /* synthetic */ UMSLEnvelopeBuild b;

    public UMSLEnvelopeBuild$1(UMSLEnvelopeBuild uMSLEnvelopeBuild, Context context) {
        this.b = uMSLEnvelopeBuild;
        this.a = context;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            Looper.prepare();
            Toast.makeText(this.a.getApplicationContext(), UMLogCommon.SC_10015, 1).show();
            Looper.loop();
        } catch (Throwable unused) {
        }
    }
}
