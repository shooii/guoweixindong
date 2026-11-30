package okio;

import defpackage.y55;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class AsyncTimeout$Watchdog extends Thread {
    public AsyncTimeout$Watchdog() {
        super("Okio Watchdog");
        setDaemon(true);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        while (true) {
            try {
                AsyncTimeout$Companion asyncTimeout$Companion = AsyncTimeout.Companion;
                ReentrantLock lock = asyncTimeout$Companion.getLock();
                lock.lock();
                try {
                    AsyncTimeout asyncTimeoutAwaitTimeout$okio = asyncTimeout$Companion.awaitTimeout$okio();
                    if (asyncTimeoutAwaitTimeout$okio == AsyncTimeout.access$getHead$cp()) {
                        AsyncTimeout.access$setHead$cp(null);
                        lock.unlock();
                        return;
                    } else {
                        y55 y55Var = y55.a;
                        lock.unlock();
                        if (asyncTimeoutAwaitTimeout$okio != null) {
                            asyncTimeoutAwaitTimeout$okio.timedOut();
                        }
                    }
                } catch (Throwable th) {
                    lock.unlock();
                    throw th;
                }
            } catch (InterruptedException unused) {
            }
        }
    }
}
