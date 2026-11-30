package com.huawei.hmf.tasks.a;

import com.huawei.hmf.tasks.Continuation;
import com.huawei.hmf.tasks.OnCompleteListener;
import com.huawei.hmf.tasks.Task;

/* JADX INFO: Add missing generic type declarations: [TResult] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class i$e<TResult> implements OnCompleteListener<TResult> {
    public final /* synthetic */ i a;
    public final /* synthetic */ Continuation b;

    public i$e(i iVar, i iVar2, Continuation continuation) {
        this.a = iVar2;
        this.b = continuation;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.huawei.hmf.tasks.OnCompleteListener
    public void onComplete(Task<TResult> task) {
        if (((i) task).c) {
            this.a.a();
            return;
        }
        try {
            this.a.a(this.b.then(task));
        } catch (Exception e) {
            this.a.a(e);
        }
    }
}
