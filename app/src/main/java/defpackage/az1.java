package defpackage;

import android.util.Size;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class az1 {
    public static List a(ps4$b ps4_b, ps4$b ps4_b2) {
        ArrayList arrayList = new ArrayList();
        ps4$d ps4_d = ps4$d.PRIV;
        arrayList.add(new os4(ps4.c(ps4_d, ps4_b), ps4.c(ps4$d.JPEG, ps4_b2)));
        arrayList.add(new os4(ps4.c(ps4_d, ps4_b), ps4.c(ps4$d.JPEG_R, ps4_b2)));
        return arrayList;
    }

    public static List b(Size size, xt4 xt4Var) {
        ArrayList arrayList = new ArrayList();
        ps4 ps4VarK = ps4.k(34, size, xt4Var);
        os4 os4Var = new os4();
        os4Var.a(ps4VarK);
        arrayList.add(os4Var);
        os4 os4Var2 = new os4();
        os4Var2.a(ps4VarK);
        os4Var2.a(ps4VarK);
        arrayList.add(os4Var2);
        return arrayList;
    }

    public static List c() {
        ArrayList arrayList = new ArrayList();
        ps4$d ps4_d = ps4$d.PRIV;
        ps4$b ps4_b = ps4$b.S1080P_16_9;
        arrayList.add(new os4(ps4.c(ps4_d, ps4_b)));
        ps4$b ps4_b2 = ps4$b.S720P_16_9;
        arrayList.add(new os4(ps4.c(ps4_d, ps4_b2)));
        ps4$b ps4_b3 = ps4$b.MAXIMUM_16_9;
        arrayList.addAll(a(ps4_b, ps4_b3));
        ps4$b ps4_b4 = ps4$b.UHD;
        arrayList.addAll(a(ps4_b, ps4_b4));
        arrayList.addAll(a(ps4_b, ps4$b.S1440P_16_9));
        arrayList.addAll(a(ps4_b, ps4_b));
        arrayList.addAll(a(ps4_b2, ps4_b3));
        arrayList.addAll(a(ps4_b2, ps4_b4));
        arrayList.addAll(a(ps4_b2, ps4_b));
        ps4$b ps4_b5 = ps4$b.X_VGA;
        ps4$b ps4_b6 = ps4$b.MAXIMUM_4_3;
        arrayList.addAll(a(ps4_b5, ps4_b6));
        arrayList.addAll(a(ps4$b.S1080P_4_3, ps4_b6));
        return arrayList;
    }

    public static List d(int i, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(i());
        if (i == 0 || i == 4 || i == 1 || i == 3) {
            arrayList.addAll(k());
        }
        if (i == 1 || i == 3) {
            arrayList.addAll(h());
        }
        if (z) {
            arrayList.addAll(m());
        }
        if (z2 && i == 0) {
            arrayList.addAll(f());
        }
        if (i == 3) {
            arrayList.addAll(j());
        }
        return arrayList;
    }

    public static List e() {
        ArrayList arrayList = new ArrayList();
        os4 os4Var = new os4();
        ps4$d ps4_d = ps4$d.PRIV;
        ps4$b ps4_b = ps4$b.MAXIMUM;
        os4Var.a(ps4.c(ps4_d, ps4_b));
        arrayList.add(os4Var);
        os4 os4Var2 = new os4();
        ps4$d ps4_d2 = ps4$d.YUV;
        os4Var2.a(ps4.c(ps4_d2, ps4_b));
        arrayList.add(os4Var2);
        os4 os4Var3 = new os4();
        ps4$b ps4_b2 = ps4$b.PREVIEW;
        os4Var3.a(ps4.c(ps4_d, ps4_b2));
        ps4$d ps4_d3 = ps4$d.JPEG;
        os4Var3.a(ps4.c(ps4_d3, ps4_b));
        arrayList.add(os4Var3);
        os4 os4Var4 = new os4();
        os4Var4.a(ps4.c(ps4_d, ps4_b2));
        os4Var4.a(ps4.c(ps4_d2, ps4_b));
        arrayList.add(os4Var4);
        os4 os4Var5 = new os4();
        os4Var5.a(ps4.c(ps4_d2, ps4_b2));
        os4Var5.a(ps4.c(ps4_d2, ps4_b));
        arrayList.add(os4Var5);
        os4 os4Var6 = new os4();
        os4Var6.a(ps4.c(ps4_d, ps4_b2));
        ps4$b ps4_b3 = ps4$b.RECORD;
        os4Var6.a(ps4.c(ps4_d, ps4_b3));
        arrayList.add(os4Var6);
        os4 os4Var7 = new os4();
        os4Var7.a(ps4.c(ps4_d, ps4_b2));
        os4Var7.a(ps4.c(ps4_d, ps4_b3));
        os4Var7.a(ps4.c(ps4_d2, ps4_b3));
        arrayList.add(os4Var7);
        os4 os4Var8 = new os4();
        os4Var8.a(ps4.c(ps4_d, ps4_b2));
        os4Var8.a(ps4.c(ps4_d, ps4_b3));
        os4Var8.a(ps4.c(ps4_d3, ps4_b3));
        arrayList.add(os4Var8);
        return arrayList;
    }

    public static List f() {
        ArrayList arrayList = new ArrayList();
        os4 os4Var = new os4();
        ps4$d ps4_d = ps4$d.PRIV;
        ps4$b ps4_b = ps4$b.PREVIEW;
        os4Var.a(ps4.c(ps4_d, ps4_b));
        ps4$b ps4_b2 = ps4$b.MAXIMUM;
        os4Var.a(ps4.c(ps4_d, ps4_b2));
        arrayList.add(os4Var);
        os4 os4Var2 = new os4();
        os4Var2.a(ps4.c(ps4_d, ps4_b));
        ps4$d ps4_d2 = ps4$d.YUV;
        os4Var2.a(ps4.c(ps4_d2, ps4_b2));
        arrayList.add(os4Var2);
        os4 os4Var3 = new os4();
        os4Var3.a(ps4.c(ps4_d2, ps4_b));
        os4Var3.a(ps4.c(ps4_d2, ps4_b2));
        arrayList.add(os4Var3);
        return arrayList;
    }

    public static List g() {
        ArrayList arrayList = new ArrayList();
        os4 os4Var = new os4();
        ps4$d ps4_d = ps4$d.YUV;
        ps4$b ps4_b = ps4$b.S1440P_4_3;
        os4Var.a(ps4.c(ps4_d, ps4_b));
        arrayList.add(os4Var);
        os4 os4Var2 = new os4();
        ps4$d ps4_d2 = ps4$d.PRIV;
        os4Var2.a(ps4.c(ps4_d2, ps4_b));
        arrayList.add(os4Var2);
        os4 os4Var3 = new os4();
        ps4$d ps4_d3 = ps4$d.JPEG;
        os4Var3.a(ps4.c(ps4_d3, ps4_b));
        arrayList.add(os4Var3);
        os4 os4Var4 = new os4();
        ps4$b ps4_b2 = ps4$b.S720P_16_9;
        os4Var4.a(ps4.c(ps4_d, ps4_b2));
        os4Var4.a(ps4.c(ps4_d3, ps4_b));
        arrayList.add(os4Var4);
        os4 os4Var5 = new os4();
        os4Var5.a(ps4.c(ps4_d2, ps4_b2));
        os4Var5.a(ps4.c(ps4_d3, ps4_b));
        arrayList.add(os4Var5);
        os4 os4Var6 = new os4();
        os4Var6.a(ps4.c(ps4_d, ps4_b2));
        os4Var6.a(ps4.c(ps4_d, ps4_b));
        arrayList.add(os4Var6);
        os4 os4Var7 = new os4();
        os4Var7.a(ps4.c(ps4_d, ps4_b2));
        os4Var7.a(ps4.c(ps4_d2, ps4_b));
        arrayList.add(os4Var7);
        os4 os4Var8 = new os4();
        os4Var8.a(ps4.c(ps4_d2, ps4_b2));
        os4Var8.a(ps4.c(ps4_d, ps4_b));
        arrayList.add(os4Var8);
        os4 os4Var9 = new os4();
        os4Var9.a(ps4.c(ps4_d2, ps4_b2));
        os4Var9.a(ps4.c(ps4_d2, ps4_b));
        arrayList.add(os4Var9);
        return arrayList;
    }

    public static List h() {
        ArrayList arrayList = new ArrayList();
        os4 os4Var = new os4();
        ps4$d ps4_d = ps4$d.PRIV;
        ps4$b ps4_b = ps4$b.PREVIEW;
        os4Var.a(ps4.c(ps4_d, ps4_b));
        ps4$b ps4_b2 = ps4$b.MAXIMUM;
        os4Var.a(ps4.c(ps4_d, ps4_b2));
        arrayList.add(os4Var);
        os4 os4Var2 = new os4();
        os4Var2.a(ps4.c(ps4_d, ps4_b));
        ps4$d ps4_d2 = ps4$d.YUV;
        os4Var2.a(ps4.c(ps4_d2, ps4_b2));
        arrayList.add(os4Var2);
        os4 os4Var3 = new os4();
        os4Var3.a(ps4.c(ps4_d2, ps4_b));
        os4Var3.a(ps4.c(ps4_d2, ps4_b2));
        arrayList.add(os4Var3);
        os4 os4Var4 = new os4();
        os4Var4.a(ps4.c(ps4_d, ps4_b));
        os4Var4.a(ps4.c(ps4_d, ps4_b));
        os4Var4.a(ps4.c(ps4$d.JPEG, ps4_b2));
        arrayList.add(os4Var4);
        os4 os4Var5 = new os4();
        ps4$b ps4_b3 = ps4$b.VGA;
        os4Var5.a(ps4.c(ps4_d2, ps4_b3));
        os4Var5.a(ps4.c(ps4_d, ps4_b));
        os4Var5.a(ps4.c(ps4_d2, ps4_b2));
        arrayList.add(os4Var5);
        os4 os4Var6 = new os4();
        os4Var6.a(ps4.c(ps4_d2, ps4_b3));
        os4Var6.a(ps4.c(ps4_d2, ps4_b));
        os4Var6.a(ps4.c(ps4_d2, ps4_b2));
        arrayList.add(os4Var6);
        return arrayList;
    }

    public static List i() {
        ArrayList arrayList = new ArrayList();
        os4 os4Var = new os4();
        ps4$d ps4_d = ps4$d.PRIV;
        ps4$b ps4_b = ps4$b.MAXIMUM;
        os4Var.a(ps4.c(ps4_d, ps4_b));
        arrayList.add(os4Var);
        os4 os4Var2 = new os4();
        ps4$d ps4_d2 = ps4$d.JPEG;
        os4Var2.a(ps4.c(ps4_d2, ps4_b));
        arrayList.add(os4Var2);
        os4 os4Var3 = new os4();
        ps4$d ps4_d3 = ps4$d.YUV;
        os4Var3.a(ps4.c(ps4_d3, ps4_b));
        arrayList.add(os4Var3);
        os4 os4Var4 = new os4();
        ps4$b ps4_b2 = ps4$b.PREVIEW;
        os4Var4.a(ps4.c(ps4_d, ps4_b2));
        os4Var4.a(ps4.c(ps4_d2, ps4_b));
        arrayList.add(os4Var4);
        os4 os4Var5 = new os4();
        os4Var5.a(ps4.c(ps4_d3, ps4_b2));
        os4Var5.a(ps4.c(ps4_d2, ps4_b));
        arrayList.add(os4Var5);
        os4 os4Var6 = new os4();
        os4Var6.a(ps4.c(ps4_d, ps4_b2));
        os4Var6.a(ps4.c(ps4_d, ps4_b2));
        arrayList.add(os4Var6);
        os4 os4Var7 = new os4();
        os4Var7.a(ps4.c(ps4_d, ps4_b2));
        os4Var7.a(ps4.c(ps4_d3, ps4_b2));
        arrayList.add(os4Var7);
        os4 os4Var8 = new os4();
        os4Var8.a(ps4.c(ps4_d, ps4_b2));
        os4Var8.a(ps4.c(ps4_d3, ps4_b2));
        os4Var8.a(ps4.c(ps4_d2, ps4_b));
        arrayList.add(os4Var8);
        return arrayList;
    }

    public static List j() {
        ArrayList arrayList = new ArrayList();
        os4 os4Var = new os4();
        ps4$d ps4_d = ps4$d.PRIV;
        ps4$b ps4_b = ps4$b.PREVIEW;
        os4Var.a(ps4.c(ps4_d, ps4_b));
        ps4$b ps4_b2 = ps4$b.VGA;
        os4Var.a(ps4.c(ps4_d, ps4_b2));
        ps4$d ps4_d2 = ps4$d.YUV;
        ps4$b ps4_b3 = ps4$b.MAXIMUM;
        os4Var.a(ps4.c(ps4_d2, ps4_b3));
        ps4$d ps4_d3 = ps4$d.RAW;
        os4Var.a(ps4.c(ps4_d3, ps4_b3));
        arrayList.add(os4Var);
        os4 os4Var2 = new os4();
        os4Var2.a(ps4.c(ps4_d, ps4_b));
        os4Var2.a(ps4.c(ps4_d, ps4_b2));
        os4Var2.a(ps4.c(ps4$d.JPEG, ps4_b3));
        os4Var2.a(ps4.c(ps4_d3, ps4_b3));
        arrayList.add(os4Var2);
        return arrayList;
    }

    public static List k() {
        ArrayList arrayList = new ArrayList();
        os4 os4Var = new os4();
        ps4$d ps4_d = ps4$d.PRIV;
        ps4$b ps4_b = ps4$b.PREVIEW;
        os4Var.a(ps4.c(ps4_d, ps4_b));
        ps4$b ps4_b2 = ps4$b.RECORD;
        os4Var.a(ps4.c(ps4_d, ps4_b2));
        arrayList.add(os4Var);
        os4 os4Var2 = new os4();
        os4Var2.a(ps4.c(ps4_d, ps4_b));
        ps4$d ps4_d2 = ps4$d.YUV;
        os4Var2.a(ps4.c(ps4_d2, ps4_b2));
        arrayList.add(os4Var2);
        os4 os4Var3 = new os4();
        os4Var3.a(ps4.c(ps4_d2, ps4_b));
        os4Var3.a(ps4.c(ps4_d2, ps4_b2));
        arrayList.add(os4Var3);
        os4 os4Var4 = new os4();
        os4Var4.a(ps4.c(ps4_d, ps4_b));
        os4Var4.a(ps4.c(ps4_d, ps4_b2));
        ps4$d ps4_d3 = ps4$d.JPEG;
        os4Var4.a(ps4.c(ps4_d3, ps4_b2));
        arrayList.add(os4Var4);
        os4 os4Var5 = new os4();
        os4Var5.a(ps4.c(ps4_d, ps4_b));
        os4Var5.a(ps4.c(ps4_d2, ps4_b2));
        os4Var5.a(ps4.c(ps4_d3, ps4_b2));
        arrayList.add(os4Var5);
        os4 os4Var6 = new os4();
        os4Var6.a(ps4.c(ps4_d2, ps4_b));
        os4Var6.a(ps4.c(ps4_d2, ps4_b));
        os4Var6.a(ps4.c(ps4_d3, ps4$b.MAXIMUM));
        arrayList.add(os4Var6);
        return arrayList;
    }

    public static List l() {
        ArrayList arrayList = new ArrayList();
        os4 os4Var = new os4();
        ps4$d ps4_d = ps4$d.PRIV;
        ps4$b ps4_b = ps4$b.S1440P_4_3;
        os4Var.a(ps4.c(ps4_d, ps4_b));
        arrayList.add(os4Var);
        os4 os4Var2 = new os4();
        ps4$d ps4_d2 = ps4$d.YUV;
        os4Var2.a(ps4.c(ps4_d2, ps4_b));
        arrayList.add(os4Var2);
        os4 os4Var3 = new os4();
        os4Var3.a(ps4.c(ps4_d, ps4_b));
        ps4$d ps4_d3 = ps4$d.JPEG;
        ps4$b ps4_b2 = ps4$b.MAXIMUM;
        os4Var3.a(ps4.c(ps4_d3, ps4_b2));
        arrayList.add(os4Var3);
        os4 os4Var4 = new os4();
        os4Var4.a(ps4.c(ps4_d2, ps4_b));
        os4Var4.a(ps4.c(ps4_d3, ps4_b2));
        arrayList.add(os4Var4);
        os4 os4Var5 = new os4();
        os4Var5.a(ps4.c(ps4_d, ps4_b));
        os4Var5.a(ps4.c(ps4_d2, ps4_b2));
        arrayList.add(os4Var5);
        os4 os4Var6 = new os4();
        os4Var6.a(ps4.c(ps4_d2, ps4_b));
        os4Var6.a(ps4.c(ps4_d2, ps4_b2));
        arrayList.add(os4Var6);
        os4 os4Var7 = new os4();
        ps4$b ps4_b3 = ps4$b.PREVIEW;
        os4Var7.a(ps4.c(ps4_d, ps4_b3));
        os4Var7.a(ps4.c(ps4_d, ps4_b));
        arrayList.add(os4Var7);
        os4 os4Var8 = new os4();
        os4Var8.a(ps4.c(ps4_d2, ps4_b3));
        os4Var8.a(ps4.c(ps4_d, ps4_b));
        arrayList.add(os4Var8);
        os4 os4Var9 = new os4();
        os4Var9.a(ps4.c(ps4_d, ps4_b3));
        os4Var9.a(ps4.c(ps4_d2, ps4_b));
        arrayList.add(os4Var9);
        os4 os4Var10 = new os4();
        os4Var10.a(ps4.c(ps4_d2, ps4_b3));
        os4Var10.a(ps4.c(ps4_d2, ps4_b));
        arrayList.add(os4Var10);
        return arrayList;
    }

    public static List m() {
        ArrayList arrayList = new ArrayList();
        os4 os4Var = new os4();
        ps4$d ps4_d = ps4$d.RAW;
        ps4$b ps4_b = ps4$b.MAXIMUM;
        os4Var.a(ps4.c(ps4_d, ps4_b));
        arrayList.add(os4Var);
        os4 os4Var2 = new os4();
        ps4$d ps4_d2 = ps4$d.PRIV;
        ps4$b ps4_b2 = ps4$b.PREVIEW;
        os4Var2.a(ps4.c(ps4_d2, ps4_b2));
        os4Var2.a(ps4.c(ps4_d, ps4_b));
        arrayList.add(os4Var2);
        os4 os4Var3 = new os4();
        ps4$d ps4_d3 = ps4$d.YUV;
        os4Var3.a(ps4.c(ps4_d3, ps4_b2));
        os4Var3.a(ps4.c(ps4_d, ps4_b));
        arrayList.add(os4Var3);
        os4 os4Var4 = new os4();
        os4Var4.a(ps4.c(ps4_d2, ps4_b2));
        os4Var4.a(ps4.c(ps4_d2, ps4_b2));
        os4Var4.a(ps4.c(ps4_d, ps4_b));
        arrayList.add(os4Var4);
        os4 os4Var5 = new os4();
        os4Var5.a(ps4.c(ps4_d2, ps4_b2));
        os4Var5.a(ps4.c(ps4_d3, ps4_b2));
        os4Var5.a(ps4.c(ps4_d, ps4_b));
        arrayList.add(os4Var5);
        os4 os4Var6 = new os4();
        os4Var6.a(ps4.c(ps4_d3, ps4_b2));
        os4Var6.a(ps4.c(ps4_d3, ps4_b2));
        os4Var6.a(ps4.c(ps4_d, ps4_b));
        arrayList.add(os4Var6);
        os4 os4Var7 = new os4();
        os4Var7.a(ps4.c(ps4_d2, ps4_b2));
        ps4$d ps4_d4 = ps4$d.JPEG;
        os4Var7.a(ps4.c(ps4_d4, ps4_b));
        os4Var7.a(ps4.c(ps4_d, ps4_b));
        arrayList.add(os4Var7);
        os4 os4Var8 = new os4();
        os4Var8.a(ps4.c(ps4_d3, ps4_b2));
        os4Var8.a(ps4.c(ps4_d4, ps4_b));
        os4Var8.a(ps4.c(ps4_d, ps4_b));
        arrayList.add(os4Var8);
        return arrayList;
    }

    public static List n() {
        ArrayList arrayList = new ArrayList();
        os4 os4Var = new os4();
        ps4$d ps4_d = ps4$d.PRIV;
        ps4$b ps4_b = ps4$b.S1440P_4_3;
        rn4 rn4Var = rn4.PREVIEW_VIDEO_STILL;
        os4Var.a(ps4.d(ps4_d, ps4_b, rn4Var));
        arrayList.add(os4Var);
        os4 os4Var2 = new os4();
        ps4$d ps4_d2 = ps4$d.YUV;
        os4Var2.a(ps4.d(ps4_d2, ps4_b, rn4Var));
        arrayList.add(os4Var2);
        os4 os4Var3 = new os4();
        ps4$b ps4_b2 = ps4$b.RECORD;
        rn4 rn4Var2 = rn4.VIDEO_RECORD;
        os4Var3.a(ps4.d(ps4_d, ps4_b2, rn4Var2));
        arrayList.add(os4Var3);
        os4 os4Var4 = new os4();
        os4Var4.a(ps4.d(ps4_d2, ps4_b2, rn4Var2));
        arrayList.add(os4Var4);
        os4 os4Var5 = new os4();
        ps4$d ps4_d3 = ps4$d.JPEG;
        ps4$b ps4_b3 = ps4$b.MAXIMUM;
        rn4 rn4Var3 = rn4.STILL_CAPTURE;
        os4Var5.a(ps4.d(ps4_d3, ps4_b3, rn4Var3));
        arrayList.add(os4Var5);
        os4 os4Var6 = new os4();
        os4Var6.a(ps4.d(ps4_d2, ps4_b3, rn4Var3));
        arrayList.add(os4Var6);
        os4 os4Var7 = new os4();
        ps4$b ps4_b4 = ps4$b.PREVIEW;
        rn4 rn4Var4 = rn4.PREVIEW;
        os4Var7.a(ps4.d(ps4_d, ps4_b4, rn4Var4));
        os4Var7.a(ps4.d(ps4_d3, ps4_b3, rn4Var3));
        arrayList.add(os4Var7);
        os4 os4Var8 = new os4();
        os4Var8.a(ps4.d(ps4_d, ps4_b4, rn4Var4));
        os4Var8.a(ps4.d(ps4_d2, ps4_b3, rn4Var3));
        arrayList.add(os4Var8);
        os4 os4Var9 = new os4();
        os4Var9.a(ps4.d(ps4_d, ps4_b4, rn4Var4));
        os4Var9.a(ps4.d(ps4_d, ps4_b2, rn4Var2));
        arrayList.add(os4Var9);
        os4 os4Var10 = new os4();
        os4Var10.a(ps4.d(ps4_d, ps4_b4, rn4Var4));
        os4Var10.a(ps4.d(ps4_d2, ps4_b2, rn4Var2));
        arrayList.add(os4Var10);
        os4 os4Var11 = new os4();
        os4Var11.a(ps4.d(ps4_d, ps4_b4, rn4Var4));
        os4Var11.a(ps4.d(ps4_d2, ps4_b4, rn4Var4));
        arrayList.add(os4Var11);
        os4 os4Var12 = new os4();
        os4Var12.a(ps4.d(ps4_d, ps4_b4, rn4Var4));
        os4Var12.a(ps4.d(ps4_d, ps4_b2, rn4Var2));
        os4Var12.a(ps4.d(ps4_d3, ps4_b2, rn4Var3));
        arrayList.add(os4Var12);
        os4 os4Var13 = new os4();
        os4Var13.a(ps4.d(ps4_d, ps4_b4, rn4Var4));
        os4Var13.a(ps4.d(ps4_d2, ps4_b2, rn4Var2));
        os4Var13.a(ps4.d(ps4_d3, ps4_b2, rn4Var3));
        arrayList.add(os4Var13);
        os4 os4Var14 = new os4();
        os4Var14.a(ps4.d(ps4_d, ps4_b4, rn4Var4));
        os4Var14.a(ps4.d(ps4_d2, ps4_b4, rn4Var4));
        os4Var14.a(ps4.d(ps4_d3, ps4_b3, rn4Var3));
        arrayList.add(os4Var14);
        return arrayList;
    }

    public static List o() {
        ArrayList arrayList = new ArrayList();
        os4 os4Var = new os4();
        ps4$d ps4_d = ps4$d.JPEG_R;
        ps4$b ps4_b = ps4$b.MAXIMUM;
        os4Var.a(ps4.c(ps4_d, ps4_b));
        arrayList.add(os4Var);
        os4 os4Var2 = new os4();
        os4Var2.a(ps4.c(ps4$d.PRIV, ps4$b.PREVIEW));
        os4Var2.a(ps4.c(ps4_d, ps4_b));
        arrayList.add(os4Var2);
        return arrayList;
    }

    public static List p() {
        ArrayList arrayList = new ArrayList();
        os4 os4Var = new os4();
        ps4$d ps4_d = ps4$d.YUV;
        ps4$b ps4_b = ps4$b.ULTRA_MAXIMUM;
        os4Var.a(ps4.c(ps4_d, ps4_b));
        ps4$d ps4_d2 = ps4$d.PRIV;
        ps4$b ps4_b2 = ps4$b.PREVIEW;
        os4Var.a(ps4.c(ps4_d2, ps4_b2));
        ps4$b ps4_b3 = ps4$b.RECORD;
        os4Var.a(ps4.c(ps4_d2, ps4_b3));
        arrayList.add(os4Var);
        os4 os4Var2 = new os4();
        ps4$d ps4_d3 = ps4$d.JPEG;
        os4Var2.a(ps4.c(ps4_d3, ps4_b));
        os4Var2.a(ps4.c(ps4_d2, ps4_b2));
        os4Var2.a(ps4.c(ps4_d2, ps4_b3));
        arrayList.add(os4Var2);
        os4 os4Var3 = new os4();
        ps4$d ps4_d4 = ps4$d.RAW;
        os4Var3.a(ps4.c(ps4_d4, ps4_b));
        os4Var3.a(ps4.c(ps4_d2, ps4_b2));
        os4Var3.a(ps4.c(ps4_d2, ps4_b3));
        arrayList.add(os4Var3);
        os4 os4Var4 = new os4();
        os4Var4.a(ps4.c(ps4_d, ps4_b));
        os4Var4.a(ps4.c(ps4_d2, ps4_b2));
        ps4$b ps4_b4 = ps4$b.MAXIMUM;
        os4Var4.a(ps4.c(ps4_d3, ps4_b4));
        arrayList.add(os4Var4);
        os4 os4Var5 = new os4();
        os4Var5.a(ps4.c(ps4_d3, ps4_b));
        os4Var5.a(ps4.c(ps4_d2, ps4_b2));
        os4Var5.a(ps4.c(ps4_d3, ps4_b4));
        arrayList.add(os4Var5);
        os4 os4Var6 = new os4();
        os4Var6.a(ps4.c(ps4_d4, ps4_b));
        os4Var6.a(ps4.c(ps4_d2, ps4_b2));
        os4Var6.a(ps4.c(ps4_d3, ps4_b4));
        arrayList.add(os4Var6);
        os4 os4Var7 = new os4();
        os4Var7.a(ps4.c(ps4_d, ps4_b));
        os4Var7.a(ps4.c(ps4_d2, ps4_b2));
        os4Var7.a(ps4.c(ps4_d, ps4_b4));
        arrayList.add(os4Var7);
        os4 os4Var8 = new os4();
        os4Var8.a(ps4.c(ps4_d3, ps4_b));
        os4Var8.a(ps4.c(ps4_d2, ps4_b2));
        os4Var8.a(ps4.c(ps4_d, ps4_b4));
        arrayList.add(os4Var8);
        os4 os4Var9 = new os4();
        os4Var9.a(ps4.c(ps4_d4, ps4_b));
        os4Var9.a(ps4.c(ps4_d2, ps4_b2));
        os4Var9.a(ps4.c(ps4_d, ps4_b4));
        arrayList.add(os4Var9);
        os4 os4Var10 = new os4();
        os4Var10.a(ps4.c(ps4_d, ps4_b));
        os4Var10.a(ps4.c(ps4_d2, ps4_b2));
        os4Var10.a(ps4.c(ps4_d4, ps4_b4));
        arrayList.add(os4Var10);
        os4 os4Var11 = new os4();
        os4Var11.a(ps4.c(ps4_d3, ps4_b));
        os4Var11.a(ps4.c(ps4_d2, ps4_b2));
        os4Var11.a(ps4.c(ps4_d4, ps4_b4));
        arrayList.add(os4Var11);
        os4 os4Var12 = new os4();
        os4Var12.a(ps4.c(ps4_d4, ps4_b));
        os4Var12.a(ps4.c(ps4_d2, ps4_b2));
        os4Var12.a(ps4.c(ps4_d4, ps4_b4));
        arrayList.add(os4Var12);
        return arrayList;
    }
}
