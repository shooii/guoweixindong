package defpackage;

import android.hardware.camera2.params.InputConfiguration;
import android.util.Range;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class mf4 {
    public static final List j = Arrays.asList(1, 5, 3);
    public final List a;
    public final mf4$f b;
    public final List c;
    public final List d;
    public final List e;
    public final mf4$d f;
    public final o70 g;
    public final int h;
    public InputConfiguration i;

    public mf4(List list, List list2, List list3, List list4, o70 o70Var, mf4$d mf4_d, InputConfiguration inputConfiguration, int i, mf4$f mf4_f) {
        this.a = list;
        this.c = Collections.unmodifiableList(list2);
        this.d = Collections.unmodifiableList(list3);
        this.e = Collections.unmodifiableList(list4);
        this.f = mf4_d;
        this.g = o70Var;
        this.i = inputConfiguration;
        this.h = i;
        this.b = mf4_f;
    }

    public static /* synthetic */ mf4$f a(mf4 mf4Var) {
        return mf4Var.b;
    }

    public static mf4 b() {
        return new mf4(new ArrayList(), new ArrayList(0), new ArrayList(0), new ArrayList(0), new o70$a().h(), null, null, 0, null);
    }

    public static int f(int i, int i2) {
        List list = j;
        return list.indexOf(Integer.valueOf(i)) >= list.indexOf(Integer.valueOf(i2)) ? i : i2;
    }

    public List c() {
        return this.c;
    }

    public mf4$d d() {
        return this.f;
    }

    public Range e() {
        return this.g.e();
    }

    public bi0 g() {
        return this.g.g();
    }

    public InputConfiguration h() {
        return this.i;
    }

    public List i() {
        return this.a;
    }

    public List j() {
        return this.g.c();
    }

    public o70 k() {
        return this.g;
    }

    public List l() {
        return this.d;
    }

    public int m() {
        return this.h;
    }

    public List n() {
        return this.e;
    }

    public List o() {
        ArrayList arrayList = new ArrayList();
        for (mf4$f mf4_f : this.a) {
            arrayList.add(mf4_f.f());
            Iterator it = mf4_f.e().iterator();
            while (it.hasNext()) {
                arrayList.add((zw0) it.next());
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public int p() {
        return this.g.k();
    }
}
