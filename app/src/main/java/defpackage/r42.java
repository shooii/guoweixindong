package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class r42 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ s42$a b;
    public final /* synthetic */ String c;

    public /* synthetic */ r42(String str, s42$a s42_a, String str2) {
        this.a = str;
        this.b = s42_a;
        this.c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s42.a(this.a, this.b, this.c);
    }
}
