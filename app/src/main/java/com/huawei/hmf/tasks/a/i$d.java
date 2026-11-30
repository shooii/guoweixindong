package com.huawei.hmf.tasks.a;

import com.huawei.hmf.tasks.Continuation;
import com.huawei.hmf.tasks.OnCompleteListener;
import com.huawei.hmf.tasks.Task;
import com.huawei.hmf.tasks.TaskExecutors;

/* JADX INFO: Add missing generic type declarations: [TResult] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class i$d<TResult> implements OnCompleteListener<TResult> {
    public final /* synthetic */ Continuation a;
    public final /* synthetic */ i b;

    public i$d(i iVar, Continuation continuation, i iVar2) {
        this.a = continuation;
        this.b = iVar2;
    }

    @Override // com.huawei.hmf.tasks.OnCompleteListener
    public void onComplete(Task<TResult> task) {
        try {
            Task task2 = (Task) this.a.then(task);
            if (task2 == null) {
                this.b.a((Exception) new NullPointerException("Continuation returned null"));
            } else {
                ((i) task2).addOnCompleteListener(TaskExecutors.uiThread(), new i$d$a(this));
            }
        } catch (Exception e) {
            this.b.a(e);
        }
    }
}
