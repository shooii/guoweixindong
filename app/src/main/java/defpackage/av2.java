package defpackage;

import android.media.session.MediaSessionManager$RemoteUserInfo;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class av2 extends bv2 {
    public final MediaSessionManager$RemoteUserInfo d;

    public av2(MediaSessionManager$RemoteUserInfo mediaSessionManager$RemoteUserInfo) {
        super(mediaSessionManager$RemoteUserInfo.getPackageName(), mediaSessionManager$RemoteUserInfo.getPid(), mediaSessionManager$RemoteUserInfo.getUid());
        this.d = mediaSessionManager$RemoteUserInfo;
    }

    public static String a(MediaSessionManager$RemoteUserInfo mediaSessionManager$RemoteUserInfo) {
        return mediaSessionManager$RemoteUserInfo.getPackageName();
    }

    public av2(String str, int i, int i2) {
        super(str, i, i2);
        this.d = new MediaSessionManager$RemoteUserInfo(str, i, i2);
    }
}
