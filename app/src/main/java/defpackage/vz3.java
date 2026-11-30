package defpackage;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class vz3 {
    public static final uz3 b = uz3.b();
    public static final vz3 c = new vz3();
    public final i33 a = i33.h(b);

    public static vz3 b() {
        return c;
    }

    public uz3 a() {
        try {
            return (uz3) this.a.a().get();
        } catch (InterruptedException | ExecutionException e) {
            throw new AssertionError("Unexpected error in QuirkSettings StateObservable", e);
        }
    }

    public void c(Executor executor, yj0 yj0Var) {
        this.a.c(executor, new vz3$a(yj0Var));
    }

    public void d(uz3 uz3Var) {
        this.a.g(uz3Var);
    }
}
