package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import net.bitdynamic.bitdynamicapp.DownloadService$b;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class MoreTranslateActivity$a implements ServiceConnection {
    public final /* synthetic */ MoreTranslateActivity a;

    public MoreTranslateActivity$a(MoreTranslateActivity moreTranslateActivity) {
        this.a = moreTranslateActivity;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        MoreTranslateActivity.d1(this.a, ((DownloadService$b) iBinder).a());
        MoreTranslateActivity.b1(this.a).v(this.a);
        MoreTranslateActivity.c1(this.a, true);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        MoreTranslateActivity.d1(this.a, null);
        MoreTranslateActivity.c1(this.a, false);
    }
}
