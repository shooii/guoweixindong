package android.support.v4.media.session;

import android.content.Context;
import android.os.Bundle;
import defpackage.e95;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MediaSessionCompat$MediaSessionImplApi22 extends MediaSessionCompat$MediaSessionImplApi21 {
    public MediaSessionCompat$MediaSessionImplApi22(Context context, String str, e95 e95Var, Bundle bundle) {
        super(context, str, e95Var, bundle);
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImplApi21, android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void setRatingType(int i) {
        this.mSessionFwk.setRatingType(i);
    }

    public MediaSessionCompat$MediaSessionImplApi22(Object obj) {
        super(obj);
    }
}
