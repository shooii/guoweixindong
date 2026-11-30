package defpackage;

import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class va extends Exception {

    @Deprecated
    protected final Status mStatus;

    public va(Status status) {
        super(status.c() + ": " + (status.d() != null ? status.d() : ""));
        this.mStatus = status;
    }

    public Status getStatus() {
        return this.mStatus;
    }

    public int getStatusCode() {
        return this.mStatus.c();
    }

    @Deprecated
    public String getStatusMessage() {
        return this.mStatus.d();
    }
}
