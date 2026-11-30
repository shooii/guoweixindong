package defpackage;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class tk1 extends ul1 {
    public tk1(String str, Class cls, int i, long j, String str2, int[] iArr, eg2 eg2Var, Field field) {
        super(str, cls, cls, i, j, str2, iArr, eg2Var, field);
    }

    @Override // defpackage.ri1
    public boolean v() {
        return true;
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void z(xf2 xf2Var, Object obj) {
        if (xf2Var.Q1()) {
            return;
        }
        try {
            int[] iArr = (int[]) this.h.get(obj);
            if (xf2Var.P0()) {
                int i = 0;
                while (!xf2Var.O0()) {
                    int iT1 = xf2Var.T1();
                    if (iArr != null && i < iArr.length) {
                        iArr[i] = iT1;
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            od2.a(xf2Var.s0("set " + this.b + " error"), e);
        }
    }
}
