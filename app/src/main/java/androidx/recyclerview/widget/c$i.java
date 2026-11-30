package androidx.recyclerview.widget;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c$i {
    public RecyclerView$f0 a;
    public RecyclerView$f0 b;
    public int c;
    public int d;
    public int e;
    public int f;

    public c$i(RecyclerView$f0 recyclerView$f0, RecyclerView$f0 recyclerView$f1, int i, int i2, int i3, int i4) {
        this(recyclerView$f0, recyclerView$f1);
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
    }

    public String toString() {
        return "ChangeInfo{oldHolder=" + this.a + ", newHolder=" + this.b + ", fromX=" + this.c + ", fromY=" + this.d + ", toX=" + this.e + ", toY=" + this.f + '}';
    }

    public c$i(RecyclerView$f0 recyclerView$f0, RecyclerView$f0 recyclerView$f1) {
        this.a = recyclerView$f0;
        this.b = recyclerView$f1;
    }
}
