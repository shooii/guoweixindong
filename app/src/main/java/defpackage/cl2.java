package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class cl2 extends b53 {
    public String f;
    public String g;

    public cl2(String str, String str2) {
        this.f = str;
        this.g = str2;
    }

    @Override // defpackage.b53
    public void a(ed5 ed5Var) {
        ed5Var.o(this);
    }

    @Override // defpackage.b53
    public String k() {
        return "destination=" + this.f + ", title=" + this.g;
    }

    public String m() {
        return this.f;
    }
}
