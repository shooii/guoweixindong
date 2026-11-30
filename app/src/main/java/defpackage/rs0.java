package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class rs0 implements li0 {
    public final Context a;
    public final li0$a b;

    public rs0(Context context, li0$a li0_a) {
        this.a = context.getApplicationContext();
        this.b = li0_a;
    }

    public final void h() {
        vi4.a(this.a).d(this.b);
    }

    public final void i() {
        vi4.a(this.a).e(this.b);
    }

    @Override // defpackage.sk2
    public void onStart() {
        h();
    }

    @Override // defpackage.sk2
    public void onStop() {
        i();
    }

    @Override // defpackage.sk2
    public void onDestroy() {
    }
}
