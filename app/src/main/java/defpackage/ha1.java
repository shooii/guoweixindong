package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ha1 implements eh1 {
    public static ha1 a() {
        return ha1$a.a();
    }

    public static Executor b() {
        return (Executor) dw3.c(ga1.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    public Executor c() {
        return b();
    }

    @Override // defpackage.hz3
    public /* bridge */ /* synthetic */ Object get() {
        return c();
    }
}
