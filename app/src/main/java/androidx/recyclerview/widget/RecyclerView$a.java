package androidx.recyclerview.widget;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class RecyclerView$a implements Runnable {
    public final /* synthetic */ RecyclerView a;

    public RecyclerView$a(RecyclerView recyclerView) {
        this.a = recyclerView;
    }

    @Override // java.lang.Runnable
    public void run() {
        RecyclerView recyclerView = this.a;
        if (!recyclerView.v || recyclerView.isLayoutRequested()) {
            return;
        }
        RecyclerView recyclerView2 = this.a;
        if (!recyclerView2.s) {
            recyclerView2.requestLayout();
        } else if (recyclerView2.y) {
            recyclerView2.x = true;
        } else {
            recyclerView2.x();
        }
    }
}
