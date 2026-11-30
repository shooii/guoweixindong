package com.tencent.trtc.txcopyrightedmedia;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TXCopyrightedMedia$TXSongScoreNoteItem {
    public static final int INVALID_GROVE_VALUE = -1;
    public static final int MAX_GROVE_VALUE = 100;
    public static final int MAX_VOICE_PITCH_VALUE = 90;
    public int duration;
    public int endTime;
    public int noteHeight;
    public int startTime;

    public int getEndTime() {
        return this.startTime + this.duration;
    }

    public boolean isSame(int i) {
        return Math.abs(this.noteHeight - i) < 11 && this.noteHeight > 0 && i > 0;
    }

    public String toString() {
        return String.format("startTime = %d ; endTime = %d ; duration = %d ; height = %d;", Integer.valueOf(this.startTime), Integer.valueOf(this.endTime), Integer.valueOf(this.duration), Integer.valueOf(this.noteHeight));
    }
}
