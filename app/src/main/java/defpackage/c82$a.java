package defpackage;

import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c82$a extends c82 {
    public final Throwable a;

    public c82$a(Throwable th) {
        this.a = th;
    }

    @Override // defpackage.c82
    public Object get() throws ExecutionException {
        throw new ExecutionException(this.a);
    }

    public String toString() {
        return super.toString() + "[status=FAILURE, cause=[" + this.a + "]]";
    }
}
