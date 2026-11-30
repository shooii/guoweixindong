package defpackage;

import android.os.Build$VERSION;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class l92 {
    public final l92$c a;

    public l92(l92$c l92_c) {
        this.a = l92_c;
    }

    public static l92 b(Object obj) {
        if (obj == null) {
            return null;
        }
        return Build$VERSION.SDK_INT >= 31 ? new l92(new l92$b(obj)) : new l92(new l92$a(obj));
    }

    public Object a() {
        return this.a.a();
    }

    public boolean equals(Object obj) {
        if (obj instanceof l92) {
            return this.a.equals(((l92) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return this.a.toString();
    }
}
