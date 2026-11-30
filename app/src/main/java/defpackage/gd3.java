package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class gd3 implements w63 {
    public final Class b;

    public gd3(Class cls) {
        this.b = cls;
    }

    @Override // defpackage.w63
    public Object createInstance(long j) {
        throw new ae2("UnsupportedOperation");
    }

    @Override // defpackage.w63
    public Class getObjectClass() {
        return this.b;
    }
}
