package com.huawei.hmf.tasks.a;

import com.huawei.hmf.tasks.OnSuccessListener;
import com.huawei.hmf.tasks.SuccessContinuation;
import com.huawei.hmf.tasks.Task;
import com.huawei.hmf.tasks.TaskExecutors;

/* JADX INFO: Add missing generic type declarations: [TResult] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class i$a<TResult> implements OnSuccessListener<TResult> {
    public final /* synthetic */ SuccessContinuation a;
    public final /* synthetic */ i b;

    public i$a(i iVar, SuccessContinuation successContinuation, i iVar2) {
        this.a = successContinuation;
        this.b = iVar2;
    }

    @Override // com.huawei.hmf.tasks.OnSuccessListener
    public void onSuccess(TResult tresult) {
        try {
            Task taskThen = this.a.then(tresult);
            if (taskThen == null) {
                this.b.a((Exception) new NullPointerException("SuccessContinuation returned null"));
            } else {
                ((i) taskThen).addOnCompleteListener(TaskExecutors.uiThread(), new i$a$a(this));
            }
        } catch (Exception e) {
            this.b.a(e);
        }
    }
}
