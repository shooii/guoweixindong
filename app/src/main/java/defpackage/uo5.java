package defpackage;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.os.Build;
import android.os.Build$VERSION;
import android.os.Handler;
import com.umeng.analytics.pro.bc;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.crypto.KeyGenerator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class uo5 implements no5 {
    public static long k;
    public Context a;
    public Handler c;
    public un5 f;
    public LocationManager g;
    public uo5$b h;
    public hl5 i;
    public ArrayList b = new ArrayList();
    public kp5 d = null;
    public dp5 e = null;
    public volatile boolean j = false;

    public uo5(Context context) {
        this.a = null;
        this.a = context;
        hl5 hl5Var = new hl5();
        this.i = hl5Var;
        pl5.e(this.a, hl5Var, yj5.g, 100, 1024000, "0");
        hl5 hl5Var2 = this.i;
        int i = wp5.K;
        boolean z = wp5.I;
        int i2 = wp5.J;
        hl5Var2.f = new fm5(context, i, "kKey", new dm5(context, z, i2, i2 * 10, "carrierLocKey"));
        this.i.e = new hk5();
    }

    public static int b(byte[] bArr) {
        return ((bArr[0] & 255) << 24) | (bArr[3] & 255) | ((bArr[2] & 255) << 8) | ((bArr[1] & 255) << 16);
    }

    public static /* synthetic */ long c(long j) {
        k = j;
        return j;
    }

    public static /* synthetic */ List d(vk5 vk5Var, hl5 hl5Var, List list, byte[] bArr) {
        return l(vk5Var, hl5Var, list, bArr);
    }

    public static /* synthetic */ void g(vk5 vk5Var, List list) {
        n(vk5Var, list);
    }

    public static /* synthetic */ boolean i(uo5 uo5Var) {
        return uo5Var.j;
    }

    public static byte[] j(int i) {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
            if (keyGenerator == null) {
                return null;
            }
            keyGenerator.init(i);
            return keyGenerator.generateKey().getEncoded();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static /* synthetic */ ArrayList k(uo5 uo5Var) {
        return uo5Var.b;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x00d6 A[EXC_TOP_SPLITTER, PHI: r5 r9 r16
  0x00d6: PHI (r5v3 int) = (r5v4 int), (r5v5 int), (r5v5 int) binds: [B:60:0x00f8, B:75:0x00d6, B:50:0x00d3] A[DONT_GENERATE, DONT_INLINE]
  0x00d6: PHI (r9v1 vk5$e) = (r9v2 vk5$e), (r9v3 vk5$e), (r9v3 vk5$e) binds: [B:60:0x00f8, B:75:0x00d6, B:50:0x00d3] A[DONT_GENERATE, DONT_INLINE]
  0x00d6: PHI (r16v3 java.lang.String[]) = (r16v4 java.lang.String[]), (r16v6 java.lang.String[]), (r16v6 java.lang.String[]) binds: [B:60:0x00f8, B:75:0x00d6, B:50:0x00d3] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x00f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static List l(vk5 vk5Var, hl5 hl5Var, List list, byte[] bArr) {
        String[] list2;
        String[] strArr;
        vk5$e vk5_eA;
        ArrayList arrayList = new ArrayList();
        try {
            File fileV = vk5Var.V();
            if (fileV != null && fileV.exists() && (list2 = fileV.list()) != null) {
                int length = list2.length;
                int i = 0;
                int i2 = 0;
                int i3 = 0;
                while (i2 < length) {
                    String str = list2[i2];
                    if (str.contains(".0")) {
                        InputStream inputStreamA = null;
                        try {
                            String str2 = str.split("\\.")[i];
                            try {
                                vk5_eA = vk5Var.a(str2);
                                try {
                                    if (vk5_eA != null) {
                                        try {
                                            inputStreamA = vk5_eA.a();
                                            if (inputStreamA != null) {
                                                byte[] bArr2 = new byte[2];
                                                inputStreamA.read(bArr2);
                                                int iA = gq5.A(bArr2);
                                                if (iA != 0 && iA <= 65535) {
                                                    byte[] bArr3 = new byte[iA];
                                                    inputStreamA.read(bArr3);
                                                    byte[] bArr4 = new byte[2];
                                                    int length2 = i;
                                                    while (inputStreamA.read(bArr4) >= 0) {
                                                        try {
                                                            byte[] bArr5 = new byte[gq5.A(bArr4)];
                                                            inputStreamA.read(bArr5);
                                                            byte[] bArrE = xq5.e(bArr3, bArr5, fr5.u());
                                                            length2 += bArrE.length;
                                                            byte[] bArr6 = new byte[4];
                                                            inputStreamA.read(bArr6);
                                                            strArr = list2;
                                                            try {
                                                                arrayList.add(new um5(b(bArr6), xq5.h(bArr, fr5.s(bArrE), fr5.u())));
                                                                list2 = strArr;
                                                            } catch (Throwable unused) {
                                                                if (inputStreamA != null) {
                                                                    try {
                                                                        inputStreamA.close();
                                                                    } catch (Throwable unused2) {
                                                                    }
                                                                }
                                                                if (vk5_eA != null) {
                                                                    try {
                                                                        vk5_eA.close();
                                                                    } catch (Throwable unused3) {
                                                                    }
                                                                }
                                                                i2++;
                                                                list2 = strArr;
                                                                i = 0;
                                                            }
                                                        } catch (Throwable unused4) {
                                                            strArr = list2;
                                                        }
                                                    }
                                                    strArr = list2;
                                                    i3 += length2;
                                                    try {
                                                        list.add(str2);
                                                        try {
                                                            if (i3 <= hl5Var.f.d()) {
                                                                try {
                                                                    inputStreamA.close();
                                                                } catch (Throwable unused5) {
                                                                }
                                                                vk5_eA.close();
                                                                i2++;
                                                                list2 = strArr;
                                                                i = 0;
                                                            }
                                                        } catch (Throwable unused6) {
                                                            if (inputStreamA != null) {
                                                                inputStreamA.close();
                                                            }
                                                            if (vk5_eA != null) {
                                                            }
                                                            i2++;
                                                            list2 = strArr;
                                                            i = 0;
                                                        }
                                                    } catch (Throwable unused7) {
                                                    }
                                                }
                                                try {
                                                    inputStreamA.close();
                                                } catch (Throwable unused8) {
                                                }
                                                try {
                                                    vk5_eA.close();
                                                    break;
                                                } catch (Throwable unused9) {
                                                    break;
                                                }
                                            }
                                            if (inputStreamA != null) {
                                                try {
                                                    inputStreamA.close();
                                                } catch (Throwable unused10) {
                                                }
                                            }
                                        } catch (Throwable unused11) {
                                            strArr = list2;
                                        }
                                        if (inputStreamA != null) {
                                            inputStreamA.close();
                                        }
                                        if (vk5_eA != null) {
                                            vk5_eA.close();
                                        }
                                        i2++;
                                        list2 = strArr;
                                        i = 0;
                                    } else if (vk5_eA != null) {
                                    }
                                    vk5_eA.close();
                                } catch (Throwable unused12) {
                                }
                            } catch (Throwable unused13) {
                                strArr = list2;
                                vk5_eA = null;
                            }
                        } catch (Throwable unused14) {
                        }
                    }
                    strArr = list2;
                    i2++;
                    list2 = strArr;
                    i = 0;
                }
            }
            return arrayList;
        } catch (Throwable th) {
            ak5.l(th, "aps", "upc");
            return arrayList;
        }
    }

    public static void n(vk5 vk5Var, List list) {
        if (vk5Var != null) {
            try {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    vk5Var.a0((String) it.next());
                }
                vk5Var.close();
            } catch (Throwable th) {
                ak5.l(th, "aps", "dlo");
            }
        }
    }

    public static byte[] o(int i) {
        return new byte[]{(byte) ((i >> 24) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 8) & 255), (byte) (i & 255)};
    }

    public static /* synthetic */ void q(uo5 uo5Var) {
        uo5Var.v();
    }

    public static byte[] r(int i) {
        return new byte[]{(byte) ((i & 65280) >> 8), (byte) (i & 255)};
    }

    public static /* synthetic */ byte[] u() {
        return j(bc.d);
    }

    @Override // defpackage.no5
    public final mo5 a(lo5 lo5Var) {
        try {
            qp5 qp5Var = new qp5();
            qp5Var.J(lo5Var.b);
            qp5Var.L(lo5Var.a);
            qp5Var.K(lo5Var.d);
            al5.b();
            gl5 gl5VarC = al5.c(qp5Var);
            mo5 mo5Var = new mo5();
            mo5Var.c = gl5VarC.a;
            mo5Var.b = gl5VarC.b;
            mo5Var.a = 200;
            return mo5Var;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void e() {
        LocationManager locationManager;
        if (gq5.f0(this.a)) {
            zp5.a();
            return;
        }
        try {
            uo5$b uo5_b = this.h;
            if (uo5_b != null && (locationManager = this.g) != null) {
                locationManager.removeUpdates(uo5_b);
            }
            uo5$b uo5_b2 = this.h;
            if (uo5_b2 != null) {
                uo5_b2.a();
            }
            if (this.j) {
                v();
                this.d.e(null);
                this.e.j(null);
                this.e = null;
                this.d = null;
                this.c = null;
                this.j = false;
            }
        } catch (Throwable th) {
            xp5.h(th, "clm", "stc");
        }
    }

    public final void f(Location location) {
        try {
            Handler handler = this.c;
            if (handler != null) {
                handler.post(new uo5$c(this, location));
            }
        } catch (Throwable th) {
            ak5.l(th, "cl", "olcc");
        }
    }

    public final void h(dp5 dp5Var, kp5 kp5Var, Handler handler) {
        LocationManager locationManager;
        zp5.a();
        if (this.j || dp5Var == null || kp5Var == null || handler == null) {
            return;
        }
        if (gq5.f0(this.a)) {
            zp5.a();
            return;
        }
        this.j = true;
        this.e = dp5Var;
        this.d = kp5Var;
        kp5Var.e(this);
        this.e.j(this);
        this.c = handler;
        try {
            if (this.g == null) {
                this.g = (LocationManager) this.a.getSystemService("location");
            }
            uo5$b uo5_b = this.h;
            if (uo5_b == null) {
                uo5_b = new uo5$b(this);
                this.h = uo5_b;
            }
            uo5_b.b(this);
            uo5$b uo5_b2 = this.h;
            if (uo5_b2 != null && (locationManager = this.g) != null) {
                locationManager.requestLocationUpdates("passive", 1000L, -1.0f, uo5_b2);
            }
            if (this.f == null) {
                un5 un5Var = new un5("6.4.9", tq5.j(this.a), "S128DF1572465B890OE3F7A13167KLEI", tq5.g(this.a), this);
                this.f = un5Var;
                un5Var.d(wq5.N()).i(wq5.D(this.a)).l(wq5.n(this.a)).m(wq5.B(this.a)).n(wq5.R()).o(wq5.C()).p(Build.MODEL).q(Build.MANUFACTURER).r(Build.BRAND).b(Build$VERSION.SDK_INT).s(Build$VERSION.RELEASE).c(ho5.a(wq5.G())).t(wq5.G());
                un5.j();
            }
        } catch (Throwable th) {
            xp5.h(th, "col", "init");
        }
    }

    public final void m() {
        try {
            zp5.a();
            Handler handler = this.c;
            if (handler != null) {
                handler.post(new uo5$a(this));
            }
        } catch (Throwable th) {
            xp5.h(th, "cl", "upw");
        }
    }

    public final void p() {
        dp5 dp5Var;
        try {
            zp5.a();
            if (this.f == null || (dp5Var = this.e) == null) {
                return;
            }
            un5.e(dp5Var.h());
        } catch (Throwable th) {
            xp5.h(th, "cl", "upc");
        }
    }

    public final void s() {
        try {
            if (gq5.f0(this.a)) {
                zp5.a();
            } else {
                if (System.currentTimeMillis() - k < 60000) {
                    return;
                }
                jm5.f().d(new uo5$c(this, 2));
            }
        } catch (Throwable unused) {
        }
    }

    public final void t() {
        try {
            jm5.f().d(new uo5$c(this, 3));
        } catch (Throwable unused) {
        }
    }

    public final void v() {
        try {
            zp5.a();
            if (gq5.f0(this.a)) {
                zp5.a();
                return;
            }
            ArrayList arrayList = this.b;
            if (arrayList != null && arrayList.size() != 0) {
                ArrayList arrayList2 = new ArrayList();
                synchronized (this.b) {
                    arrayList2.addAll(this.b);
                    this.b.clear();
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArrJ = j(bc.e);
                if (bArrJ == null) {
                    return;
                }
                byteArrayOutputStream.write(r(bArrJ.length));
                byteArrayOutputStream.write(bArrJ);
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    um5 um5Var = (um5) obj;
                    byte[] bArrB = um5Var.b();
                    if (bArrB.length >= 10 && bArrB.length <= 65535) {
                        byte[] bArrH = xq5.h(bArrJ, bArrB, fr5.u());
                        byteArrayOutputStream.write(r(bArrH.length));
                        byteArrayOutputStream.write(bArrH);
                        byteArrayOutputStream.write(o(um5Var.a()));
                    }
                }
                il5.c(Long.toString(System.currentTimeMillis()), byteArrayOutputStream.toByteArray(), this.i);
            }
        } catch (Throwable th) {
            xp5.h(th, "clm", "wtD");
        }
    }
}
