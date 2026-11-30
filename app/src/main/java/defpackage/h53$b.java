package defpackage;

import android.app.Notification$BigTextStyle;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h53$b extends h53$e {
    public CharSequence e;

    @Override // defpackage.h53$e
    public void a(Bundle bundle) {
        super.a(bundle);
    }

    @Override // defpackage.h53$e
    public void b(g53 g53Var) {
        Notification$BigTextStyle notification$BigTextStyleBigText = new Notification$BigTextStyle(g53Var.a()).setBigContentTitle(this.b).bigText(this.e);
        if (this.d) {
            notification$BigTextStyleBigText.setSummaryText(this.c);
        }
    }

    @Override // defpackage.h53$e
    public String c() {
        return "androidx.core.app.NotificationCompat$BigTextStyle";
    }

    public h53$b h(CharSequence charSequence) {
        this.e = h53$d.d(charSequence);
        return this;
    }
}
