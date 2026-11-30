package defpackage;

import androidx.profileinstaller.c;
import androidx.profileinstaller.c$c;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class jy3 implements Runnable {
    public final /* synthetic */ c$c a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jy3(c$c c_c, int i, Object obj) {
        this.a = c_c;
        this.b = i;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c.a(this.a, this.b, this.c);
    }
}
