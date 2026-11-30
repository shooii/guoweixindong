package com.k2fsa.sherpa.onnx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class AudioEvent {
    private final int index;
    private final String name;
    private final float prob;

    public AudioEvent(String str, int i, float f) {
        str.getClass();
        this.name = str;
        this.index = i;
        this.prob = f;
    }

    public static /* synthetic */ AudioEvent copy$default(AudioEvent audioEvent, String str, int i, float f, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = audioEvent.name;
        }
        if ((i2 & 2) != 0) {
            i = audioEvent.index;
        }
        if ((i2 & 4) != 0) {
            f = audioEvent.prob;
        }
        return audioEvent.copy(str, i, f);
    }

    public final String component1() {
        return this.name;
    }

    public final int component2() {
        return this.index;
    }

    public final float component3() {
        return this.prob;
    }

    public final AudioEvent copy(String str, int i, float f) {
        str.getClass();
        return new AudioEvent(str, i, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioEvent)) {
            return false;
        }
        AudioEvent audioEvent = (AudioEvent) obj;
        return nc2.a(this.name, audioEvent.name) && this.index == audioEvent.index && Float.compare(this.prob, audioEvent.prob) == 0;
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getName() {
        return this.name;
    }

    public final float getProb() {
        return this.prob;
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + Integer.hashCode(this.index)) * 31) + Float.hashCode(this.prob);
    }

    public String toString() {
        return "AudioEvent(name=" + this.name + ", index=" + this.index + ", prob=" + this.prob + ')';
    }
}
