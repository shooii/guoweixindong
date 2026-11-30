package com.tencent.liteav.videobase.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class c$1 extends Handler {
    final /* synthetic */ c a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c$1(c cVar, Looper looper) {
        super(looper);
        this.a = cVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int size;
        c$a[] c_aArr;
        if (message.what != 1) {
            super.handleMessage(message);
            return;
        }
        c cVar = this.a;
        while (true) {
            synchronized (cVar.b) {
                try {
                    size = cVar.c.size();
                    if (size <= 0) {
                        return;
                    }
                    c_aArr = new c$a[size];
                    cVar.c.toArray(c_aArr);
                    cVar.c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (int i = 0; i < size; i++) {
                c$a c_a = c_aArr[i];
                int size2 = c_a.b.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    c$b c_b = c_a.b.get(i2);
                    if (!c_b.d) {
                        c_b.b.onReceive(cVar.a, c_a.a);
                    }
                }
            }
        }
    }
}
