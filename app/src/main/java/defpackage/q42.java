package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class q42 implements Runnable {
    public final /* synthetic */ s42 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ s42$a d;

    public /* synthetic */ q42(s42 s42Var, String str, String str2, s42$a s42_a) {
        this.a = s42Var;
        this.b = str;
        this.c = str2;
        this.d = s42_a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s42.b(this.a, this.b, this.c, this.d);
    }
}
