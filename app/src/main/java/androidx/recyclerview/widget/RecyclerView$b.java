package androidx.recyclerview.widget;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class RecyclerView$b implements Runnable {
    public final /* synthetic */ RecyclerView a;

    public RecyclerView$b(RecyclerView recyclerView) {
        this.a = recyclerView;
    }

    @Override // java.lang.Runnable
    public void run() {
        RecyclerView$m recyclerView$m = this.a.N;
        if (recyclerView$m != null) {
            recyclerView$m.u();
        }
        this.a.q0 = false;
    }
}
