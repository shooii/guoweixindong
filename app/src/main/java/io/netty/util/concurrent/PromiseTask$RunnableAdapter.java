package io.netty.util.concurrent;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class PromiseTask$RunnableAdapter<T> implements Callable<T> {
    final T result;
    final Runnable task;

    public PromiseTask$RunnableAdapter(Runnable runnable, T t) {
        this.task = runnable;
        this.result = t;
    }

    @Override // java.util.concurrent.Callable
    public T call() {
        this.task.run();
        return this.result;
    }

    public String toString() {
        return "Callable(task: " + this.task + ", result: " + this.result + ')';
    }
}
