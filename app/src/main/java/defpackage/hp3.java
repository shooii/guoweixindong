package defpackage;

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class hp3 {
    public static final hp3$c f = new hp3$a();
    public final List a;
    public final List b;
    public final SparseBooleanArray d = new SparseBooleanArray();
    public final Map c = new nd();
    public final hp3$e e = a();

    public hp3(List list, List list2) {
        this.a = list;
        this.b = list2;
    }

    public static hp3$b b(Bitmap bitmap) {
        return new hp3$b(bitmap);
    }

    public final hp3$e a() {
        int size = this.a.size();
        int iD = Integer.MIN_VALUE;
        hp3$e hp3_e = null;
        for (int i = 0; i < size; i++) {
            hp3$e hp3_e2 = (hp3$e) this.a.get(i);
            if (hp3_e2.d() > iD) {
                iD = hp3_e2.d();
                hp3_e = hp3_e2;
            }
        }
        return hp3_e;
    }

    public void c() {
        int size = this.b.size();
        for (int i = 0; i < size; i++) {
            ew4 ew4Var = (ew4) this.b.get(i);
            ew4Var.k();
            this.c.put(ew4Var, e(ew4Var));
        }
        this.d.clear();
    }

    public final float d(hp3$e hp3_e, ew4 ew4Var) {
        float[] fArrC = hp3_e.c();
        hp3$e hp3_e2 = this.e;
        int iD = hp3_e2 != null ? hp3_e2.d() : 1;
        float fG = ew4Var.g();
        float f2 = BitmapDescriptorFactory.HUE_RED;
        float fG2 = fG > BitmapDescriptorFactory.HUE_RED ? ew4Var.g() * (1.0f - Math.abs(fArrC[1] - ew4Var.i())) : 0.0f;
        float fA = ew4Var.a() > BitmapDescriptorFactory.HUE_RED ? ew4Var.a() * (1.0f - Math.abs(fArrC[2] - ew4Var.h())) : 0.0f;
        if (ew4Var.f() > BitmapDescriptorFactory.HUE_RED) {
            f2 = ew4Var.f() * (hp3_e.d() / iD);
        }
        return fG2 + fA + f2;
    }

    public final hp3$e e(ew4 ew4Var) {
        hp3$e hp3_eH = h(ew4Var);
        if (hp3_eH != null && ew4Var.j()) {
            this.d.append(hp3_eH.e(), true);
        }
        return hp3_eH;
    }

    public int f(ew4 ew4Var, int i) {
        hp3$e hp3_eI = i(ew4Var);
        return hp3_eI != null ? hp3_eI.e() : i;
    }

    public int g(int i) {
        return f(ew4.j, i);
    }

    public final hp3$e h(ew4 ew4Var) {
        int size = this.a.size();
        float f2 = BitmapDescriptorFactory.HUE_RED;
        hp3$e hp3_e = null;
        for (int i = 0; i < size; i++) {
            hp3$e hp3_e2 = (hp3$e) this.a.get(i);
            if (k(hp3_e2, ew4Var)) {
                float fD = d(hp3_e2, ew4Var);
                if (hp3_e == null || fD > f2) {
                    hp3_e = hp3_e2;
                    f2 = fD;
                }
            }
        }
        return hp3_e;
    }

    public hp3$e i(ew4 ew4Var) {
        return (hp3$e) this.c.get(ew4Var);
    }

    public int j(int i) {
        return f(ew4.f, i);
    }

    public final boolean k(hp3$e hp3_e, ew4 ew4Var) {
        float[] fArrC = hp3_e.c();
        return fArrC[1] >= ew4Var.e() && fArrC[1] <= ew4Var.c() && fArrC[2] >= ew4Var.d() && fArrC[2] <= ew4Var.b() && !this.d.get(hp3_e.e());
    }
}
