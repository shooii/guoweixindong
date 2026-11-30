package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class h3$a {
    public final View a;
    public final int b;
    public String c;

    public h3$a(View view, int i) {
        this.a = view;
        this.b = i;
    }

    public h3 a() {
        return new h3(this.a, this.b, this.c);
    }

    public h3$a b(String str) {
        this.c = str;
        return this;
    }
}
