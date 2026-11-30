package com.tencent.liteav.trtc;

import com.tencent.trtc.TXChorusMusicPlayer$TXReferencePitch;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TXChorusMusicPlayerImpl$TXReferencePitchList {
    final List<TXChorusMusicPlayer$TXReferencePitch> a;

    public TXChorusMusicPlayerImpl$TXReferencePitchList(int i) {
        this.a = new ArrayList(i);
    }

    public void add(int i, long j, long j2, int i2) {
        TXChorusMusicPlayer$TXReferencePitch tXChorusMusicPlayer$TXReferencePitch = new TXChorusMusicPlayer$TXReferencePitch();
        tXChorusMusicPlayer$TXReferencePitch.startTimeMs = j;
        tXChorusMusicPlayer$TXReferencePitch.durationMs = j2;
        tXChorusMusicPlayer$TXReferencePitch.referencePitch = i2;
        this.a.add(i, tXChorusMusicPlayer$TXReferencePitch);
    }

    public List<TXChorusMusicPlayer$TXReferencePitch> getTXReferencePitchList() {
        return this.a;
    }
}
