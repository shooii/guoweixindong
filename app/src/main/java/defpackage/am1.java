package defpackage;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class am1 extends ul1 {
    public final boolean y;
    public final long z;

    public am1(String str, Class cls, int i, long j, String str2, String str3, eg2 eg2Var, Field field) {
        super(str, cls, cls, i, j, str2, str3, eg2Var, field);
        this.y = "trim".equals(str2) || (xf2$d.TrimString.mask & j) != 0;
        this.z = md2.a.objectFieldOffset(field);
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void A(xf2 xf2Var, Object obj) {
        String strE2 = xf2Var.E2();
        if (this.y && strE2 != null) {
            strE2 = strE2.trim();
        }
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.j(strE2);
        }
        c(obj, strE2);
    }

    @Override // defpackage.ri1
    public boolean B(Class cls) {
        return true;
    }

    public String J(xf2 xf2Var) {
        String strE2 = xf2Var.E2();
        return (!this.y || strE2 == null) ? strE2 : strE2.trim();
    }

    @Override // defpackage.ul1, defpackage.tl1, defpackage.ri1
    public void c(Object obj, Object obj2) {
        String string = (obj2 == null || (obj2 instanceof String)) ? (String) obj2 : obj2.toString();
        if (this.y && string != null) {
            string = string.trim();
        }
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.j(string);
        }
        md2.a.putObject(obj, this.z, string);
    }

    @Override // defpackage.tl1, defpackage.ri1
    public /* bridge */ /* synthetic */ Object y(xf2 xf2Var) {
        return J(xf2Var);
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void z(xf2 xf2Var, Object obj) {
        String strE2 = xf2Var.E2();
        if (this.y && strE2 != null) {
            strE2 = strE2.trim();
        }
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.j(strE2);
        }
        md2.a.putObject(obj, this.z, strE2);
    }
}
