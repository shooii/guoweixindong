package com.huawei.hmf.tasks;

import com.huawei.hmf.tasks.a.i;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TaskCompletionSource<TResult> {
    public final i<TResult> task = new i<>();

    public TaskCompletionSource(CancellationToken cancellationToken) {
        cancellationToken.register(new TaskCompletionSource$1(this));
    }

    public static /* synthetic */ i access$000(TaskCompletionSource taskCompletionSource) {
        return taskCompletionSource.task;
    }

    public Task<TResult> getTask() {
        return this.task;
    }

    public void setException(Exception exc) {
        this.task.a(exc);
    }

    public void setResult(TResult tresult) {
        this.task.a(tresult);
    }

    public TaskCompletionSource() {
    }
}
