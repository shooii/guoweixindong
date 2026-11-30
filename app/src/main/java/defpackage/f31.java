package defpackage;

import net.bitdynamic.bitdynamicapp.DownloadService;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class f31 implements Runnable {
    public final /* synthetic */ DownloadService a;

    public /* synthetic */ f31(DownloadService downloadService) {
        this.a = downloadService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DownloadService.d(this.a);
    }
}
