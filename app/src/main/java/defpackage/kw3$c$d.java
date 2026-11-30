package defpackage;

import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final enum kw3$c$d extends kw3$c {
    public kw3$c$d(String str, int i) {
        super(str, i, null);
    }

    @Override // defpackage.kw3$c, defpackage.jw3
    public boolean apply(@CheckForNull Object obj) {
        return obj != null;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "Predicates.notNull()";
    }
}
