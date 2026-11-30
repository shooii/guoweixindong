package defpackage;

import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class is0 implements wq2 {
    @Override // defpackage.wq2
    public yv3 a(l91 l91Var) {
        return new kz1(l91Var, Looper.getMainLooper(), 10);
    }

    @Override // defpackage.wq2
    public boolean b() {
        return Looper.getMainLooper() == Looper.myLooper();
    }
}
