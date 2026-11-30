package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class re4$b implements Runnable {
    public final /* synthetic */ re4 a;

    public re4$b(re4 re4Var) {
        this.a = re4Var;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0034 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
    
        if (r1 == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0044, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0045, code lost:
    
        r3.run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004b, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x004c, code lost:
    
        defpackage.wn2.d("SequentialExecutor", "Exception while executing runnable " + r3, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        Runnable runnable;
        boolean z = false;
        boolean zInterrupted = false;
        while (true) {
            try {
                synchronized (this.a.a) {
                    if (z) {
                        runnable = (Runnable) this.a.a.poll();
                        if (runnable == null) {
                            this.a.d = re4$c.IDLE;
                        }
                    } else {
                        re4 re4Var = this.a;
                        re4$c re4_c = re4Var.d;
                        re4$c re4_c2 = re4$c.RUNNING;
                        if (re4_c != re4_c2) {
                            re4Var.e++;
                            re4Var.d = re4_c2;
                            z = true;
                            runnable = (Runnable) this.a.a.poll();
                            if (runnable == null) {
                                this.a.d = re4$c.IDLE;
                            }
                        }
                    }
                }
                if (zInterrupted) {
                    break;
                } else {
                    return;
                }
            } catch (Throwable th) {
                if (zInterrupted) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        Thread.currentThread().interrupt();
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            a();
        } catch (Error e) {
            synchronized (this.a.a) {
                this.a.d = re4$c.IDLE;
                throw e;
            }
        }
    }
}
