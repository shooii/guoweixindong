package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class yq2$a {
    public /* synthetic */ yq2$a(ts0 ts0Var) {
        this();
    }

    public static final /* synthetic */ int a(yq2$a yq2_a, int i) {
        return yq2_a.c(i);
    }

    public static final /* synthetic */ int b(yq2$a yq2_a, int i) {
        return yq2_a.d(i);
    }

    public final int c(int i) {
        return Integer.highestOneBit(l34.b(i, 1) * 3);
    }

    public final int d(int i) {
        return Integer.numberOfLeadingZeros(i) + 1;
    }

    public final yq2 e() {
        return yq2.access$getEmpty$cp();
    }

    public yq2$a() {
    }
}
