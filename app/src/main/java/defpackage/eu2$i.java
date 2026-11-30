package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class eu2$i {
    public static final eu2$i d = new eu2$i$a().d();
    public static final String e = f85.A0(0);
    public static final String f = f85.A0(1);
    public static final String g = f85.A0(2);
    public final Uri a;
    public final String b;
    public final Bundle c;

    public eu2$i(eu2$i$a eu2_i_a) {
        this.a = eu2$i$a.a(eu2_i_a);
        this.b = eu2$i$a.b(eu2_i_a);
        this.c = eu2$i$a.c(eu2_i_a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eu2$i)) {
            return false;
        }
        eu2$i eu2_i = (eu2$i) obj;
        if (Objects.equals(this.a, eu2_i.a) && Objects.equals(this.b, eu2_i.b)) {
            if ((this.c == null) == (eu2_i.c == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        Uri uri = this.a;
        int iHashCode = (uri == null ? 0 : uri.hashCode()) * 31;
        String str = this.b;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.c != null ? 1 : 0);
    }

    public /* synthetic */ eu2$i(eu2$i$a eu2_i_a, eu2$a eu2_a) {
        this(eu2_i_a);
    }
}
