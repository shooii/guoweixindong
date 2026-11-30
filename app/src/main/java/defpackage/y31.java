package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class y31 implements Runnable {
    public final /* synthetic */ e41$a a;
    public final /* synthetic */ e41 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ y31(e41$a e41_a, e41 e41Var, Exception exc) {
        this.a = e41_a;
        this.b = e41Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e41$a.d(this.a, this.b, this.c);
    }
}
