package defpackage;

import android.net.Uri;
import com.alibaba.fastjson.parser.JSONToken;
import com.google.common.collect.p;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class mt0 implements sd1 {
    public static final int[] t = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final mt0$a u = new mt0$a(new kt0());
    public static final mt0$a v = new mt0$a(new lt0());
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int l;
    public p m;
    public int q;
    public int r;
    public int s;
    public int k = 1;
    public int n = 112800;
    public eq4$a p = new su0();
    public boolean o = true;

    public static /* synthetic */ Constructor d() {
        return g();
    }

    public static /* synthetic */ Constructor e() {
        return h();
    }

    public static Constructor g() {
        if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
            return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(nd1.class).getConstructor(Integer.TYPE);
        }
        return null;
    }

    public static Constructor h() {
        return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(nd1.class).getConstructor(null);
    }

    @Override // defpackage.sd1
    public synchronized nd1[] a(Uri uri, Map map) {
        ArrayList arrayList;
        try {
            int[] iArr = t;
            arrayList = new ArrayList(iArr.length);
            int iB = lp1.b(map);
            if (iB != -1) {
                f(iB, arrayList);
            }
            int iC = lp1.c(uri);
            if (iC != -1 && iC != iB) {
                f(iC, arrayList);
            }
            for (int i : iArr) {
                if (i != iB && i != iC) {
                    f(i, arrayList);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return (nd1[]) arrayList.toArray(new nd1[0]);
    }

    @Override // defpackage.sd1
    public synchronized nd1[] c() {
        return a(Uri.EMPTY, new HashMap());
    }

    public final void f(int i, List list) {
        switch (i) {
            case 0:
                list.add(new p1());
                break;
            case 1:
                list.add(new t1());
                break;
            case 2:
                list.add(new r3(((this.d | (this.b ? 1 : 0)) == true ? 1 : 0) | (this.c ? 2 : 0)));
                break;
            case 3:
                list.add(new g9(this.e | (this.b ? 1 : 0) | (this.c ? 2 : 0)));
                break;
            case 4:
                nd1 nd1VarA = u.a(Integer.valueOf(this.f));
                if (nd1VarA == null) {
                    list.add(new gq1(this.f));
                } else {
                    list.add(nd1VarA);
                }
                break;
            case 5:
                list.add(new vq1());
                break;
            case 6:
                list.add(new ct2(this.p, this.g | (this.o ? 0 : 2)));
                break;
            case 7:
                list.add(new c23(this.j | (this.b ? 1 : 0) | (this.c ? 2 : 0)));
                break;
            case 8:
                list.add(new nu1(this.p, this.i | nu1.k(this.q) | (this.o ? 0 : 32)));
                list.add(new l23(this.p, this.h | l23.q(this.q) | (this.o ? 0 : 16)));
                break;
            case 9:
                list.add(new wk3());
                break;
            case 10:
                list.add(new mz3());
                break;
            case 11:
                if (this.m == null) {
                    this.m = p.of();
                }
                list.add(new h45(this.k, !this.o ? 1 : 0, this.p, new pz4(0L), new nw0(this.l, this.m), this.n));
                break;
            case 12:
                list.add(new nf5());
                break;
            case 14:
                list.add(new eh2(this.r));
                break;
            case 15:
                nd1 nd1VarA2 = v.a(new Object[0]);
                if (nd1VarA2 != null) {
                    list.add(nd1VarA2);
                }
                break;
            case 16:
                list.add(new gl(!this.o ? 1 : 0, this.p));
                break;
            case 17:
                list.add(new lv3());
                break;
            case 18:
                list.add(new fg5());
                break;
            case 19:
                list.add(new nt());
                break;
            case 20:
                list.add(new zz1(this.s));
                break;
            case JSONToken.SET /* 21 */:
                list.add(new jl());
                break;
        }
    }
}
