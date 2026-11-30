package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jg5$d implements Comparable {
    public final int a;
    public final hg5 b;

    public jg5$d(int i, hg5 hg5Var) {
        this.a = i;
        this.b = hg5Var;
    }

    public int a(jg5$d jg5_d) {
        return Integer.compare(this.a, jg5_d.a);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return a((jg5$d) obj);
    }
}
