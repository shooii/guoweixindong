package com.huawei.hmf.tasks.a;

import com.huawei.hmf.tasks.TaskCompletionSource;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class j$a implements Runnable {
    public final /* synthetic */ TaskCompletionSource a;
    public final /* synthetic */ Callable b;

    public j$a(j jVar, TaskCompletionSource taskCompletionSource, Callable callable) {
        this.a = taskCompletionSource;
        this.b = callable;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.a.setResult(this.b.call());
        } catch (Exception e) {
            this.a.setException(e);
        }
    }
}
