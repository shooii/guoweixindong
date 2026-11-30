package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class cp0 {
    public final k44 a = new k44(dx1.l);

    public final void a(byte[] bArr, int i) throws na0 {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        try {
            this.a.a(iArr, bArr.length - i);
            for (int i3 = 0; i3 < i; i3++) {
                bArr[i3] = (byte) iArr[i3];
            }
        } catch (l44 unused) {
            throw na0.getChecksumInstance();
        }
    }

    public kp0 b(mq mqVar, Map map) {
        oq oqVar = new oq(mqVar);
        as1 as1Var = null;
        try {
            return c(oqVar, map);
        } catch (as1 e) {
            e = null;
            as1Var = e;
            try {
                oqVar.f();
                oqVar.g(true);
                oqVar.e();
                oqVar.d();
                oqVar.b();
                kp0 kp0VarC = c(oqVar, map);
                kp0VarC.m(new qz3(true));
                return kp0VarC;
            } catch (as1 | na0 unused) {
                if (as1Var != null) {
                    throw as1Var;
                }
                throw e;
            }
        } catch (na0 e2) {
            e = e2;
            oqVar.f();
            oqVar.g(true);
            oqVar.e();
            oqVar.d();
            oqVar.b();
            kp0 kp0VarC2 = c(oqVar, map);
            kp0VarC2.m(new qz3(true));
            return kp0VarC2;
        }
    }

    public final kp0 c(oq oqVar, Map map) throws na0, as1 {
        v85 v85VarE = oqVar.e();
        b91 b91VarD = oqVar.d().d();
        zm0[] zm0VarArrB = zm0.b(oqVar.c(), v85VarE, b91VarD);
        int iC = 0;
        for (zm0 zm0Var : zm0VarArrB) {
            iC += zm0Var.c();
        }
        byte[] bArr = new byte[iC];
        int i = 0;
        for (zm0 zm0Var2 : zm0VarArrB) {
            byte[] bArrA = zm0Var2.a();
            int iC2 = zm0Var2.c();
            a(bArrA, iC2);
            int i2 = 0;
            while (i2 < iC2) {
                bArr[i] = bArrA[i2];
                i2++;
                i++;
            }
        }
        return uo0.a(bArr, v85VarE, b91VarD, map);
    }
}
