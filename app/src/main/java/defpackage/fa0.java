package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class fa0 {
    public final ja0 a;
    public final String[][] b;

    public fa0(ja0 ja0Var, String[][] strArr) {
        this.a = ja0Var;
        this.b = strArr;
    }

    public boolean a() {
        boolean zA = true;
        for (String[] strArr : this.b) {
            zA &= this.a.a(strArr);
        }
        return zA;
    }
}
