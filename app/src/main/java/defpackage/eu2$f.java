package defpackage;

import android.net.Uri;
import com.google.common.collect.p;
import com.google.common.collect.r;
import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class eu2$f {
    public static final String l = f85.A0(0);
    public static final String m = f85.A0(1);
    public static final String n = f85.A0(2);
    public static final String o = f85.A0(3);
    public static final String p = f85.A0(4);
    public static final String q = f85.A0(5);
    public static final String r = f85.A0(6);
    public static final String s = f85.A0(7);
    public final UUID a;
    public final UUID b;
    public final Uri c;
    public final r d;
    public final r e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final p i;
    public final p j;
    public final byte[] k;

    public eu2$f(eu2$f$a eu2_f_a) {
        fw3.s((eu2$f$a.g(eu2_f_a) && eu2$f$a.e(eu2_f_a) == null) ? false : true);
        UUID uuid = (UUID) fw3.n(eu2$f$a.f(eu2_f_a));
        this.a = uuid;
        this.b = uuid;
        this.c = eu2$f$a.e(eu2_f_a);
        this.d = eu2$f$a.h(eu2_f_a);
        this.e = eu2$f$a.h(eu2_f_a);
        this.f = eu2$f$a.a(eu2_f_a);
        this.h = eu2$f$a.g(eu2_f_a);
        this.g = eu2$f$a.b(eu2_f_a);
        this.i = eu2$f$a.c(eu2_f_a);
        this.j = eu2$f$a.c(eu2_f_a);
        this.k = eu2$f$a.d(eu2_f_a) != null ? Arrays.copyOf(eu2$f$a.d(eu2_f_a), eu2$f$a.d(eu2_f_a).length) : null;
    }

    public byte[] a() {
        byte[] bArr = this.k;
        if (bArr != null) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eu2$f)) {
            return false;
        }
        eu2$f eu2_f = (eu2$f) obj;
        return this.a.equals(eu2_f.a) && Objects.equals(this.c, eu2_f.c) && Objects.equals(this.e, eu2_f.e) && this.f == eu2_f.f && this.h == eu2_f.h && this.g == eu2_f.g && this.j.equals(eu2_f.j) && Arrays.equals(this.k, eu2_f.k);
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Uri uri = this.c;
        return ((((((((((((iHashCode + (uri != null ? uri.hashCode() : 0)) * 31) + this.e.hashCode()) * 31) + (this.f ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + this.j.hashCode()) * 31) + Arrays.hashCode(this.k);
    }

    public /* synthetic */ eu2$f(eu2$f$a eu2_f_a, eu2$a eu2_a) {
        this(eu2_f_a);
    }
}
