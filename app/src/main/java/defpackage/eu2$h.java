package defpackage;

import android.net.Uri;
import com.google.common.collect.p;
import com.google.common.collect.p$a;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class eu2$h {
    public static final String j = f85.A0(0);
    public static final String k = f85.A0(1);
    public static final String l = f85.A0(2);
    public static final String m = f85.A0(3);
    public static final String n = f85.A0(4);
    public static final String o = f85.A0(5);
    public static final String p = f85.A0(6);
    public static final String q = f85.A0(7);
    public final Uri a;
    public final String b;
    public final eu2$f c;
    public final List d;
    public final String e;
    public final p f;
    public final List g;
    public final Object h;
    public final long i;

    public eu2$h(Uri uri, String str, eu2$f eu2_f, eu2$b eu2_b, List list, String str2, p pVar, Object obj, long j2) {
        this.a = uri;
        this.b = vz2.p(str);
        this.c = eu2_f;
        this.d = list;
        this.e = str2;
        this.f = pVar;
        p$a p_aBuilder = p.builder();
        for (int i = 0; i < pVar.size(); i++) {
            p_aBuilder.j(eu2$k$a.a(((eu2$k) pVar.get(i)).a()));
        }
        this.g = p_aBuilder.n();
        this.h = obj;
        this.i = j2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eu2$h)) {
            return false;
        }
        eu2$h eu2_h = (eu2$h) obj;
        return this.a.equals(eu2_h.a) && Objects.equals(this.b, eu2_h.b) && Objects.equals(this.c, eu2_h.c) && this.d.equals(eu2_h.d) && Objects.equals(this.e, eu2_h.e) && this.f.equals(eu2_h.f) && Objects.equals(this.h, eu2_h.h) && this.i == eu2_h.i;
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        eu2$f eu2_f = this.c;
        int iHashCode3 = (((iHashCode2 + (eu2_f == null ? 0 : eu2_f.hashCode())) * 961) + this.d.hashCode()) * 31;
        String str2 = this.e;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f.hashCode()) * 31;
        Object obj = this.h;
        return (int) ((((long) (iHashCode4 + (obj != null ? obj.hashCode() : 0))) * 31) + this.i);
    }

    public /* synthetic */ eu2$h(Uri uri, String str, eu2$f eu2_f, eu2$b eu2_b, List list, String str2, p pVar, Object obj, long j2, eu2$a eu2_a) {
        this(uri, str, eu2_f, eu2_b, list, str2, pVar, obj, j2);
    }
}
