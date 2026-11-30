package com.huawei.hmf.tasks.a;

import com.huawei.hmf.tasks.OnCanceledListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class b$a implements Runnable {
    public final /* synthetic */ b a;

    public b$a(b bVar) {
        this.a = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.a.c) {
            try {
                OnCanceledListener onCanceledListener = this.a.a;
                if (onCanceledListener != null) {
                    onCanceledListener.onCanceled();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
