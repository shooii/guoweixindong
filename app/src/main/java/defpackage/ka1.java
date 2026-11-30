package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ka1 {
    public static final Executor a = new ka1$a();
    public static final Executor b = new ka1$b();

    public static Executor a() {
        return b;
    }

    public static Executor b() {
        return a;
    }
}
