package com.tencent.liteav.audio;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TXAudioEffectManager$AudioMusicParam {
    public int id;
    public String path;
    public int loopCount = 0;
    public boolean publish = false;
    public boolean isShortFile = false;
    public long startTimeMS = 0;
    public long endTimeMS = -1;

    public TXAudioEffectManager$AudioMusicParam(int i, String str) {
        this.path = str;
        this.id = i;
    }

    public String toString() {
        return "path=" + this.path + ", id=" + this.id + ", loopCount=" + this.loopCount + ", publish=" + this.publish + ", isShortFile=" + this.isShortFile + ", startTimeMS=" + this.startTimeMS + ", endTimeMS=" + this.endTimeMS;
    }
}
