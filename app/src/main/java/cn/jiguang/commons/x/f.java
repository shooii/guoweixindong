package cn.jiguang.commons.x;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class f extends IOException {
    private final long a;
    private final long c;

    public f(long j, long j2) {
        super("Response body exceeds maximum allowed size (" + ((j2 / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) + "MB). Actual: " + j + " bytes");
        this.a = j;
        this.c = j2;
    }
}
