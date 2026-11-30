package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class pa4 implements ya4$d {
    public final md4 a;

    public pa4(md4 md4Var) {
        this.a = md4Var;
    }

    public static ya4$d b(md4 md4Var) {
        return new pa4(md4Var);
    }

    @Override // defpackage.ya4$d
    public Object a() {
        return this.a.getWritableDatabase();
    }
}
