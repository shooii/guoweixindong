package defpackage;

import android.os.ConditionVariable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class uh4$a extends Thread {
    public final /* synthetic */ ConditionVariable a;
    public final /* synthetic */ uh4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uh4$a(uh4 uh4Var, String str, ConditionVariable conditionVariable) {
        super(str);
        this.b = uh4Var;
        this.a = conditionVariable;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        synchronized (this.b) {
            this.a.open();
            uh4.i(this.b);
            uh4.j(this.b).f();
        }
    }
}
