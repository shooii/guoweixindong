package androidx.media3.exoplayer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class i$d implements Comparable {
    public final o a;
    public int b;
    public long c;
    public Object d;

    public i$d(o oVar) {
        this.a = oVar;
    }

    public int a(i$d i_d) {
        Object obj = this.d;
        if ((obj == null) != (i_d.d == null)) {
            return obj != null ? -1 : 1;
        }
        if (obj == null) {
            return 0;
        }
        int i = this.b - i_d.b;
        return i != 0 ? i : Long.compare(this.c, i_d.c);
    }

    public void b(int i, long j, Object obj) {
        this.b = i;
        this.c = j;
        this.d = obj;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return a((i$d) obj);
    }
}
