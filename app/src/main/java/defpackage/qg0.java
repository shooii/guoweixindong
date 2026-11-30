package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class qg0 {
    public final Set a;
    public final Set b;
    public final int c;
    public final int d;
    public final jh0 e;
    public final Set f;

    public qg0(Set set, Set set2, int i, int i2, jh0 jh0Var, Set set3) {
        this.a = Collections.unmodifiableSet(set);
        this.b = Collections.unmodifiableSet(set2);
        this.c = i;
        this.d = i2;
        this.e = jh0Var;
        this.f = Collections.unmodifiableSet(set3);
    }

    public static qg0$b a(Class cls) {
        return new qg0$b(cls, new Class[0], null);
    }

    public static qg0$b b(Class cls, Class... clsArr) {
        return new qg0$b(cls, clsArr, null);
    }

    public static qg0$b g(Class cls) {
        return qg0$b.a(a(cls));
    }

    public static qg0 l(Object obj, Class cls, Class... clsArr) {
        return b(cls, clsArr).d(pg0.b(obj)).c();
    }

    public Set c() {
        return this.b;
    }

    public jh0 d() {
        return this.e;
    }

    public Set e() {
        return this.a;
    }

    public Set f() {
        return this.f;
    }

    public boolean h() {
        return this.c == 1;
    }

    public boolean i() {
        return this.c == 2;
    }

    public boolean j() {
        return this.d == 0;
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.a.toArray()) + ">{" + this.c + ", type=" + this.d + ", deps=" + Arrays.toString(this.b.toArray()) + "}";
    }

    public /* synthetic */ qg0(Set set, Set set2, int i, int i2, jh0 jh0Var, Set set3, qg0$a qg0_a) {
        this(set, set2, i, i2, jh0Var, set3);
    }

    public static /* synthetic */ Object k(Object obj, eh0 eh0Var) {
        return obj;
    }
}
