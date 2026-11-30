package defpackage;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class uz3$b {
    public boolean a = true;
    public Set b;
    public Set c;

    public uz3 a() {
        return new uz3(this.a, this.b, this.c, null);
    }

    public uz3$b b(Set set) {
        this.c = new HashSet(set);
        return this;
    }

    public uz3$b c(Set set) {
        this.b = new HashSet(set);
        return this;
    }

    public uz3$b d(boolean z) {
        this.a = z;
        return this;
    }
}
