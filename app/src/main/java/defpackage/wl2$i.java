package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class wl2$i implements Runnable {
    public final /* synthetic */ wl2 a;

    public wl2$i(wl2 wl2Var) {
        this.a = wl2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        j41 j41Var = this.a.c;
        if (j41Var == null || !va5.N(j41Var) || this.a.c.getCount() <= this.a.c.getChildCount()) {
            return;
        }
        int childCount = this.a.c.getChildCount();
        wl2 wl2Var = this.a;
        if (childCount <= wl2Var.o) {
            wl2Var.F.setInputMethodMode(2);
            this.a.m();
        }
    }
}
