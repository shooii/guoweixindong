package defpackage;

import java.nio.FloatBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class az3$a {
    public final int a;
    public final FloatBuffer b;
    public final FloatBuffer c;
    public final int d;

    public az3$a(yy3$b yy3_b) {
        this.a = yy3_b.a();
        this.b = xx1.e(yy3_b.c);
        this.c = xx1.e(yy3_b.d);
        int i = yy3_b.b;
        if (i == 1) {
            this.d = 5;
        } else if (i != 2) {
            this.d = 4;
        } else {
            this.d = 6;
        }
    }

    public static /* synthetic */ FloatBuffer a(az3$a az3_a) {
        return az3_a.b;
    }

    public static /* synthetic */ FloatBuffer b(az3$a az3_a) {
        return az3_a.c;
    }

    public static /* synthetic */ int c(az3$a az3_a) {
        return az3_a.d;
    }

    public static /* synthetic */ int d(az3$a az3_a) {
        return az3_a.a;
    }
}
