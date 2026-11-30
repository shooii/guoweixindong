package defpackage;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class kg3 extends xh3 {
    public final Member b;
    public final Class c;
    public final Class d;
    public final long e;
    public byte[] f;
    public long g;
    public final Enum[] h;
    public final String[] i;
    public final long[] j;
    public byte[][] k;
    public final String[] l;

    /* JADX WARN: Multi-variable type inference failed */
    public kg3(Class cls, Class cls2, Member member, String[] strArr, long j) {
        this.c = cls;
        this.d = cls2;
        this.e = j;
        this.b = member;
        if (member instanceof AccessibleObject) {
            try {
                ((AccessibleObject) member).setAccessible(true);
            } catch (Throwable unused) {
            }
        }
        Enum[] enumArr = (Enum[]) cls2.getEnumConstants();
        this.h = enumArr;
        this.i = new String[enumArr.length];
        this.j = new long[enumArr.length];
        int i = 0;
        while (true) {
            Enum[] enumArr2 = this.h;
            if (i >= enumArr2.length) {
                this.l = strArr;
                return;
            }
            String strName = enumArr2[i].name();
            this.i[i] = strName;
            this.j[i] = wq1.a(strName);
            i++;
        }
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        Enum r3 = (Enum) obj;
        if (r3 == null) {
            ig2Var.G1();
            return;
        }
        Member member = this.b;
        String strName = null;
        if (member != null) {
            try {
                Object objInvoke = member instanceof Field ? ((Field) member).get(obj) : ((Method) member).invoke(obj, null);
                if (objInvoke != obj) {
                    ig2Var.J0(objInvoke);
                    return;
                }
            } catch (Exception e) {
                od2.a("getEnumValue error", e);
                return;
            }
        }
        if (ig2Var.b0(ig2$b.WriteEnumUsingToString)) {
            ig2Var.S1(r3.toString());
            return;
        }
        if (this.l != null) {
            int iOrdinal = r3.ordinal();
            String[] strArr = this.l;
            if (iOrdinal < strArr.length) {
                strName = strArr[iOrdinal];
            }
        }
        if (strName == null) {
            strName = r3.name();
        }
        ig2Var.S1(strName);
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (ig2Var.n0(obj, type, j)) {
            if (this.f == null) {
                String strO = c55.o(this.d);
                this.f = wd2.b(strO);
                this.g = wq1.a(strO);
            }
            ig2Var.b2(this.f, this.g);
        }
        Enum r2 = (Enum) obj;
        if (ig2Var.b0(ig2$b.WriteEnumUsingToString)) {
            ig2Var.S1(r2.toString());
            return;
        }
        if (this.k == null) {
            this.k = new byte[this.i.length][];
        }
        int iOrdinal = r2.ordinal();
        byte[] bArrB = this.k[iOrdinal];
        if (bArrB == null) {
            bArrB = wd2.b(this.i[iOrdinal]);
            this.k[iOrdinal] = bArrB;
        }
        ig2Var.M1(bArrB);
    }
}
