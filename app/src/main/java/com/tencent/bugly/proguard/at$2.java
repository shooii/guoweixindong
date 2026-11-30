package com.tencent.bugly.proguard;

import com.tencent.bugly.crashreport.crash.jni.NativeCrashHandler;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class at$2 implements Runnable {
    final /* synthetic */ at a;

    public at$2(at atVar) {
        this.a = atVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NativeCrashHandler.getInstance().unBlockSigquit(false);
    }
}
