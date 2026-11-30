package defpackage;

import android.os.Process;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class zx1$c$a extends Thread {
    public final /* synthetic */ zx1$c a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zx1$c$a(zx1$c zx1_c, Runnable runnable) {
        super(runnable);
        this.a = zx1_c;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Process.setThreadPriority(9);
        super.run();
    }
}
