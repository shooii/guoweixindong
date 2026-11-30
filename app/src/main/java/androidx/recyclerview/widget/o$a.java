package androidx.recyclerview.widget;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class o$a extends RecyclerView$u {
    public boolean a = false;
    public final /* synthetic */ o b;

    public o$a(o oVar) {
        this.b = oVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$u
    public void a(RecyclerView recyclerView, int i) {
        super.a(recyclerView, i);
        if (i == 0 && this.a) {
            this.a = false;
            this.b.j();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView$u
    public void b(RecyclerView recyclerView, int i, int i2) {
        if (i == 0 && i2 == 0) {
            return;
        }
        this.a = true;
    }
}
