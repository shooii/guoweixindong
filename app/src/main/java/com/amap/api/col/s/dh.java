package com.amap.api.col.s;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class dh extends by {
    protected Context a;
    protected cc b;
    protected byte[] c;

    public dh(Context context, cc ccVar) {
        if (context != null) {
            this.a = context.getApplicationContext();
        }
        this.b = ccVar;
        q();
    }

    private byte[] A() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(new byte[]{3});
            Context context = this.a;
            cc ccVar = this.b;
            byte[] bArrA = bu.a(context, ccVar != null && "navi".equals(ccVar.b()));
            byteArrayOutputStream.write(a(bArrA));
            byteArrayOutputStream.write(bArrA);
            byte[] bArrA2 = cd.a(d());
            if (bArrA2 == null || bArrA2.length <= 0) {
                byteArrayOutputStream.write(new byte[]{0, 0});
            } else {
                byteArrayOutputStream.write(a(bArrA2));
                byteArrayOutputStream.write(bArrA2);
            }
            byte[] bArrA3 = cd.a(j());
            if (bArrA3 == null || bArrA3.length <= 0) {
                byteArrayOutputStream.write(new byte[]{0, 0});
            } else {
                byteArrayOutputStream.write(a(bArrA3));
                byteArrayOutputStream.write(bArrA3);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            try {
                byteArrayOutputStream.close();
                return byteArray;
            } catch (Throwable th) {
                cp.a(th, "bre", "gred");
                return byteArray;
            }
        } catch (Throwable th2) {
            try {
                cp.a(th2, "bre", "gpd");
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    cp.a(th3, "bre", "gred");
                }
                return new byte[]{0};
            } catch (Throwable th4) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th5) {
                    cp.a(th5, "bre", "gred");
                }
                throw th4;
            }
        }
    }

    private static byte[] B() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(new byte[]{0});
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            try {
                byteArrayOutputStream.close();
                return byteArray;
            } catch (Throwable th) {
                cp.a(th, "bre", "grrd");
                return byteArray;
            }
        } catch (Throwable th2) {
            try {
                cp.a(th2, "bre", "grrd");
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    cp.a(th3, "bre", "grrd");
                }
                return new byte[]{0};
            } catch (Throwable th4) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th5) {
                    cp.a(th5, "bre", "grrd");
                }
                throw th4;
            }
        }
    }

    private byte[] C() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArrB = b();
            if (bArrB != null && bArrB.length != 0) {
                byteArrayOutputStream.write(new byte[]{1});
                byte[] bArrA = bu.a(bArrB);
                byteArrayOutputStream.write(a(bArrA));
                byteArrayOutputStream.write(bArrA);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                try {
                    byteArrayOutputStream.close();
                    return byteArray;
                } catch (Throwable th) {
                    cp.a(th, "bre", "gred");
                    return byteArray;
                }
            }
            byteArrayOutputStream.write(new byte[]{0});
            byte[] byteArray2 = byteArrayOutputStream.toByteArray();
            try {
                byteArrayOutputStream.close();
                return byteArray2;
            } catch (Throwable th2) {
                cp.a(th2, "bre", "gred");
                return byteArray2;
            }
        } catch (Throwable th3) {
            try {
                cp.a(th3, "bre", "gred");
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    cp.a(th4, "bre", "gred");
                }
                return new byte[]{0};
            } catch (Throwable th5) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th6) {
                    cp.a(th6, "bre", "gred");
                }
                throw th5;
            }
        }
    }

    private static byte[] a(byte[] bArr) {
        return cd.a(bArr.length);
    }

    private static byte[] z() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(cd.a("PANDORA$"));
            byteArrayOutputStream.write(new byte[]{1});
            byteArrayOutputStream.write(new byte[]{0});
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            try {
                byteArrayOutputStream.close();
                return byteArray;
            } catch (Throwable th) {
                cp.a(th, "bre", "gbh");
                return byteArray;
            }
        } catch (Throwable th2) {
            try {
                cp.a(th2, "bre", "gbh");
                try {
                    return null;
                } catch (Throwable th3) {
                    return null;
                }
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    cp.a(th4, "bre", "gbh");
                }
            }
        }
    }

    public abstract byte[] b();

    public String d() {
        return "2.1";
    }

    @Override // com.amap.api.col.s.dm
    public final Map<String, String> e() {
        String strF = br.f(this.a);
        String strA = bu.a();
        String strA2 = bu.a(this.a, strA, "key=".concat(String.valueOf(strF)));
        HashMap map = new HashMap();
        map.put("ts", strA);
        map.put("key", strF);
        map.put("scode", strA2);
        return map;
    }

    @Override // com.amap.api.col.s.dm
    public final byte[] g() {
        byte[] bArr = this.c;
        if (bArr != null) {
            return bArr;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(z());
            byteArrayOutputStream.write(A());
            byteArrayOutputStream.write(B());
            byteArrayOutputStream.write(C());
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            this.c = byteArray;
            try {
                byteArrayOutputStream.close();
                return byteArray;
            } catch (Throwable th) {
                cp.a(th, "bre", "geb");
                return byteArray;
            }
        } catch (Throwable th2) {
            try {
                cp.a(th2, "bre", "geb");
                try {
                    return null;
                } catch (Throwable th3) {
                    return null;
                }
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    cp.a(th4, "bre", "geb");
                }
            }
        }
    }

    public final String j() {
        return String.format("platform=Android&sdkversion=%s&product=%s", this.b.d(), this.b.b());
    }
}
