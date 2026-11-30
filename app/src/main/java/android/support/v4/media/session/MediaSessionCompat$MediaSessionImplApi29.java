package android.support.v4.media.session;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;
import defpackage.e95;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MediaSessionCompat$MediaSessionImplApi29 extends MediaSessionCompat$MediaSessionImplApi28 {
    public MediaSessionCompat$MediaSessionImplApi29(Object obj) {
        super(obj);
        this.mSessionInfo = ((MediaSession) obj).getController().getSessionInfo();
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImplApi21
    public MediaSession createFwkMediaSession(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str, bundle);
    }

    public MediaSessionCompat$MediaSessionImplApi29(Context context, String str, e95 e95Var, Bundle bundle) {
        super(context, str, e95Var, bundle);
    }
}
