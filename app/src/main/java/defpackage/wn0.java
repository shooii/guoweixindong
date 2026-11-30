package defpackage;

import android.content.Context;
import android.content.Intent;
import java.io.File;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class wn0 {
    public final ds4$c a;
    public final Context b;
    public final String c;
    public final v84$c d;
    public final List e;
    public final List f;
    public final List g;
    public final boolean h;
    public final v84$b i;
    public final Executor j;
    public final Executor k;
    public final boolean l;
    public final Intent m;
    public final boolean n;
    public final boolean o;
    public final Set p;
    public final String q;
    public final File r;
    public final Callable s;

    public wn0(Context context, String str, ds4$c ds4_c, v84$c v84_c, List list, boolean z, v84$b v84_b, Executor executor, Executor executor2, Intent intent, boolean z2, boolean z3, Set set, String str2, File file, Callable callable, v84$d v84_d, List list2, List list3) {
        this.a = ds4_c;
        this.b = context;
        this.c = str;
        this.d = v84_c;
        this.e = list;
        this.h = z;
        this.i = v84_b;
        this.j = executor;
        this.k = executor2;
        this.m = intent;
        this.l = intent != null;
        this.n = z2;
        this.o = z3;
        this.p = set;
        this.q = str2;
        this.r = file;
        this.s = callable;
        this.f = list2 == null ? Collections.EMPTY_LIST : list2;
        this.g = list3 == null ? Collections.EMPTY_LIST : list3;
    }

    public boolean a(int i, int i2) {
        Set set;
        return (i <= i2 || !this.o) && this.n && ((set = this.p) == null || !set.contains(Integer.valueOf(i)));
    }
}
