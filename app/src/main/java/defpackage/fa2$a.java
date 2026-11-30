package defpackage;

import android.content.Intent;
import android.content.IntentSender;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fa2$a {
    public final IntentSender a;
    public Intent b;
    public int c;
    public int d;

    public fa2$a(IntentSender intentSender) {
        intentSender.getClass();
        this.a = intentSender;
    }

    public final fa2 a() {
        return new fa2(this.a, this.b, this.c, this.d);
    }

    public final fa2$a b(Intent intent) {
        this.b = intent;
        return this;
    }

    public final fa2$a c(int i, int i2) {
        this.d = i;
        this.c = i2;
        return this;
    }
}
