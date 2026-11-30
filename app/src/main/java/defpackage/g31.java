package defpackage;

import net.bitdynamic.bitdynamicapp.DownloadService;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class g31 implements Runnable {
    public final /* synthetic */ DownloadService a;
    public final /* synthetic */ String b;

    public /* synthetic */ g31(DownloadService downloadService, String str) {
        this.a = downloadService;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DownloadService.b(this.a, this.b);
    }
}
