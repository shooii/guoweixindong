package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import defpackage.by1;
import defpackage.by1$b;
import defpackage.ec5;
import defpackage.f35;
import defpackage.f64;
import defpackage.fx1;
import defpackage.l81;
import defpackage.od;
import defpackage.x72;
import defpackage.z44;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c extends ContextWrapper {
    public static final f35 k = new fx1();
    public final od a;
    public final by1$b b;
    public final x72 c;
    public final a$a d;
    public final List e;
    public final Map f;
    public final l81 g;
    public final d h;
    public final int i;
    public f64 j;

    public c(Context context, od odVar, by1$b by1_b, x72 x72Var, a$a a_a, Map map, List list, l81 l81Var, d dVar, int i) {
        super(context.getApplicationContext());
        this.a = odVar;
        this.c = x72Var;
        this.d = a_a;
        this.e = list;
        this.f = map;
        this.g = l81Var;
        this.h = dVar;
        this.i = i;
        this.b = by1.a(by1_b);
    }

    public ec5 a(ImageView imageView, Class cls) {
        return this.c.a(imageView, cls);
    }

    public od b() {
        return this.a;
    }

    public List c() {
        return this.e;
    }

    public synchronized f64 d() {
        f64 f64Var;
        f64Var = this.j;
        if (f64Var == null) {
            f64Var = (f64) this.d.build().M();
            this.j = f64Var;
        }
        return f64Var;
    }

    public f35 e(Class cls) {
        f35 f35Var = (f35) this.f.get(cls);
        if (f35Var == null) {
            for (Map$Entry map$Entry : this.f.entrySet()) {
                if (((Class) map$Entry.getKey()).isAssignableFrom(cls)) {
                    f35Var = (f35) map$Entry.getValue();
                }
            }
        }
        return f35Var == null ? k : f35Var;
    }

    public l81 f() {
        return this.g;
    }

    public d g() {
        return this.h;
    }

    public int h() {
        return this.i;
    }

    public z44 i() {
        return (z44) this.b.get();
    }
}
