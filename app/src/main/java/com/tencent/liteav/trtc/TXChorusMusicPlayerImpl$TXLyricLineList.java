package com.tencent.liteav.trtc;

import com.tencent.trtc.TXChorusMusicPlayer$TXChorusLyricCharacter;
import com.tencent.trtc.TXChorusMusicPlayer$TXLyricLine;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TXChorusMusicPlayerImpl$TXLyricLineList {
    final List<TXChorusMusicPlayer$TXLyricLine> a;

    public TXChorusMusicPlayerImpl$TXLyricLineList(int i) {
        this.a = new ArrayList(i);
    }

    public void add(int i, long j, long j2, List<TXChorusMusicPlayer$TXChorusLyricCharacter> list) {
        TXChorusMusicPlayer$TXLyricLine tXChorusMusicPlayer$TXLyricLine = new TXChorusMusicPlayer$TXLyricLine();
        tXChorusMusicPlayer$TXLyricLine.startTimeMs = j;
        tXChorusMusicPlayer$TXLyricLine.durationMs = j2;
        tXChorusMusicPlayer$TXLyricLine.characterArray = list;
        this.a.add(i, tXChorusMusicPlayer$TXLyricLine);
    }

    public List<TXChorusMusicPlayer$TXLyricLine> getLyricLineList() {
        return this.a;
    }
}
