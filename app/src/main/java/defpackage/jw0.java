package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.os.Build$VERSION;
import android.text.TextUtils;
import android.util.Pair;
import android.view.accessibility.CaptioningManager;
import androidx.media3.exoplayer.q;
import androidx.media3.exoplayer.q$a;
import com.google.common.collect.p;
import com.iflytek.sparkchain.utils.DataUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class jw0 extends ir2 implements q$a {
    public static final co3 l = co3.from(new zv0());
    public final Object d;
    public final Context e;
    public final xc1$b f;
    public jw0$e g;
    public Thread h;
    public jw0$g i;
    public gf j;
    public Boolean k;

    public jw0(k25 k25Var, xc1$b xc1_b, Context context) {
        jw0$e jw0_eM0;
        this.d = new Object();
        this.e = context != null ? context.getApplicationContext() : null;
        this.f = xc1_b;
        if (k25Var instanceof jw0$e) {
            jw0_eM0 = (jw0$e) k25Var;
            this.g = jw0_eM0;
        } else {
            jw0_eM0 = jw0$e.O0.g().q0(k25Var).m0();
            this.g = jw0_eM0;
        }
        this.j = gf.i;
        if (jw0_eM0.H0 && context == null) {
            nn2.h("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static /* synthetic */ int A(String str) {
        return O(str);
    }

    public static /* synthetic */ co3 B() {
        return l;
    }

    public static /* synthetic */ boolean C(zr1 zr1Var) {
        return R(zr1Var);
    }

    public static /* synthetic */ boolean D(jw0$e jw0_e, int i, zr1 zr1Var) {
        return X(jw0_e, i, zr1Var);
    }

    public static /* synthetic */ void E(jw0 jw0Var) {
        jw0Var.U();
    }

    public static void F(ir2$a ir2_a, jw0$e jw0_e, xc1$a[] xc1_aArr) {
        int iD = ir2_a.d();
        for (int i = 0; i < iD; i++) {
            e25 e25VarF = ir2_a.f(i);
            if (jw0_e.j(i, e25VarF)) {
                jw0_e.i(i, e25VarF);
                xc1_aArr[i] = null;
            }
        }
    }

    public static void G(ir2$a ir2_a, k25 k25Var, xc1$a[] xc1_aArr) {
        int iD = ir2_a.d();
        HashMap map = new HashMap();
        for (int i = 0; i < iD; i++) {
            H(ir2_a.f(i), k25Var, map);
        }
        H(ir2_a.h(), k25Var, map);
        for (int i2 = 0; i2 < iD; i2++) {
            j25 j25Var = (j25) map.get(Integer.valueOf(ir2_a.e(i2)));
            if (j25Var != null) {
                xc1_aArr[i2] = (j25Var.b.isEmpty() || ir2_a.f(i2).b(j25Var.a) == -1) ? null : new xc1$a(j25Var.a, qc2.n(j25Var.b));
            }
        }
    }

    public static void H(e25 e25Var, k25 k25Var, Map map) {
        j25 j25Var;
        for (int i = 0; i < e25Var.a; i++) {
            j25 j25Var2 = (j25) k25Var.H.get(e25Var.a(i));
            if (j25Var2 != null && ((j25Var = (j25) map.get(Integer.valueOf(j25Var2.a()))) == null || (j25Var.b.isEmpty() && !j25Var2.b.isEmpty()))) {
                map.put(Integer.valueOf(j25Var2.a()), j25Var2);
            }
        }
    }

    public static int I(zr1 zr1Var, p pVar) {
        for (int i = 0; i < pVar.size(); i++) {
            for (int i2 = 0; i2 < zr1Var.c.size(); i2++) {
                if (((ni2) zr1Var.c.get(i2)).b.equals(pVar.get(i))) {
                    return i;
                }
            }
        }
        return Integer.MAX_VALUE;
    }

    public static int J(zr1 zr1Var, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(zr1Var.d)) {
            return 4;
        }
        String strW = W(str);
        String strW2 = W(zr1Var.d);
        if (strW2 == null || strW == null) {
            return (z && strW2 == null) ? 1 : 0;
        }
        if (strW2.startsWith(strW) || strW.startsWith(strW2)) {
            return 3;
        }
        return f85.i1(strW2, "-")[0].equals(f85.i1(strW, "-")[0]) ? 2 : 0;
    }

    public static int K(d25 d25Var, int i, int i2, boolean z) {
        int i3;
        int i4 = Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE && i2 != Integer.MAX_VALUE) {
            for (int i5 = 0; i5 < d25Var.a; i5++) {
                zr1 zr1VarA = d25Var.a(i5);
                int i6 = zr1VarA.v;
                if (i6 > 0 && (i3 = zr1VarA.w) > 0) {
                    Point pointC = l25.c(z, i, i2, i6, i3);
                    int i7 = zr1VarA.v;
                    int i8 = zr1VarA.w;
                    int i9 = i7 * i8;
                    if (i7 >= ((int) (pointC.x * 0.98f)) && i8 >= ((int) (pointC.y * 0.98f)) && i9 < i4) {
                        i4 = i9;
                    }
                }
            }
        }
        return i4;
    }

    public static String M(Context context) {
        CaptioningManager captioningManager;
        Locale locale;
        if (context == null || (captioningManager = (CaptioningManager) context.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
            return null;
        }
        return f85.b0(locale);
    }

    public static int N(int i, int i2) {
        if (i == 0 || i != i2) {
            return Integer.bitCount(i & i2);
        }
        return Integer.MAX_VALUE;
    }

    public static int O(String str) {
        if (str == null) {
            return 0;
        }
        switch (str) {
            case "video/dolby-vision":
                return 5;
            case "video/av01":
                return 4;
            case "video/hevc":
                return 3;
            case "video/avc":
                return 1;
            case "video/x-vnd.on2.vp9":
                return 2;
            default:
                return 0;
        }
    }

    public static boolean Q(zr1 zr1Var) {
        String str = zr1Var.o;
        if (str == null) {
            return false;
        }
        str.getClass();
        switch (str) {
            case "audio/eac3-joc":
            case "audio/ac3":
            case "audio/ac4":
            case "audio/eac3":
                return true;
            default:
                return false;
        }
    }

    public static boolean R(zr1 zr1Var) {
        String str = zr1Var.o;
        if (str == null) {
            return false;
        }
        str.getClass();
        switch (str) {
            case "audio/eac3-joc":
            case "audio/ac4":
            case "audio/iamf":
                return true;
            default:
                return false;
        }
    }

    public static void S(jw0$e jw0_e, ir2$a ir2_a, int[][][] iArr, k54[] k54VarArr, xc1[] xc1VarArr) {
        int i = -1;
        boolean z = false;
        int i2 = 0;
        for (int i3 = 0; i3 < ir2_a.d(); i3++) {
            int iE = ir2_a.e(i3);
            xc1 xc1Var = xc1VarArr[i3];
            if (iE != 1 && xc1Var != null) {
                return;
            }
            if (iE == 1 && xc1Var != null && xc1Var.length() == 1) {
                if (X(jw0_e, iArr[i3][ir2_a.f(i3).b(xc1Var.d())][xc1Var.b(0)], xc1Var.k())) {
                    i2++;
                    i = i3;
                }
            }
        }
        if (i2 == 1) {
            int i4 = jw0_e.w.b ? 1 : 2;
            k54 k54Var = k54VarArr[i];
            if (k54Var != null && k54Var.b) {
                z = true;
            }
            k54VarArr[i] = new k54(i4, z);
        }
    }

    public static void T(ir2$a ir2_a, int[][][] iArr, k54[] k54VarArr, xc1[] xc1VarArr) {
        boolean z;
        int i = -1;
        int i2 = -1;
        int i3 = 0;
        while (true) {
            if (i3 >= ir2_a.d()) {
                z = true;
                break;
            }
            int iE = ir2_a.e(i3);
            xc1 xc1Var = xc1VarArr[i3];
            if ((iE == 1 || iE == 2) && xc1Var != null && Y(iArr[i3], ir2_a.f(i3), xc1Var)) {
                if (iE == 1) {
                    if (i2 != -1) {
                        z = false;
                        break;
                    }
                    i2 = i3;
                } else {
                    if (i != -1) {
                        z = false;
                        break;
                    }
                    i = i3;
                }
            }
            i3++;
        }
        if (z && ((i2 == -1 || i == -1) ? false : true)) {
            k54 k54Var = new k54(0, true);
            k54VarArr[i2] = k54Var;
            k54VarArr[i] = k54Var;
        }
    }

    public static String W(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    public static boolean X(jw0$e jw0_e, int i, zr1 zr1Var) {
        if (q.x(i) == 0) {
            return false;
        }
        if (jw0_e.w.c && (q.x(i) & 2048) == 0) {
            return false;
        }
        if (jw0_e.w.b) {
            boolean z = (zr1Var.J == 0 && zr1Var.K == 0) ? false : true;
            boolean z2 = (q.x(i) & DataUtil.SIZE_1K) != 0;
            if (z && !z2) {
                return false;
            }
        }
        return true;
    }

    public static boolean Y(int[][] iArr, e25 e25Var, xc1 xc1Var) {
        if (xc1Var == null) {
            return false;
        }
        int iB = e25Var.b(xc1Var.d());
        for (int i = 0; i < xc1Var.length(); i++) {
            if (q.r(iArr[iB][xc1Var.b(i)]) != 32) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ List r(jw0 jw0Var, jw0$e jw0_e, boolean z, int[] iArr, int i, d25 d25Var, int[] iArr2) {
        jw0Var.getClass();
        return jw0$b.e(i, d25Var, jw0_e, iArr2, z, new iw0(jw0Var, jw0_e), iArr[i]);
    }

    public static /* synthetic */ List s(jw0$e jw0_e, int i, d25 d25Var, int[] iArr) {
        return jw0$c.e(i, d25Var, jw0_e, iArr);
    }

    public static /* synthetic */ boolean t(jw0 jw0Var, jw0$e jw0_e, zr1 zr1Var) {
        return jw0Var.P(zr1Var, jw0_e);
    }

    public static /* synthetic */ List u(jw0$e jw0_e, String str, int[] iArr, Point point, int i, d25 d25Var, int[] iArr2) {
        return jw0$j.h(i, d25Var, jw0_e, iArr2, str, iArr[i], point);
    }

    public static /* synthetic */ int v(Integer num, Integer num2) {
        if (num.intValue() == -1) {
            return num2.intValue() == -1 ? 0 : -1;
        }
        if (num2.intValue() == -1) {
            return 1;
        }
        return num.intValue() - num2.intValue();
    }

    public static /* synthetic */ List w(jw0$e jw0_e, String str, String str2, int i, d25 d25Var, int[] iArr) {
        return jw0$h.e(i, d25Var, jw0_e, iArr, str, str2);
    }

    public static /* synthetic */ int x(d25 d25Var, int i, int i2, boolean z) {
        return K(d25Var, i, i2, z);
    }

    public static /* synthetic */ int y(int i, int i2) {
        return N(i, i2);
    }

    public static /* synthetic */ int z(zr1 zr1Var, p pVar) {
        return I(zr1Var, pVar);
    }

    public jw0$e L() {
        jw0$e jw0_e;
        synchronized (this.d) {
            jw0_e = this.g;
        }
        return jw0_e;
    }

    public final boolean P(zr1 zr1Var, jw0$e jw0_e) {
        int i;
        jw0$g jw0_g;
        jw0$g jw0_g2;
        if (!jw0_e.H0) {
            return true;
        }
        Boolean bool = this.k;
        if ((bool != null && bool.booleanValue()) || (i = zr1Var.G) == -1 || i <= 2) {
            return true;
        }
        if (!Q(zr1Var) || (Build$VERSION.SDK_INT >= 32 && (jw0_g2 = this.i) != null && jw0_g2.d())) {
            return Build$VERSION.SDK_INT >= 32 && (jw0_g = this.i) != null && jw0_g.d() && this.i.b() && this.i.c() && this.i.a(this.j, zr1Var);
        }
        return true;
    }

    public final void U() {
        boolean z;
        jw0$g jw0_g;
        synchronized (this.d) {
            try {
                z = this.g.H0 && Build$VERSION.SDK_INT >= 32 && (jw0_g = this.i) != null && jw0_g.d();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            f();
        }
    }

    public final void V(androidx.media3.exoplayer.p pVar) {
        boolean z;
        synchronized (this.d) {
            z = this.g.L0;
        }
        if (z) {
            g(pVar);
        }
    }

    public xc1$a[] Z(ir2$a ir2_a, int[][][] iArr, int[] iArr2, jw0$e jw0_e) {
        String str;
        int iD = ir2_a.d();
        xc1$a[] xc1_aArr = new xc1$a[iD];
        Pair pairA0 = a0(ir2_a, iArr, iArr2, jw0_e);
        if (pairA0 != null) {
            xc1_aArr[((Integer) pairA0.second).intValue()] = (xc1$a) pairA0.first;
        }
        if (pairA0 == null) {
            str = null;
        } else {
            Object obj = pairA0.first;
            str = ((xc1$a) obj).a.a(((xc1$a) obj).b[0]).d;
        }
        Pair pairF0 = f0(ir2_a, iArr, iArr2, jw0_e, str);
        String str2 = str;
        Pair pairB0 = (jw0_e.E || pairF0 == null) ? b0(ir2_a, iArr, jw0_e) : null;
        if (pairB0 != null) {
            xc1_aArr[((Integer) pairB0.second).intValue()] = (xc1$a) pairB0.first;
        } else if (pairF0 != null) {
            xc1_aArr[((Integer) pairF0.second).intValue()] = (xc1$a) pairF0.first;
        }
        Pair pairD0 = d0(ir2_a, iArr, jw0_e, str2);
        if (pairD0 != null) {
            xc1_aArr[((Integer) pairD0.second).intValue()] = (xc1$a) pairD0.first;
        }
        for (int i = 0; i < iD; i++) {
            int iE = ir2_a.e(i);
            if (iE != 2 && iE != 1 && iE != 3 && iE != 4) {
                xc1_aArr[i] = c0(iE, ir2_a.f(i), iArr[i], jw0_e);
            }
        }
        return xc1_aArr;
    }

    @Override // androidx.media3.exoplayer.q$a
    public void a(androidx.media3.exoplayer.p pVar) {
        V(pVar);
    }

    public Pair a0(ir2$a ir2_a, int[][][] iArr, int[] iArr2, jw0$e jw0_e) {
        boolean z = false;
        for (int i = 0; i < ir2_a.d(); i++) {
            if (2 == ir2_a.e(i) && ir2_a.f(i).a > 0) {
                z = true;
                break;
            }
        }
        return e0(1, ir2_a, iArr, new ew0(this, jw0_e, z, iArr2), new fw0());
    }

    public Pair b0(ir2$a ir2_a, int[][][] iArr, jw0$e jw0_e) {
        if (jw0_e.w.a == 2) {
            return null;
        }
        return e0(4, ir2_a, iArr, new aw0(jw0_e), new bw0());
    }

    @Override // defpackage.m25
    public /* bridge */ /* synthetic */ k25 c() {
        return L();
    }

    public xc1$a c0(int i, e25 e25Var, int[][] iArr, jw0$e jw0_e) {
        if (jw0_e.w.a == 2) {
            return null;
        }
        int i2 = 0;
        d25 d25Var = null;
        jw0$d jw0_d = null;
        for (int i3 = 0; i3 < e25Var.a; i3++) {
            d25 d25VarA = e25Var.a(i3);
            int[] iArr2 = iArr[i3];
            for (int i4 = 0; i4 < d25VarA.a; i4++) {
                if (q.m(iArr2[i4], jw0_e.I0)) {
                    jw0$d jw0_d2 = new jw0$d(d25VarA.a(i4), iArr2[i4]);
                    if (jw0_d == null || jw0_d2.a(jw0_d) > 0) {
                        d25Var = d25VarA;
                        i2 = i4;
                        jw0_d = jw0_d2;
                    }
                }
            }
        }
        if (d25Var == null) {
            return null;
        }
        return new xc1$a(d25Var, i2);
    }

    public Pair d0(ir2$a ir2_a, int[][][] iArr, jw0$e jw0_e, String str) {
        if (jw0_e.w.a == 2) {
            return null;
        }
        return e0(3, ir2_a, iArr, new gw0(jw0_e, str, jw0_e.B ? M(this.e) : null), new hw0());
    }

    public final Pair e0(int i, ir2$a ir2_a, int[][][] iArr, jw0$i$a jw0_i_a, Comparator comparator) {
        int i2;
        p pVarOf;
        ir2$a ir2_a2 = ir2_a;
        ArrayList arrayList = new ArrayList();
        int iD = ir2_a2.d();
        int i3 = 0;
        while (i3 < iD) {
            if (i == ir2_a2.e(i3)) {
                e25 e25VarF = ir2_a2.f(i3);
                for (int i4 = 0; i4 < e25VarF.a; i4++) {
                    d25 d25VarA = e25VarF.a(i4);
                    List listA = jw0_i_a.a(i3, d25VarA, iArr[i3][i4]);
                    boolean[] zArr = new boolean[d25VarA.a];
                    int i5 = 0;
                    while (i5 < d25VarA.a) {
                        jw0$i jw0_i = (jw0$i) listA.get(i5);
                        int iA = jw0_i.a();
                        if (zArr[i5] || iA == 0) {
                            i2 = iD;
                        } else {
                            if (iA == 1) {
                                pVarOf = p.of(jw0_i);
                            } else {
                                p arrayList2 = new ArrayList();
                                arrayList2.add(jw0_i);
                                int i6 = i5 + 1;
                                while (i6 < d25VarA.a) {
                                    jw0$i jw0_i2 = (jw0$i) listA.get(i6);
                                    int i7 = iD;
                                    if (jw0_i2.a() == 2 && jw0_i.b(jw0_i2)) {
                                        arrayList2.add(jw0_i2);
                                        zArr[i6] = true;
                                    }
                                    i6++;
                                    iD = i7;
                                }
                                pVarOf = arrayList2;
                            }
                            i2 = iD;
                            arrayList.add(pVarOf);
                        }
                        i5++;
                        iD = i2;
                    }
                }
            }
            i3++;
            ir2_a2 = ir2_a;
            iD = iD;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i8 = 0; i8 < list.size(); i8++) {
            iArr2[i8] = ((jw0$i) list.get(i8)).c;
        }
        jw0$i jw0_i3 = (jw0$i) list.get(0);
        return Pair.create(new xc1$a(jw0_i3.b, iArr2), Integer.valueOf(jw0_i3.a));
    }

    public Pair f0(ir2$a ir2_a, int[][][] iArr, int[] iArr2, jw0$e jw0_e, String str) {
        Context context;
        Point pointR = null;
        if (jw0_e.w.a == 2) {
            return null;
        }
        if (jw0_e.k && (context = this.e) != null) {
            pointR = f85.R(context);
        }
        return e0(2, ir2_a, iArr, new cw0(jw0_e, str, iArr2, pointR), new dw0());
    }

    public final void g0(jw0$e jw0_e) {
        boolean zEquals;
        fw3.n(jw0_e);
        synchronized (this.d) {
            zEquals = this.g.equals(jw0_e);
            this.g = jw0_e;
        }
        if (zEquals) {
            return;
        }
        if (jw0_e.H0 && this.e == null) {
            nn2.h("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        f();
    }

    @Override // defpackage.m25
    public boolean h() {
        return true;
    }

    @Override // defpackage.m25
    public void j() {
        jw0$g jw0_g;
        synchronized (this.d) {
            try {
                Thread thread = this.h;
                if (thread != null) {
                    fw3.t(thread == Thread.currentThread(), "DefaultTrackSelector is accessed on the wrong thread.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (Build$VERSION.SDK_INT >= 32 && (jw0_g = this.i) != null) {
            jw0_g.e();
            this.i = null;
        }
        super.j();
    }

    @Override // defpackage.m25
    public void l(gf gfVar) {
        if (this.j.equals(gfVar)) {
            return;
        }
        this.j = gfVar;
        U();
    }

    @Override // defpackage.m25
    public void m(k25 k25Var) {
        if (k25Var instanceof jw0$e) {
            g0((jw0$e) k25Var);
        }
        g0(new jw0$e$a(L(), null).q0(k25Var).m0());
    }

    @Override // defpackage.ir2
    public final Pair q(ir2$a ir2_a, int[][][] iArr, int[] iArr2, cv2$b cv2_b, iz4 iz4Var) {
        jw0$e jw0_e;
        Context context;
        synchronized (this.d) {
            this.h = Thread.currentThread();
            jw0_e = this.g;
        }
        Boolean boolValueOf = this.k;
        if (boolValueOf == null && (context = this.e) != null) {
            boolValueOf = Boolean.valueOf(f85.J0(context));
            this.k = boolValueOf;
        }
        if (jw0_e.H0 && Build$VERSION.SDK_INT >= 32 && this.i == null) {
            this.i = new jw0$g(this.e, this, boolValueOf);
        }
        int iD = ir2_a.d();
        xc1$a[] xc1_aArrZ = Z(ir2_a, iArr, iArr2, jw0_e);
        G(ir2_a, jw0_e, xc1_aArrZ);
        F(ir2_a, jw0_e, xc1_aArrZ);
        for (int i = 0; i < iD; i++) {
            int iE = ir2_a.e(i);
            if (jw0_e.h(i) || jw0_e.I.contains(Integer.valueOf(iE))) {
                xc1_aArrZ[i] = null;
            }
        }
        xc1[] xc1VarArrA = this.f.a(xc1_aArrZ, b(), cv2_b, iz4Var);
        k54[] k54VarArr = new k54[iD];
        for (int i2 = 0; i2 < iD; i2++) {
            k54VarArr[i2] = (jw0_e.h(i2) || jw0_e.I.contains(Integer.valueOf(ir2_a.e(i2))) || (ir2_a.e(i2) != -2 && xc1VarArrA[i2] == null)) ? null : k54.c;
        }
        if (jw0_e.J0) {
            T(ir2_a, iArr, k54VarArr, xc1VarArrA);
        }
        if (jw0_e.w.a != 0) {
            S(jw0_e, ir2_a, iArr, k54VarArr, xc1VarArrA);
        }
        return Pair.create(k54VarArr, xc1VarArrA);
    }

    @Override // defpackage.m25
    public q$a d() {
        return this;
    }

    public jw0(Context context, xc1$b xc1_b) {
        this(context, jw0$e.O0, xc1_b);
    }

    public jw0(Context context, k25 k25Var, xc1$b xc1_b) {
        this(k25Var, xc1_b, context);
    }

    public jw0(Context context) {
        this(context, new n3$b());
    }
}
