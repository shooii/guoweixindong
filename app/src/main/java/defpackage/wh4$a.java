package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class wh4$a extends Thread {
    public final /* synthetic */ wh4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wh4$a(wh4 wh4Var, String str) {
        super(str);
        this.a = wh4Var;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        wh4.g(this.a);
    }
}
