package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class n65 implements qj4 {
    public final int a;
    public final h82 b;

    public n65(int i, int[] iArr) {
        this.a = i;
        this.b = iArr != null ? h82.copyOf(iArr) : h82.of();
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(this.b.length());
        for (int i = 0; i < this.b.length(); i++) {
            arrayList.add(f85.m1(this.b.get(i)));
        }
        return "UnsupportedBrands{major=" + f85.m1(this.a) + ", compatible=" + arrayList + "}";
    }
}
