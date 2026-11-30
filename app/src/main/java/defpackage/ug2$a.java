package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ug2$a implements wl3 {
    public final /* synthetic */ ug2 a;

    public ug2$a(ug2 ug2Var) {
        this.a = ug2Var;
    }

    public void b(byte[] bArr) {
        synchronized (ug2.b(this.a)) {
            ug2.b(this.a).offer(bArr);
        }
        ug2.d(this.a);
    }

    public void onError(int i, String str) {
        Log.w("AABB", "opus编码失败 -> onError : " + i + ", " + str);
    }

    public void onStart() {
    }

    public void a(String str) {
    }
}
