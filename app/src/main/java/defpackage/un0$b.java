package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class un0$b {
    public Uri a;
    public long b;
    public int c;
    public byte[] d;
    public Map e;
    public long f;
    public long g;
    public String h;
    public int i;
    public Object j;

    public un0$b(un0 un0Var) {
        this.a = un0Var.a;
        this.b = un0Var.b;
        this.c = un0Var.c;
        this.d = un0Var.d;
        this.e = un0Var.e;
        this.f = un0Var.g;
        this.g = un0Var.h;
        this.h = un0Var.i;
        this.i = un0Var.j;
        this.j = un0Var.k;
    }

    public un0 a() {
        fw3.o(this.a, "The uri must be set.");
        return new un0(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, null);
    }

    public un0$b b(int i) {
        this.i = i;
        return this;
    }

    public un0$b c(byte[] bArr) {
        this.d = bArr;
        return this;
    }

    public un0$b d(int i) {
        this.c = i;
        return this;
    }

    public un0$b e(Map map) {
        this.e = map;
        return this;
    }

    public un0$b f(String str) {
        this.h = str;
        return this;
    }

    public un0$b g(long j) {
        this.g = j;
        return this;
    }

    public un0$b h(long j) {
        this.f = j;
        return this;
    }

    public un0$b i(Uri uri) {
        this.a = uri;
        return this;
    }

    public un0$b j(String str) {
        this.a = Uri.parse(str);
        return this;
    }

    public un0$b k(long j) {
        this.b = j;
        return this;
    }

    public un0$b() {
        this.c = 1;
        this.e = Collections.EMPTY_MAP;
        this.g = -1L;
    }

    public /* synthetic */ un0$b(un0 un0Var, un0$a un0_a) {
        this(un0Var);
    }
}
