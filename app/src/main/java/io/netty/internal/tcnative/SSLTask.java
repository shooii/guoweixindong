package io.netty.internal.tcnative;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
abstract class SSLTask implements Runnable {
    private static final Runnable NOOP = new SSLTask$1();
    private boolean complete;
    protected boolean didRun;
    private int returnValue;
    private final long ssl;

    public SSLTask(long j) {
        this.ssl = j;
    }

    public static /* synthetic */ int access$002(SSLTask sSLTask, int i) {
        sSLTask.returnValue = i;
        return i;
    }

    public static /* synthetic */ boolean access$102(SSLTask sSLTask, boolean z) {
        sSLTask.complete = z;
        return z;
    }

    public final void run(Runnable runnable) {
        if (this.didRun) {
            runnable.run();
        } else {
            this.didRun = true;
            runTask(this.ssl, new SSLTask$2(this, runnable));
        }
    }

    public abstract void runTask(long j, SSLTask$TaskCallback sSLTask$TaskCallback);

    @Override // java.lang.Runnable
    public final void run() {
        run(NOOP);
    }
}
