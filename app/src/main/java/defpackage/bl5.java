package defpackage;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class bl5 extends zq5 {
    public Context l;
    public er5 m;
    public byte[] n;

    public bl5(Context context, er5 er5Var) {
        if (context != null) {
            this.l = context.getApplicationContext();
        }
        this.m = er5Var;
        A();
    }

    public static byte[] J() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(fr5.n("PANDORA$"));
            byteArrayOutputStream.write(new byte[]{1});
            byteArrayOutputStream.write(new byte[]{0});
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            try {
                byteArrayOutputStream.close();
                return byteArray;
            } catch (Throwable th) {
                xj5.c(th, "bre", "gbh");
                return byteArray;
            }
        } catch (Throwable th2) {
            try {
                xj5.c(th2, "bre", "gbh");
                try {
                    return null;
                } catch (Throwable th3) {
                    return null;
                }
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    xj5.c(th4, "bre", "gbh");
                }
            }
        }
    }

    public static byte[] N(byte[] bArr) {
        return fr5.m(bArr.length);
    }

    public final byte[] K() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(new byte[]{3});
            if (R()) {
                Context context = this.l;
                boolean zT = T();
                er5 er5Var = this.m;
                byte[] bArrF = vq5.f(context, zT, er5Var != null && "navi".equals(er5Var.a()));
                byteArrayOutputStream.write(N(bArrF));
                byteArrayOutputStream.write(bArrF);
            } else {
                byteArrayOutputStream.write(new byte[]{0, 0});
            }
            byte[] bArrN = fr5.n(Q());
            if (bArrN == null || bArrN.length <= 0) {
                byteArrayOutputStream.write(new byte[]{0, 0});
            } else {
                byteArrayOutputStream.write(N(bArrN));
                byteArrayOutputStream.write(bArrN);
            }
            byte[] bArrN2 = fr5.n(S());
            if (bArrN2 == null || bArrN2.length <= 0) {
                byteArrayOutputStream.write(new byte[]{0, 0});
            } else {
                byteArrayOutputStream.write(N(bArrN2));
                byteArrayOutputStream.write(bArrN2);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            try {
                byteArrayOutputStream.close();
                return byteArray;
            } catch (Throwable th) {
                xj5.c(th, "bre", "gred");
                return byteArray;
            }
        } catch (Throwable th2) {
            try {
                xj5.c(th2, "bre", "gpd");
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    xj5.c(th3, "bre", "gred");
                }
                return new byte[]{0};
            } catch (Throwable th4) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th5) {
                    xj5.c(th5, "bre", "gred");
                }
                throw th4;
            }
        }
    }

    public final byte[] L() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArrO = O();
            if (bArrO != null && bArrO.length != 0) {
                byteArrayOutputStream.write(new byte[]{1});
                byteArrayOutputStream.write(N(bArrO));
                byteArrayOutputStream.write(bArrO);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                try {
                    byteArrayOutputStream.close();
                    return byteArray;
                } catch (Throwable th) {
                    xj5.c(th, "bre", "grrd");
                    return byteArray;
                }
            }
            byteArrayOutputStream.write(new byte[]{0});
            byte[] byteArray2 = byteArrayOutputStream.toByteArray();
            try {
                byteArrayOutputStream.close();
                return byteArray2;
            } catch (Throwable th2) {
                xj5.c(th2, "bre", "grrd");
                return byteArray2;
            }
        } catch (Throwable th3) {
            try {
                xj5.c(th3, "bre", "grrd");
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    xj5.c(th4, "bre", "grrd");
                }
                return new byte[]{0};
            } catch (Throwable th5) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th6) {
                    xj5.c(th6, "bre", "grrd");
                }
                throw th5;
            }
        }
    }

    public final byte[] M() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArrP = P();
            if (bArrP != null && bArrP.length != 0) {
                byteArrayOutputStream.write(new byte[]{1});
                byte[] bArrG = vq5.g(bArrP);
                byteArrayOutputStream.write(N(bArrG));
                byteArrayOutputStream.write(bArrG);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                try {
                    byteArrayOutputStream.close();
                    return byteArray;
                } catch (Throwable th) {
                    xj5.c(th, "bre", "gred");
                    return byteArray;
                }
            }
            byteArrayOutputStream.write(new byte[]{0});
            byte[] byteArray2 = byteArrayOutputStream.toByteArray();
            try {
                byteArrayOutputStream.close();
                return byteArray2;
            } catch (Throwable th2) {
                xj5.c(th2, "bre", "gred");
                return byteArray2;
            }
        } catch (Throwable th3) {
            try {
                xj5.c(th3, "bre", "gred");
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    xj5.c(th4, "bre", "gred");
                }
                return new byte[]{0};
            } catch (Throwable th5) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th6) {
                    xj5.c(th6, "bre", "gred");
                }
                throw th5;
            }
        }
    }

    public abstract byte[] O();

    public abstract byte[] P();

    public String Q() {
        return "2.1";
    }

    public boolean R() {
        return true;
    }

    public String S() {
        return String.format("platform=Android&sdkversion=%s&product=%s", this.m.f(), this.m.a());
    }

    public boolean T() {
        return false;
    }

    @Override // defpackage.fl5
    public Map q() {
        String strJ = tq5.j(this.l);
        String strA = vq5.a();
        String strC = vq5.c(this.l, strA, "key=".concat(String.valueOf(strJ)));
        HashMap map = new HashMap();
        map.put("ts", strA);
        map.put("key", strJ);
        map.put("scode", strC);
        return map;
    }

    @Override // defpackage.fl5
    public final byte[] r() {
        byte[] bArr = this.n;
        if (bArr != null) {
            return bArr;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(J());
            byteArrayOutputStream.write(K());
            byteArrayOutputStream.write(L());
            byteArrayOutputStream.write(M());
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            this.n = byteArray;
            try {
                byteArrayOutputStream.close();
                return byteArray;
            } catch (Throwable th) {
                xj5.c(th, "bre", "geb");
                return byteArray;
            }
        } catch (Throwable th2) {
            try {
                xj5.c(th2, "bre", "geb");
                try {
                    return null;
                } catch (Throwable th3) {
                    return null;
                }
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    xj5.c(th4, "bre", "geb");
                }
            }
        }
    }
}
