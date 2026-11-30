package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class vv extends nd {
    public int g;

    @Override // defpackage.sh4, java.util.Map
    public void clear() {
        this.g = 0;
        super.clear();
    }

    @Override // defpackage.sh4
    public void g(sh4 sh4Var) {
        this.g = 0;
        super.g(sh4Var);
    }

    @Override // defpackage.sh4
    public Object h(int i) {
        this.g = 0;
        return super.h(i);
    }

    @Override // defpackage.sh4, java.util.Map
    public int hashCode() {
        int i = this.g;
        if (i != 0) {
            return i;
        }
        int iHashCode = super.hashCode();
        this.g = iHashCode;
        return iHashCode;
    }

    @Override // defpackage.sh4
    public Object i(int i, Object obj) {
        this.g = 0;
        return super.i(i, obj);
    }

    @Override // defpackage.sh4, java.util.Map
    public Object put(Object obj, Object obj2) {
        this.g = 0;
        return super.put(obj, obj2);
    }
}
