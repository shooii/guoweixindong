package defpackage;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class vr1$b {
    public final Uri a;
    public final int b;
    public final int c;
    public final boolean d;
    public final int e;

    public vr1$b(Uri uri, int i, int i2, boolean z, int i3) {
        this.a = (Uri) hw3.g(uri);
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = i3;
    }

    public static vr1$b a(Uri uri, int i, int i2, boolean z, int i3) {
        return new vr1$b(uri, i, i2, z, i3);
    }

    public int b() {
        return this.e;
    }

    public int c() {
        return this.b;
    }

    public Uri d() {
        return this.a;
    }

    public int e() {
        return this.c;
    }

    public boolean f() {
        return this.d;
    }
}
