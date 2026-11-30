package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class v74$b implements Serializable {
    public final Throwable exception;

    public v74$b(Throwable th) {
        th.getClass();
        this.exception = th;
    }

    public boolean equals(Object obj) {
        return (obj instanceof v74$b) && nc2.a(this.exception, ((v74$b) obj).exception);
    }

    public int hashCode() {
        return this.exception.hashCode();
    }

    public String toString() {
        return "Failure(" + this.exception + ')';
    }
}
