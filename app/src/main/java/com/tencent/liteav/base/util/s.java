package com.tencent.liteav.base.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class s extends Handler {
    private int a;
    private boolean b;
    private final s$a c;

    public s(Looper looper, s$a s_a) {
        super(looper);
        this.b = false;
        this.c = s_a;
    }

    public final synchronized void a() {
        b();
        this.a = 200;
        this.b = true;
        sendEmptyMessageDelayed(0, 0L);
    }

    public final synchronized void b() {
        while (hasMessages(0)) {
            try {
                removeMessages(0);
            } catch (Throwable th) {
                throw th;
            }
        }
        this.b = false;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        synchronized (this) {
            try {
                if (this.b) {
                    removeMessages(0);
                    sendEmptyMessageDelayed(0, this.a);
                    s$a s_a = this.c;
                    if (s_a != null) {
                        s_a.onTimeout();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
