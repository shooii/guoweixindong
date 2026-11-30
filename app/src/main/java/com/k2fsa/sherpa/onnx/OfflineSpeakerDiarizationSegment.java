package com.k2fsa.sherpa.onnx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OfflineSpeakerDiarizationSegment {
    private final float end;
    private final int speaker;
    private final float start;

    public OfflineSpeakerDiarizationSegment(float f, float f2, int i) {
        this.start = f;
        this.end = f2;
        this.speaker = i;
    }

    public static /* synthetic */ OfflineSpeakerDiarizationSegment copy$default(OfflineSpeakerDiarizationSegment offlineSpeakerDiarizationSegment, float f, float f2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f = offlineSpeakerDiarizationSegment.start;
        }
        if ((i2 & 2) != 0) {
            f2 = offlineSpeakerDiarizationSegment.end;
        }
        if ((i2 & 4) != 0) {
            i = offlineSpeakerDiarizationSegment.speaker;
        }
        return offlineSpeakerDiarizationSegment.copy(f, f2, i);
    }

    public final float component1() {
        return this.start;
    }

    public final float component2() {
        return this.end;
    }

    public final int component3() {
        return this.speaker;
    }

    public final OfflineSpeakerDiarizationSegment copy(float f, float f2, int i) {
        return new OfflineSpeakerDiarizationSegment(f, f2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineSpeakerDiarizationSegment)) {
            return false;
        }
        OfflineSpeakerDiarizationSegment offlineSpeakerDiarizationSegment = (OfflineSpeakerDiarizationSegment) obj;
        return Float.compare(this.start, offlineSpeakerDiarizationSegment.start) == 0 && Float.compare(this.end, offlineSpeakerDiarizationSegment.end) == 0 && this.speaker == offlineSpeakerDiarizationSegment.speaker;
    }

    public final float getEnd() {
        return this.end;
    }

    public final int getSpeaker() {
        return this.speaker;
    }

    public final float getStart() {
        return this.start;
    }

    public int hashCode() {
        return (((Float.hashCode(this.start) * 31) + Float.hashCode(this.end)) * 31) + Integer.hashCode(this.speaker);
    }

    public String toString() {
        return "OfflineSpeakerDiarizationSegment(start=" + this.start + ", end=" + this.end + ", speaker=" + this.speaker + ')';
    }
}
