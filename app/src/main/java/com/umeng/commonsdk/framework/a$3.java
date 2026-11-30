package com.umeng.commonsdk.framework;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.umeng.commonsdk.statistics.common.ULog;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class a$3 extends Handler {
    final /* synthetic */ a a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a$3(a aVar, Looper looper) {
        super(looper);
        this.a = aVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        if (i == 273) {
            ULog.d("--->>> handleMessage: recv MSG_PROCESS_NEXT msg.");
            try {
                a.f().tryLock(1L, TimeUnit.SECONDS);
                try {
                    a.g();
                } catch (Throwable unused) {
                }
                a.f().unlock();
                return;
            } catch (Throwable unused2) {
                return;
            }
        }
        if (i == 274) {
            a.i();
        } else {
            if (i != 512) {
                return;
            }
            a.h();
        }
    }
}
