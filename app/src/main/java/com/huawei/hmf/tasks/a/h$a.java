package com.huawei.hmf.tasks.a;

import com.huawei.hmf.tasks.OnSuccessListener;
import com.huawei.hmf.tasks.Task;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class h$a implements Runnable {
    public final /* synthetic */ Task a;
    public final /* synthetic */ h b;

    public h$a(h hVar, Task task) {
        this.b = hVar;
        this.a = task;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.b.c) {
            try {
                OnSuccessListener<TResult> onSuccessListener = this.b.a;
                if (onSuccessListener != 0) {
                    onSuccessListener.onSuccess((TResult) this.a.getResult());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
