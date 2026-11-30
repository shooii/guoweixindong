package android.support.v4.media.session;

import android.content.Context;
import android.os.Bundle;
import defpackage.e95;
import defpackage.yu2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MediaSessionCompat$MediaSessionImplApi28 extends MediaSessionCompat$MediaSessionImplApi22 {
    public MediaSessionCompat$MediaSessionImplApi28(Context context, String str, e95 e95Var, Bundle bundle) {
        super(context, str, e95Var, bundle);
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImplApi21, android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public final yu2 getCurrentControllerInfo() {
        return new yu2(this.mSessionFwk.getCurrentControllerInfo());
    }

    public MediaSessionCompat$MediaSessionImplApi28(Object obj) {
        super(obj);
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImplApi21, android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void setCurrentControllerInfo(yu2 yu2Var) {
    }
}
