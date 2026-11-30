package defpackage;

import net.bitdynamic.bitdynamicapp.DownloadService;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class j31 implements Runnable {
    public final /* synthetic */ DownloadService a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;

    public /* synthetic */ j31(DownloadService downloadService, int i, String str) {
        this.a = downloadService;
        this.b = i;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DownloadService.e(this.a, this.b, this.c);
    }
}
