package defpackage;

import android.os.Build$VERSION;
import com.google.common.collect.v;
import com.google.common.collect.v$a;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class nf$d {
    public static final nf$d d;
    public final int a;
    public final int b;
    public final v c;

    static {
        d = Build$VERSION.SDK_INT >= 33 ? new nf$d(2, (Set) a(10)) : new nf$d(2, 10);
    }

    public nf$d(int i, Set set) {
        this.a = i;
        v vVarCopyOf = v.copyOf(set);
        this.c = vVarCopyOf;
        e65 it = vVarCopyOf.iterator();
        int iMax = 0;
        while (it.hasNext()) {
            iMax = Math.max(iMax, Integer.bitCount(((Integer) it.next()).intValue()));
        }
        this.b = iMax;
    }

    public static v a(int i) {
        v$a v_a = new v$a();
        for (int i2 = 1; i2 <= i; i2++) {
            v_a.j(Integer.valueOf(f85.L(i2)));
        }
        return v_a.o();
    }

    public int b(int i, gf gfVar) {
        return this.c != null ? this.b : nf$b.b(this.a, i, gfVar);
    }

    public boolean c(int i) {
        if (this.c == null) {
            return i <= this.b;
        }
        int iL = f85.L(i);
        if (iL == 0) {
            return false;
        }
        return this.c.contains(Integer.valueOf(iL));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nf$d)) {
            return false;
        }
        nf$d nf_d = (nf$d) obj;
        return this.a == nf_d.a && this.b == nf_d.b && Objects.equals(this.c, nf_d.c);
    }

    public int hashCode() {
        int i = ((this.a * 31) + this.b) * 31;
        v vVar = this.c;
        return i + (vVar == null ? 0 : vVar.hashCode());
    }

    public String toString() {
        return "AudioProfile[format=" + this.a + ", maxChannelCount=" + this.b + ", channelMasks=" + this.c + "]";
    }

    public nf$d(int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = null;
    }
}
