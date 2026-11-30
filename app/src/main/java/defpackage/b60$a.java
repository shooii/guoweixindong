package defpackage;

import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class b60$a {
    public final LinkedHashSet a = new LinkedHashSet();
    public String b;

    public b60 a() {
        return new b60(this.a, this.b);
    }

    public b60$a b(int i) {
        hw3.j(i != -1, "The specified lens facing is invalid.");
        this.a.add(new zj2(i));
        return this;
    }
}
