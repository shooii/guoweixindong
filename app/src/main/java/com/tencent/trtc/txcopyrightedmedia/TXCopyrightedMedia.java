package com.tencent.trtc.txcopyrightedmedia;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class TXCopyrightedMedia {
    public static TXCopyrightedMediaImpl impl = new TXCopyrightedMediaImpl();

    public static TXCopyrightedMedia instance() {
        return impl;
    }

    public abstract void cancelPreloadMusic(String str, String str2);

    public abstract void clearMusicCache();

    public abstract void clearMusicCache(String str, String str2);

    public abstract TXCopyrightedMedia$ITXSongScore createSongScore(String str, int i, int i2, String str2, String str3, String str4);

    public abstract void destroy();

    public abstract String genMusicURI(String str, int i, String str2);

    public abstract TXCopyrightedMedia$TXClimaxTimeRange getClimaxSegmentTimeRange(String str, int i, String str2);

    public abstract void init();

    public abstract boolean isMusicPreloaded(String str, String str2);

    public abstract void preloadClimaxSegment(String str, String str2, String str3);

    public abstract void preloadMusic(String str, String str2);

    public abstract void preloadMusic(String str, String str2, String str3);

    public abstract void preloadPitchAndLyricFile(String str, String str2, String str3);

    public abstract void setLicense(Context context, String str, String str2);

    public abstract void setMusicCacheMaxCount(int i);

    public abstract void setMusicPreloadCallback(TXCopyrightedMedia$ITXMusicPreloadCallback tXCopyrightedMedia$ITXMusicPreloadCallback);

    public abstract void setYSDAuthParams(TXCopyrightedMedia$TXCopyrightedMediaYSDAuthParams tXCopyrightedMedia$TXCopyrightedMediaYSDAuthParams);
}
