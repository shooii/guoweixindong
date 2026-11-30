package com.tencent.liteav.base.util;

import android.os.HandlerThread;
import android.os.Looper;
import com.tencent.liteav.base.annotations.JNINamespace;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav")
public class HandlerThreadHolder {
    private final HandlerThread mHandlerThread;

    public HandlerThreadHolder(String str) {
        HandlerThread handlerThread;
        try {
            handlerThread = new HandlerThread(str);
        } catch (Throwable th) {
            LiteavLog.e("HandlerThreadHolder", "HandlerThreadHolder failed.", th);
            handlerThread = null;
        }
        this.mHandlerThread = handlerThread;
    }

    public Looper getLooper() {
        try {
            return this.mHandlerThread.getLooper();
        } catch (Throwable th) {
            LiteavLog.e("HandlerThreadHolder", "getLooper failed.", th);
            return null;
        }
    }

    public void start() {
        try {
            this.mHandlerThread.start();
        } catch (Throwable th) {
            LiteavLog.e("HandlerThreadHolder", "start failed.", th);
        }
    }
}
