package androidx.room;

import java.util.Arrays;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class c$c {
    public final String[] a;

    public c$c(String[] strArr) {
        this.a = (String[]) Arrays.copyOf(strArr, strArr.length);
    }

    public boolean a() {
        return false;
    }

    public abstract void b(Set set);
}
