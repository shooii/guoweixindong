package io.netty.util;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ThreadDeathWatcher$Entry {
    final boolean isWatch;
    final Runnable task;
    final Thread thread;

    public ThreadDeathWatcher$Entry(Thread thread, Runnable runnable, boolean z) {
        this.thread = thread;
        this.task = runnable;
        this.isWatch = z;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ThreadDeathWatcher$Entry)) {
            return false;
        }
        ThreadDeathWatcher$Entry threadDeathWatcher$Entry = (ThreadDeathWatcher$Entry) obj;
        return this.thread == threadDeathWatcher$Entry.thread && this.task == threadDeathWatcher$Entry.task;
    }

    public int hashCode() {
        return this.task.hashCode() ^ this.thread.hashCode();
    }
}
