package com.huawei.hmf.tasks.a;

import com.huawei.hmf.tasks.OnFailureListener;
import com.huawei.hmf.tasks.Task;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class f$a implements Runnable {
    public final /* synthetic */ Task a;
    public final /* synthetic */ f b;

    public f$a(f fVar, Task task) {
        this.b = fVar;
        this.a = task;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.b.c) {
            try {
                OnFailureListener onFailureListener = this.b.a;
                if (onFailureListener != null) {
                    onFailureListener.onFailure(this.a.getException());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
