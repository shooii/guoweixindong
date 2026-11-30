package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class mn0 extends hb5 {
    public static mn0 l;
    public final f33 k = new f33();

    public static synchronized mn0 a() {
        mn0 mn0Var;
        mn0Var = l;
        if (mn0Var == null) {
            mn0Var = new mn0();
            l = mn0Var;
        }
        return mn0Var;
    }

    public f33 b() {
        return this.k;
    }

    public void c(String str) {
        this.k.l(str);
    }
}
