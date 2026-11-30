package defpackage;

import android.os.SystemClock;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ci$b implements Runnable {
    public final /* synthetic */ ci a;

    public ci$b(ci ciVar) {
        this.a = ciVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.a.d) {
            try {
                long jUptimeMillis = SystemClock.uptimeMillis();
                ci ciVar = this.a;
                if (jUptimeMillis - ciVar.h < ciVar.e) {
                    return;
                }
                if (ciVar.g != 0) {
                    return;
                }
                Runnable runnable = ciVar.c;
                if (runnable == null) {
                    throw new IllegalStateException("mOnAutoCloseCallback is null but it should have been set before use. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
                }
                runnable.run();
                cs4 cs4Var = this.a.i;
                if (cs4Var != null && cs4Var.isOpen()) {
                    try {
                        this.a.i.close();
                    } catch (IOException e) {
                        pj4.a(e);
                    }
                    this.a.i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
