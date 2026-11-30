package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class pm implements Runnable {
    public final /* synthetic */ sm a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pm(sm smVar, Object obj) {
        this.a = smVar;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        sm.b(this.a, this.b);
    }
}
