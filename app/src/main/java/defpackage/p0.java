package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class p0 implements eh0 {
    @Override // defpackage.eh0
    public Set b(Class cls) {
        return (Set) a(cls).get();
    }

    @Override // defpackage.eh0
    public Object get(Class cls) {
        gz3 gz3VarC = c(cls);
        if (gz3VarC == null) {
            return null;
        }
        return gz3VarC.get();
    }
}
