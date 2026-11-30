package defpackage;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.IntentSender$SendIntentException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class r64 extends va {
    public r64(Status status) {
        super(status);
    }

    public PendingIntent getResolution() {
        return getStatus().b();
    }

    public void startResolutionForResult(Activity activity, int i) throws IntentSender$SendIntentException {
        getStatus().g(activity, i);
    }
}
