package com.huawei.hmf.tasks.a;

import com.huawei.hmf.tasks.OnCompleteListener;
import com.huawei.hmf.tasks.Task;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class d$a implements Runnable {
    public final /* synthetic */ Task a;
    public final /* synthetic */ d b;

    public d$a(d dVar, Task task) {
        this.b = dVar;
        this.a = task;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.b.c) {
            try {
                OnCompleteListener<TResult> onCompleteListener = this.b.a;
                if (onCompleteListener != 0) {
                    onCompleteListener.onComplete((Task<TResult>) this.a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
