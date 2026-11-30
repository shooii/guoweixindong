package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final /* synthetic */ class me7 implements Runnable {
    public final /* synthetic */ se7 a;
    public final /* synthetic */ he7 b;
    public final /* synthetic */ w67 c;
    public final /* synthetic */ String d;

    public /* synthetic */ me7(se7 se7Var, he7 he7Var, w67 w67Var, String str) {
        this.a = se7Var;
        this.b = he7Var;
        this.c = w67Var;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.c(this.b, this.c, this.d);
    }
}
