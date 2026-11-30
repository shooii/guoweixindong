package io.netty.util;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ThreadDeathWatcher$Watcher implements Runnable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final List<ThreadDeathWatcher$Entry> watchees;

    private ThreadDeathWatcher$Watcher() {
        this.watchees = new ArrayList();
    }

    private void fetchWatchees() {
        while (true) {
            ThreadDeathWatcher$Entry threadDeathWatcher$Entry = (ThreadDeathWatcher$Entry) ThreadDeathWatcher.access$100().poll();
            if (threadDeathWatcher$Entry == null) {
                return;
            }
            boolean z = threadDeathWatcher$Entry.isWatch;
            List<ThreadDeathWatcher$Entry> list = this.watchees;
            if (z) {
                list.add(threadDeathWatcher$Entry);
            } else {
                list.remove(threadDeathWatcher$Entry);
            }
        }
    }

    private void notifyWatchees() {
        List<ThreadDeathWatcher$Entry> list = this.watchees;
        int i = 0;
        while (i < list.size()) {
            ThreadDeathWatcher$Entry threadDeathWatcher$Entry = list.get(i);
            if (threadDeathWatcher$Entry.thread.isAlive()) {
                i++;
            } else {
                list.remove(i);
                try {
                    threadDeathWatcher$Entry.task.run();
                } catch (Throwable th) {
                    ThreadDeathWatcher.access$300().warn("Thread death watcher task raised an exception:", th);
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            fetchWatchees();
            notifyWatchees();
            fetchWatchees();
            notifyWatchees();
            try {
                Thread.sleep(1000L);
            } catch (InterruptedException unused) {
            }
            if (this.watchees.isEmpty() && ThreadDeathWatcher.access$100().isEmpty()) {
                ThreadDeathWatcher.access$200().compareAndSet(true, false);
                if (ThreadDeathWatcher.access$100().isEmpty() || !ThreadDeathWatcher.access$200().compareAndSet(false, true)) {
                    return;
                }
            }
        }
    }

    public /* synthetic */ ThreadDeathWatcher$Watcher(ThreadDeathWatcher$1 threadDeathWatcher$1) {
        this();
    }
}
