package defpackage;

import android.content.Context;
import android.content.Intent;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class v84$a {
    public final Class a;
    public final String b;
    public final Context c;
    public ArrayList d;
    public List e;
    public List f;
    public Executor g;
    public Executor h;
    public ds4$c i;
    public boolean j;
    public Intent l;
    public boolean n;
    public TimeUnit p;
    public Set r;
    public Set s;
    public String t;
    public File u;
    public Callable v;
    public long o = -1;
    public v84$b k = v84$b.AUTOMATIC;
    public boolean m = true;
    public final v84$c q = new v84$c();

    public v84$a(Context context, Class cls, String str) {
        this.c = context;
        this.a = cls;
        this.b = str;
    }

    public v84$a a(tz2... tz2VarArr) {
        if (this.s == null) {
            this.s = new HashSet();
        }
        for (tz2 tz2Var : tz2VarArr) {
            this.s.add(Integer.valueOf(tz2Var.a));
            this.s.add(Integer.valueOf(tz2Var.b));
        }
        this.q.b(tz2VarArr);
        return this;
    }

    public v84$a b() {
        this.j = true;
        return this;
    }

    public v84 c() {
        Executor executor;
        ds4$c fa4Var;
        if (this.c == null) {
            xm5.a("Cannot provide null context for the database.");
            return null;
        }
        if (this.a == null) {
            xm5.a("Must provide an abstract class that extends RoomDatabase");
            return null;
        }
        Executor executor2 = this.g;
        if (executor2 == null && this.h == null) {
            Executor executorG = gd.g();
            this.h = executorG;
            this.g = executorG;
        } else if (executor2 != null && this.h == null) {
            this.h = executor2;
        } else if (executor2 == null && (executor = this.h) != null) {
            this.g = executor;
        }
        Set<Integer> set = this.s;
        if (set != null && this.r != null) {
            for (Integer num : set) {
                if (this.r.contains(num)) {
                    b.a("Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: ", num);
                    return null;
                }
            }
        }
        ds4$c niVar = this.i;
        if (niVar == null) {
            niVar = new yu1();
        }
        long j = this.o;
        if (j > 0) {
            if (this.b == null) {
                xm5.a("Cannot create auto-closing database for an in-memory database.");
                return null;
            }
            niVar = new ni(niVar, new ci(j, this.p, this.h));
        }
        String str = this.t;
        if (str == null && this.u == null && this.v == null) {
            fa4Var = niVar;
        } else {
            if (this.b == null) {
                xm5.a("Cannot create from asset or file for an in-memory database.");
                return null;
            }
            int i = str == null ? 0 : 1;
            File file = this.u;
            int i2 = i + (file == null ? 0 : 1);
            Callable callable = this.v;
            if (i2 + (callable != null ? 1 : 0) != 1) {
                xm5.a("More than one of createFromAsset(), createFromInputStream(), and createFromFile() were called on this Builder, but the database can only be created using one of the three configurations.");
                return null;
            }
            fa4Var = new fa4(str, file, callable, niVar);
        }
        Context context = this.c;
        wn0 wn0Var = new wn0(context, this.b, fa4Var, this.q, this.d, this.j, this.k.resolve(context), this.g, this.h, this.l, this.m, this.n, this.r, this.t, this.u, this.v, null, this.e, this.f);
        v84 v84Var = (v84) r84.b(this.a, "_Impl");
        v84Var.init(wn0Var);
        return v84Var;
    }
}
