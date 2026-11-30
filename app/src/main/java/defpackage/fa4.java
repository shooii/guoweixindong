package defpackage;

import java.io.File;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class fa4 implements ds4$c {
    public final String a;
    public final File b;
    public final Callable c;
    public final ds4$c d;

    public fa4(String str, File file, Callable callable, ds4$c ds4_c) {
        this.a = str;
        this.b = file;
        this.c = callable;
        this.d = ds4_c;
    }

    @Override // defpackage.ds4$c
    public ds4 a(ds4$b ds4_b) {
        return new ea4(ds4_b.a, this.a, this.b, this.c, ds4_b.c.a, this.d.a(ds4_b));
    }
}
