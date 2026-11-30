package defpackage;

import android.content.res.Configuration;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class a33 {
    public final boolean a;
    public Configuration b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a33(boolean z, Configuration configuration) {
        this(z);
        configuration.getClass();
        this.b = configuration;
    }

    public final boolean a() {
        return this.a;
    }

    public a33(boolean z) {
        this.a = z;
    }
}
