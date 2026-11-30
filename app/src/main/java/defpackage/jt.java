package defpackage;

import com.bluetrum.devicemanager.cmd.Request;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class jt implements Runnable {
    public final /* synthetic */ kt a;
    public final /* synthetic */ Request b;

    public /* synthetic */ jt(kt ktVar, Request request) {
        this.a = ktVar;
        this.b = request;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kt.c(this.a, this.b);
    }
}
