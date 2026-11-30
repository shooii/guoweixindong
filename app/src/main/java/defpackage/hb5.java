package defpackage;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class hb5 {
    public final ib5 j = new ib5();

    public final void addCloseable(String str, AutoCloseable autoCloseable) {
        str.getClass();
        autoCloseable.getClass();
        ib5 ib5Var = this.j;
        if (ib5Var != null) {
            ib5Var.e(str, autoCloseable);
        }
    }

    public final void clear$lifecycle_viewmodel_release() {
        ib5 ib5Var = this.j;
        if (ib5Var != null) {
            ib5Var.f();
        }
        onCleared();
    }

    public final <T extends AutoCloseable> T getCloseable(String str) {
        str.getClass();
        ib5 ib5Var = this.j;
        if (ib5Var != null) {
            return (T) ib5Var.h(str);
        }
        return null;
    }

    public void addCloseable(AutoCloseable autoCloseable) {
        autoCloseable.getClass();
        ib5 ib5Var = this.j;
        if (ib5Var != null) {
            ib5Var.d(autoCloseable);
        }
    }

    public /* synthetic */ void addCloseable(Closeable closeable) {
        closeable.getClass();
        ib5 ib5Var = this.j;
        if (ib5Var != null) {
            ib5Var.d(closeable);
        }
    }

    public void onCleared() {
    }
}
