package defpackage;

import com.google.common.collect.p;
import com.google.common.collect.p$a;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class wx2 {
    public final wx2$a[] a;
    public final long b;

    public wx2(List list) {
        this((wx2$a[]) list.toArray(new wx2$a[0]));
    }

    public wx2 a(wx2$a... wx2_aArr) {
        return wx2_aArr.length == 0 ? this : new wx2(this.b, (wx2$a[]) f85.S0(this.a, wx2_aArr));
    }

    public wx2 b(wx2 wx2Var) {
        return wx2Var == null ? this : a(wx2Var.a);
    }

    public wx2 c(long j) {
        return this.b == j ? this : new wx2(j, this.a);
    }

    public final wx2$a d(wx2$a wx2_a, Class cls, jw3 jw3Var) {
        if (!cls.isAssignableFrom(wx2_a.getClass())) {
            return null;
        }
        wx2$a wx2_a2 = (wx2$a) cls.cast(wx2_a);
        if (jw3Var.apply(wx2_a2)) {
            return wx2_a2;
        }
        return null;
    }

    public wx2$a e(int i) {
        return this.a[i];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && wx2.class == obj.getClass()) {
            wx2 wx2Var = (wx2) obj;
            if (Arrays.equals(this.a, wx2Var.a) && this.b == wx2Var.b) {
                return true;
            }
        }
        return false;
    }

    public p f(Class cls) {
        p$a p_aBuilder = p.builder();
        for (wx2$a wx2_a : this.a) {
            if (cls.isAssignableFrom(wx2_a.getClass())) {
                p_aBuilder.j((wx2$a) cls.cast(wx2_a));
            }
        }
        return p_aBuilder.n();
    }

    public wx2$a g(Class cls) {
        return h(cls, kw3.b());
    }

    public wx2$a h(Class cls, jw3 jw3Var) {
        for (wx2$a wx2_a : this.a) {
            wx2$a wx2_aD = d(wx2_a, cls, jw3Var);
            if (wx2_aD != null) {
                return wx2_aD;
            }
        }
        return null;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.a) * 31) + jp2.c(this.b);
    }

    public p i(Class cls, jw3 jw3Var) {
        p$a p_aBuilder = p.builder();
        for (wx2$a wx2_a : this.a) {
            wx2$a wx2_aD = d(wx2_a, cls, jw3Var);
            if (wx2_aD != null) {
                p_aBuilder.j(wx2_aD);
            }
        }
        return p_aBuilder.n();
    }

    public int j() {
        return this.a.length;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.a));
        if (this.b == -9223372036854775807L) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + this.b;
        }
        sb.append(str);
        return sb.toString();
    }

    public wx2(long j, wx2$a... wx2_aArr) {
        this.b = j;
        this.a = wx2_aArr;
    }

    public wx2(wx2$a... wx2_aArr) {
        this(-9223372036854775807L, wx2_aArr);
    }

    public wx2(long j, List list) {
        this(j, (wx2$a[]) list.toArray(new wx2$a[0]));
    }
}
