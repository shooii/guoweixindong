package defpackage;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class hm0$a extends ContentObserver {
    public final /* synthetic */ hm0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hm0$a(hm0 hm0Var) {
        super(new Handler());
        this.a = hm0Var;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        return true;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        this.a.h();
    }
}
