package com.k2fsa.sherpa.onnx;

import com.umeng.analytics.pro.bc;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class GenerationConfig {
    private Map<String, String> extra;
    private int numSteps;
    private float[] referenceAudio;
    private int referenceSampleRate;
    private String referenceText;
    private int sid;
    private float silenceScale;
    private float speed;

    public /* synthetic */ GenerationConfig(float f, float f2, int i, float[] fArr, int i2, String str, int i3, Map map, int i4, ts0 ts0Var) {
        this((i4 & 1) != 0 ? 0.2f : f, (i4 & 2) != 0 ? 1.0f : f2, (i4 & 4) != 0 ? 0 : i, (i4 & 8) != 0 ? null : fArr, (i4 & 16) != 0 ? 0 : i2, (i4 & 32) != 0 ? null : str, (i4 & 64) != 0 ? 5 : i3, (i4 & bc.d) != 0 ? null : map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GenerationConfig copy$default(GenerationConfig generationConfig, float f, float f2, int i, float[] fArr, int i2, String str, int i3, Map map, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            f = generationConfig.silenceScale;
        }
        if ((i4 & 2) != 0) {
            f2 = generationConfig.speed;
        }
        if ((i4 & 4) != 0) {
            i = generationConfig.sid;
        }
        if ((i4 & 8) != 0) {
            fArr = generationConfig.referenceAudio;
        }
        if ((i4 & 16) != 0) {
            i2 = generationConfig.referenceSampleRate;
        }
        if ((i4 & 32) != 0) {
            str = generationConfig.referenceText;
        }
        if ((i4 & 64) != 0) {
            i3 = generationConfig.numSteps;
        }
        if ((i4 & bc.d) != 0) {
            map = generationConfig.extra;
        }
        int i5 = i3;
        Map map2 = map;
        int i6 = i2;
        String str2 = str;
        return generationConfig.copy(f, f2, i, fArr, i6, str2, i5, map2);
    }

    public final float component1() {
        return this.silenceScale;
    }

    public final float component2() {
        return this.speed;
    }

    public final int component3() {
        return this.sid;
    }

    public final float[] component4() {
        return this.referenceAudio;
    }

    public final int component5() {
        return this.referenceSampleRate;
    }

    public final String component6() {
        return this.referenceText;
    }

    public final int component7() {
        return this.numSteps;
    }

    public final Map<String, String> component8() {
        return this.extra;
    }

    public final GenerationConfig copy(float f, float f2, int i, float[] fArr, int i2, String str, int i3, Map<String, String> map) {
        return new GenerationConfig(f, f2, i, fArr, i2, str, i3, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GenerationConfig)) {
            return false;
        }
        GenerationConfig generationConfig = (GenerationConfig) obj;
        return Float.compare(this.silenceScale, generationConfig.silenceScale) == 0 && Float.compare(this.speed, generationConfig.speed) == 0 && this.sid == generationConfig.sid && nc2.a(this.referenceAudio, generationConfig.referenceAudio) && this.referenceSampleRate == generationConfig.referenceSampleRate && nc2.a(this.referenceText, generationConfig.referenceText) && this.numSteps == generationConfig.numSteps && nc2.a(this.extra, generationConfig.extra);
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final int getNumSteps() {
        return this.numSteps;
    }

    public final float[] getReferenceAudio() {
        return this.referenceAudio;
    }

    public final int getReferenceSampleRate() {
        return this.referenceSampleRate;
    }

    public final String getReferenceText() {
        return this.referenceText;
    }

    public final int getSid() {
        return this.sid;
    }

    public final float getSilenceScale() {
        return this.silenceScale;
    }

    public final float getSpeed() {
        return this.speed;
    }

    public int hashCode() {
        int iHashCode = ((((Float.hashCode(this.silenceScale) * 31) + Float.hashCode(this.speed)) * 31) + Integer.hashCode(this.sid)) * 31;
        float[] fArr = this.referenceAudio;
        int iHashCode2 = (((iHashCode + (fArr == null ? 0 : Arrays.hashCode(fArr))) * 31) + Integer.hashCode(this.referenceSampleRate)) * 31;
        String str = this.referenceText;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.numSteps)) * 31;
        Map<String, String> map = this.extra;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final void setExtra(Map<String, String> map) {
        this.extra = map;
    }

    public final void setNumSteps(int i) {
        this.numSteps = i;
    }

    public final void setReferenceAudio(float[] fArr) {
        this.referenceAudio = fArr;
    }

    public final void setReferenceSampleRate(int i) {
        this.referenceSampleRate = i;
    }

    public final void setReferenceText(String str) {
        this.referenceText = str;
    }

    public final void setSid(int i) {
        this.sid = i;
    }

    public final void setSilenceScale(float f) {
        this.silenceScale = f;
    }

    public final void setSpeed(float f) {
        this.speed = f;
    }

    public String toString() {
        return "GenerationConfig(silenceScale=" + this.silenceScale + ", speed=" + this.speed + ", sid=" + this.sid + ", referenceAudio=" + Arrays.toString(this.referenceAudio) + ", referenceSampleRate=" + this.referenceSampleRate + ", referenceText=" + this.referenceText + ", numSteps=" + this.numSteps + ", extra=" + this.extra + ')';
    }

    public GenerationConfig(float f, float f2, int i, float[] fArr, int i2, String str, int i3, Map<String, String> map) {
        this.silenceScale = f;
        this.speed = f2;
        this.sid = i;
        this.referenceAudio = fArr;
        this.referenceSampleRate = i2;
        this.referenceText = str;
        this.numSteps = i3;
        this.extra = map;
    }

    public GenerationConfig() {
        this(0.0f, 0.0f, 0, null, 0, null, 0, null, 255, null);
    }
}
