package defpackage;

import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class rd3 extends ce3 {
    public final gm1 A;
    public final gm1 B;
    public final gm1 C;
    public final gm1 D;
    public final gm1 E;
    public final gm1 F;
    public final gm1 G;
    public final gm1 H;
    public final gm1 I;
    public final gm1 x;
    public final gm1 y;
    public final gm1 z;

    public rd3(Class cls, String str, String str2, long j, List list) {
        super(cls, str, str2, j, list);
        this.x = (gm1) list.get(0);
        this.y = (gm1) list.get(1);
        this.z = (gm1) list.get(2);
        this.A = (gm1) list.get(3);
        this.B = (gm1) list.get(4);
        this.C = (gm1) list.get(5);
        this.D = (gm1) list.get(6);
        this.E = (gm1) list.get(7);
        this.F = (gm1) list.get(8);
        this.G = (gm1) list.get(9);
        this.H = (gm1) list.get(10);
        this.I = (gm1) list.get(11);
    }

    @Override // defpackage.ce3, defpackage.be3
    public final gm1 getFieldWriter(long j) {
        gm1 gm1Var = this.x;
        if (j == gm1Var.m) {
            return gm1Var;
        }
        gm1 gm1Var2 = this.y;
        if (j == gm1Var2.m) {
            return gm1Var2;
        }
        gm1 gm1Var3 = this.z;
        if (j == gm1Var3.m) {
            return gm1Var3;
        }
        gm1 gm1Var4 = this.A;
        if (j == gm1Var4.m) {
            return gm1Var4;
        }
        gm1 gm1Var5 = this.B;
        if (j == gm1Var5.m) {
            return gm1Var5;
        }
        gm1 gm1Var6 = this.C;
        if (j == gm1Var6.m) {
            return gm1Var6;
        }
        gm1 gm1Var7 = this.D;
        if (j == gm1Var7.m) {
            return gm1Var7;
        }
        gm1 gm1Var8 = this.E;
        if (j == gm1Var8.m) {
            return gm1Var8;
        }
        gm1 gm1Var9 = this.F;
        if (j == gm1Var9.m) {
            return gm1Var9;
        }
        gm1 gm1Var10 = this.G;
        if (j == gm1Var10.m) {
            return gm1Var10;
        }
        gm1 gm1Var11 = this.H;
        if (j == gm1Var11.m) {
            return gm1Var11;
        }
        gm1 gm1Var12 = this.I;
        if (j == gm1Var12.m) {
            return gm1Var12;
        }
        return null;
    }

    @Override // defpackage.ce3, defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        long jT = this.q | j | ig2Var.T();
        boolean z = (ig2$b.BeanToArray.mask & jT) != 0;
        if (ig2Var.d) {
            if (z) {
                writeArrayMappingJSONB(ig2Var, obj, obj2, type, j);
                return;
            } else {
                writeJSONB(ig2Var, obj, obj2, type, j);
                return;
            }
        }
        if (z) {
            writeArrayMapping(ig2Var, obj, obj2, type, j | this.q);
            return;
        }
        if (!this.u) {
            if ((ig2$b.ErrorOnNoneSerializable.mask & jT) != 0) {
                a();
                return;
            } else if ((jT & ig2$b.IgnoreNoneSerializable.mask) != 0) {
                ig2Var.G1();
                return;
            }
        }
        if (hasFilter(ig2Var)) {
            writeWithFilter(ig2Var, obj, obj2, type, 0L);
            return;
        }
        ig2Var.E0();
        if (((this.q | j) & ig2$b.WriteClassName.mask) != 0 || ig2Var.j0(obj, j)) {
            writeTypeInfo(ig2Var);
        }
        this.x.l(ig2Var, obj);
        this.y.l(ig2Var, obj);
        this.z.l(ig2Var, obj);
        this.A.l(ig2Var, obj);
        this.B.l(ig2Var, obj);
        this.C.l(ig2Var, obj);
        this.D.l(ig2Var, obj);
        this.E.l(ig2Var, obj);
        this.F.l(ig2Var, obj);
        this.G.l(ig2Var, obj);
        this.H.l(ig2Var, obj);
        this.I.l(ig2Var, obj);
        ig2Var.i();
    }
}
