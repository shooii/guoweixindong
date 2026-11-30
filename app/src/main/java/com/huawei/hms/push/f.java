package com.huawei.hms.push;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class f extends Handler {
    private WeakReference<f$a> a;

    public f(f$a f_a) {
        this.a = new WeakReference<>(f_a);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        super.handleMessage(message);
        f$a f_a = this.a.get();
        if (f_a != null) {
            f_a.a(message);
        }
    }
}
