package com.tencent.trtc;

import com.tencent.liteav.trtc.TXChorusMusicPlayerImpl;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class TXChorusMusicPlayer {
    public static TXChorusMusicPlayer create(TRTCCloud tRTCCloud, String str, TXChorusMusicPlayer$ITXChorusPlayerListener tXChorusMusicPlayer$ITXChorusPlayerListener) {
        return TXChorusMusicPlayerImpl.create(tRTCCloud, str, tXChorusMusicPlayer$ITXChorusPlayerListener);
    }

    public abstract void callExperimentalAPI(String str);

    public abstract void destroy();

    public abstract void loadExternalMusic(TXChorusMusicPlayer$TXChorusExternalMusicParams tXChorusMusicPlayer$TXChorusExternalMusicParams);

    public abstract void loadMusic(TXChorusMusicPlayer$TXChorusCopyrightedMusicParams tXChorusMusicPlayer$TXChorusCopyrightedMusicParams);

    public abstract void loadYsdMusic(TXChorusMusicPlayer$TXChorusYsdMusicParams tXChorusMusicPlayer$TXChorusYsdMusicParams);

    public abstract void pause();

    public abstract void resume();

    public abstract void seek(long j);

    public abstract void setChorusRole(TXChorusMusicPlayer$TXChorusRole tXChorusMusicPlayer$TXChorusRole, TRTCCloudDef$TRTCParams tRTCCloudDef$TRTCParams);

    public abstract void setListener(TXChorusMusicPlayer$ITXChorusPlayerListener tXChorusMusicPlayer$ITXChorusPlayerListener);

    public abstract void setMusicPitch(float f);

    public abstract void setPlayoutVolume(int i);

    public abstract void setPublishVolume(int i);

    public abstract void start();

    public abstract void stop();

    public abstract void switchMusicTrack(TXChorusMusicPlayer$TXChorusMusicTrack tXChorusMusicPlayer$TXChorusMusicTrack);
}
