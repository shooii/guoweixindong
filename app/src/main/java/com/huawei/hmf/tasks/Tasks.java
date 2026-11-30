package com.huawei.hmf.tasks;

import android.os.Looper;
import com.huawei.hmf.tasks.a.i;
import com.huawei.hmf.tasks.a.j;
import com.huawei.hmf.tasks.a.j$d;
import defpackage.uk5;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Tasks {
    public static j IMPL = new j();

    public static Task<List<Task<?>>> allOf(Task<?>... taskArr) {
        return j.a(Arrays.asList(taskArr));
    }

    public static <TResult> TResult await(Task<TResult> task, long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        j jVar = IMPL;
        jVar.getClass();
        if (Looper.myLooper() == Looper.getMainLooper()) {
            uk5.a("await must not be called on the UI thread");
            return null;
        }
        if (!task.isComplete()) {
            j$d j_d = new j$d();
            ((i) task).addOnSuccessListener(TaskExecutors.uiThread(), j_d).addOnFailureListener(j_d);
            if (!j_d.a.await(j, timeUnit)) {
                throw new TimeoutException("Timed out waiting for Task");
            }
        }
        return (TResult) jVar.a(task);
    }

    public static <TResult> Task<TResult> call(Callable<TResult> callable) {
        return IMPL.a(TaskExecutors.immediate(), callable);
    }

    public static <TResult> Task<TResult> callInBackground(Callable<TResult> callable) {
        return IMPL.a(TaskExecutors.background(), callable);
    }

    public static <TResult> Task<TResult> fromCanceled() {
        i iVar = new i();
        iVar.a();
        return iVar;
    }

    public static <TResult> Task<TResult> fromException(Exception exc) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        taskCompletionSource.setException(exc);
        return taskCompletionSource.getTask();
    }

    public static <TResult> Task<TResult> fromResult(TResult tresult) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        taskCompletionSource.setResult(tresult);
        return taskCompletionSource.getTask();
    }

    public static Task<Void> join(Task<?>... taskArr) {
        return j.b(Arrays.asList(taskArr));
    }

    public static <TResult> Task<List<TResult>> successOf(Task<?>... taskArr) {
        return j.c(Arrays.asList(taskArr));
    }

    public static Task<List<Task<?>>> allOf(Collection<? extends Task<?>> collection) {
        return j.a(collection);
    }

    public static Task<Void> join(Collection<? extends Task<?>> collection) {
        return j.b(collection);
    }

    public static <TResult> Task<List<TResult>> successOf(Collection<? extends Task<TResult>> collection) {
        return j.c(collection);
    }

    public static <TResult> Task<TResult> callInBackground(Executor executor, Callable<TResult> callable) {
        return IMPL.a(executor, callable);
    }

    public static <TResult> TResult await(Task<TResult> task) throws ExecutionException, InterruptedException {
        j jVar = IMPL;
        jVar.getClass();
        if (Looper.myLooper() != Looper.getMainLooper()) {
            if (task.isComplete()) {
                return (TResult) jVar.a(task);
            }
            j$d j_d = new j$d();
            ((i) task).addOnSuccessListener(TaskExecutors.uiThread(), j_d).addOnFailureListener(j_d);
            j_d.a.await();
            return (TResult) jVar.a(task);
        }
        uk5.a("await must not be called on the UI thread");
        return null;
    }
}
