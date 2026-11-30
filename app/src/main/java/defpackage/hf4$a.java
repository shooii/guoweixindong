package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class hf4$a implements bx4$b {
    public final /* synthetic */ hf4 a;

    public hf4$a(hf4 hf4Var) {
        this.a = hf4Var;
    }

    @Override // defpackage.bx4$b
    public void a(String str, String str2) {
        if (hf4.d(this.a) != null) {
            cl4.p = false;
            hf4.d(this.a).a(str, str2);
        }
    }

    @Override // defpackage.bx4$b
    public void b(String str, String str2) {
        if (hf4.d(this.a) != null) {
            hf4.d(this.a).b(str2);
        }
    }

    @Override // defpackage.bx4$b
    public void onError(int i, String str) {
    }
}
