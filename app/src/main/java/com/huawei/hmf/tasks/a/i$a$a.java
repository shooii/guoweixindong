package com.huawei.hmf.tasks.a;

import com.huawei.hmf.tasks.OnCompleteListener;
import com.huawei.hmf.tasks.Task;

/* JADX INFO: Add missing generic type declarations: [TContinuationResult] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class i$a$a<TContinuationResult> implements OnCompleteListener<TContinuationResult> {
    public final /* synthetic */ i$a a;

    public i$a$a(i$a i_a) {
        this.a = i_a;
    }

    @Override // com.huawei.hmf.tasks.OnCompleteListener
    public void onComplete(Task<TContinuationResult> task) {
        if (task.isSuccessful()) {
            this.a.b.a(task.getResult());
            return;
        }
        boolean z = ((i) task).c;
        i$a i_a = this.a;
        if (z) {
            i_a.b.a();
        } else {
            i_a.b.a(task.getException());
        }
    }
}
