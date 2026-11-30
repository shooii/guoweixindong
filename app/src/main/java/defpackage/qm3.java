package defpackage;

import com.tencent.rtmp.TXLiveConstants;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class qm3 implements q34 {
    public static float e(int[] iArr, int[] iArr2, float f) {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            i += iArr[i3];
            i2 += iArr2[i3];
        }
        if (i < i2) {
            return Float.POSITIVE_INFINITY;
        }
        float f2 = i;
        float f3 = f2 / i2;
        float f4 = f * f3;
        float f5 = 0.0f;
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = iArr[i4];
            float f6 = iArr2[i4] * f3;
            float f7 = i5;
            float f8 = f7 > f6 ? f7 - f6 : f6 - f7;
            if (f8 > f4) {
                return Float.POSITIVE_INFINITY;
            }
            f5 += f8;
        }
        return f5 / f2;
    }

    public static void f(kq kqVar, int i, int[] iArr) throws f53 {
        int length = iArr.length;
        int i2 = 0;
        Arrays.fill(iArr, 0, length, 0);
        int iG = kqVar.g();
        if (i >= iG) {
            throw f53.getNotFoundInstance();
        }
        boolean z = !kqVar.c(i);
        while (i < iG) {
            if (kqVar.c(i) == z) {
                i2++;
                if (i2 == length) {
                    break;
                }
                iArr[i2] = 1;
                z = !z;
            } else {
                iArr[i2] = iArr[i2] + 1;
            }
            i++;
        }
        if (i2 != length) {
            if (i2 != length - 1 || i != iG) {
                throw f53.getNotFoundInstance();
            }
        }
    }

    public static void g(kq kqVar, int i, int[] iArr) throws f53 {
        int length = iArr.length;
        boolean zC = kqVar.c(i);
        while (i > 0 && length >= 0) {
            i--;
            if (kqVar.c(i) != zC) {
                length--;
                zC = !zC;
            }
        }
        if (length >= 0) {
            throw f53.getNotFoundInstance();
        }
        f(kqVar, i + 1, iArr);
    }

    @Override // defpackage.q34
    public w74 a(hq hqVar, Map map) throws f53 {
        try {
            return d(hqVar, map);
        } catch (f53 e) {
            if (map == null || !map.containsKey(oo0.TRY_HARDER) || !hqVar.e()) {
                throw e;
            }
            hq hqVarF = hqVar.f();
            w74 w74VarD = d(hqVarF, map);
            Map mapD = w74VarD.d();
            int iIntValue = 270;
            if (mapD != null) {
                y74 y74Var = y74.ORIENTATION;
                if (mapD.containsKey(y74Var)) {
                    iIntValue = (((Integer) mapD.get(y74Var)).intValue() + 270) % 360;
                }
            }
            w74VarD.h(y74.ORIENTATION, Integer.valueOf(iIntValue));
            z74[] z74VarArrE = w74VarD.e();
            if (z74VarArrE != null) {
                int iC = hqVarF.c();
                for (int i = 0; i < z74VarArrE.length; i++) {
                    z74VarArrE[i] = new z74((iC - z74VarArrE[i].d()) - 1.0f, z74VarArrE[i].c());
                }
            }
            return w74VarD;
        }
    }

    @Override // defpackage.q34
    public w74 b(hq hqVar) {
        return a(hqVar, null);
    }

    public abstract w74 c(int i, kq kqVar, Map map);

    public final w74 d(hq hqVar, Map map) throws f53 {
        Map map2;
        int i;
        Map map3 = map;
        int iD = hqVar.d();
        int iC = hqVar.c();
        kq kqVar = new kq(iD);
        int i2 = 1;
        boolean z = map3 != null && map3.containsKey(oo0.TRY_HARDER);
        int iMax = Math.max(1, iC >> (z ? 8 : 5));
        int i3 = z ? iC : 15;
        int i4 = iC / 2;
        int i5 = 0;
        while (i5 < i3) {
            int i6 = i5 + 1;
            int i7 = i6 / 2;
            if ((i5 & 1) != 0) {
                i7 = -i7;
            }
            int i8 = (i7 * iMax) + i4;
            if (i8 < 0 || i8 >= iC) {
                break;
            }
            try {
                kqVar = hqVar.b(i8, kqVar);
                int i9 = 0;
                while (i9 < 2) {
                    if (i9 == i2) {
                        kqVar.j();
                        if (map3 != null) {
                            oo0 oo0Var = oo0.NEED_RESULT_POINT_CALLBACK;
                            if (map3.containsKey(oo0Var)) {
                                EnumMap enumMap = new EnumMap(oo0.class);
                                enumMap.putAll(map3);
                                enumMap.remove(oo0Var);
                                map3 = enumMap;
                            }
                        }
                    }
                    try {
                        w74 w74VarC = c(i8, kqVar, map3);
                        if (i9 == i2) {
                            try {
                                w74VarC.h(y74.ORIENTATION, Integer.valueOf(TXLiveConstants.RENDER_ROTATION_180));
                                z74[] z74VarArrE = w74VarC.e();
                                if (z74VarArrE != null) {
                                    i = i2;
                                    float f = iD;
                                    try {
                                        map2 = map3;
                                        try {
                                            try {
                                                z74VarArrE[0] = new z74((f - z74VarArrE[0].c()) - 1.0f, z74VarArrE[0].d());
                                                z74VarArrE[i] = new z74((f - z74VarArrE[i].c()) - 1.0f, z74VarArrE[i].d());
                                            } catch (r34 unused) {
                                                continue;
                                                i9++;
                                                map3 = map2;
                                                i2 = i;
                                                iD = iD;
                                            }
                                        } catch (r34 unused2) {
                                            i9++;
                                            map3 = map2;
                                            i2 = i;
                                            iD = iD;
                                        }
                                    } catch (r34 unused3) {
                                        map2 = map3;
                                    }
                                }
                            } catch (r34 unused4) {
                                map2 = map3;
                                i = i2;
                            }
                        }
                        return w74VarC;
                    } catch (r34 unused5) {
                        map2 = map3;
                        i = i2;
                    }
                }
            } catch (f53 unused6) {
            }
            i5 = i6;
            i2 = i2;
            iD = iD;
        }
        throw f53.getNotFoundInstance();
    }

    @Override // defpackage.q34
    public void reset() {
    }
}
