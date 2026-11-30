package com.tencent.liteav.trtc;

import com.tencent.trtc.TXChorusMusicPlayer$TXChorusLyricCharacter;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TXChorusMusicPlayerImpl$TXChorusLyricCharacterList {
    final List<TXChorusMusicPlayer$TXChorusLyricCharacter> a;

    public TXChorusMusicPlayerImpl$TXChorusLyricCharacterList(int i) {
        this.a = new ArrayList(i);
    }

    public void add(int i, long j, long j2, String str) {
        TXChorusMusicPlayer$TXChorusLyricCharacter tXChorusMusicPlayer$TXChorusLyricCharacter = new TXChorusMusicPlayer$TXChorusLyricCharacter();
        tXChorusMusicPlayer$TXChorusLyricCharacter.startTimeMs = j;
        tXChorusMusicPlayer$TXChorusLyricCharacter.durationMs = j2;
        tXChorusMusicPlayer$TXChorusLyricCharacter.utf8Character = str;
        this.a.add(i, tXChorusMusicPlayer$TXChorusLyricCharacter);
    }

    public List<TXChorusMusicPlayer$TXChorusLyricCharacter> getChorusLyricCharacterList() {
        return this.a;
    }
}
