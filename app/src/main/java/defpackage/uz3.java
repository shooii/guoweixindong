package defpackage;

import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class uz3 {
    public final boolean a;
    public final Set b;
    public final Set c;

    public uz3(boolean z, Set set, Set set2) {
        this.a = z;
        this.b = set == null ? Collections.EMPTY_SET : new HashSet(set);
        this.c = set2 == null ? Collections.EMPTY_SET : new HashSet(set2);
    }

    public static uz3 b() {
        return new uz3$b().d(true).a();
    }

    public boolean a(Class cls, boolean z) {
        if (this.b.contains(cls)) {
            return true;
        }
        return !this.c.contains(cls) && this.a && z;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof uz3)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        uz3 uz3Var = (uz3) obj;
        return this.a == uz3Var.a && Objects.equals(this.b, uz3Var.b) && Objects.equals(this.c, uz3Var.c);
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.a), this.b, this.c);
    }

    public String toString() {
        return "QuirkSettings{enabledWhenDeviceHasQuirk=" + this.a + ", forceEnabledQuirks=" + this.b + ", forceDisabledQuirks=" + this.c + '}';
    }

    public /* synthetic */ uz3(boolean z, Set set, Set set2, uz3$a uz3_a) {
        this(z, set, set2);
    }
}
