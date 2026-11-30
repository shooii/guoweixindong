package defpackage;

import android.view.View;
import android.view.View$OnClickListener;
import java.util.concurrent.ExecutionException;
import net.bitdynamic.bitdynamicapp.view.DeviceNoFoundActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class q01 implements View$OnClickListener {
    public final /* synthetic */ DeviceNoFoundActivity a;

    public /* synthetic */ q01(DeviceNoFoundActivity deviceNoFoundActivity) {
        this.a = deviceNoFoundActivity;
    }

    @Override // android.view.View$OnClickListener
    public final void onClick(View view) throws ExecutionException, InterruptedException {
        DeviceNoFoundActivity.J0(this.a, view);
    }
}
