package com.k2fsa.sherpa.onnx;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OfflineRecognizerResult {
    private final float[] durations;
    private final String emotion;
    private final String event;
    private final String lang;
    private final String text;
    private final float[] timestamps;
    private final String[] tokens;

    public OfflineRecognizerResult(String str, String[] strArr, float[] fArr, String str2, String str3, String str4, float[] fArr2) {
        str.getClass();
        strArr.getClass();
        fArr.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        fArr2.getClass();
        this.text = str;
        this.tokens = strArr;
        this.timestamps = fArr;
        this.lang = str2;
        this.emotion = str3;
        this.event = str4;
        this.durations = fArr2;
    }

    public static /* synthetic */ OfflineRecognizerResult copy$default(OfflineRecognizerResult offlineRecognizerResult, String str, String[] strArr, float[] fArr, String str2, String str3, String str4, float[] fArr2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = offlineRecognizerResult.text;
        }
        if ((i & 2) != 0) {
            strArr = offlineRecognizerResult.tokens;
        }
        if ((i & 4) != 0) {
            fArr = offlineRecognizerResult.timestamps;
        }
        if ((i & 8) != 0) {
            str2 = offlineRecognizerResult.lang;
        }
        if ((i & 16) != 0) {
            str3 = offlineRecognizerResult.emotion;
        }
        if ((i & 32) != 0) {
            str4 = offlineRecognizerResult.event;
        }
        if ((i & 64) != 0) {
            fArr2 = offlineRecognizerResult.durations;
        }
        String str5 = str4;
        float[] fArr3 = fArr2;
        String str6 = str3;
        float[] fArr4 = fArr;
        return offlineRecognizerResult.copy(str, strArr, fArr4, str2, str6, str5, fArr3);
    }

    public final String component1() {
        return this.text;
    }

    public final String[] component2() {
        return this.tokens;
    }

    public final float[] component3() {
        return this.timestamps;
    }

    public final String component4() {
        return this.lang;
    }

    public final String component5() {
        return this.emotion;
    }

    public final String component6() {
        return this.event;
    }

    public final float[] component7() {
        return this.durations;
    }

    public final OfflineRecognizerResult copy(String str, String[] strArr, float[] fArr, String str2, String str3, String str4, float[] fArr2) {
        str.getClass();
        strArr.getClass();
        fArr.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        fArr2.getClass();
        return new OfflineRecognizerResult(str, strArr, fArr, str2, str3, str4, fArr2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineRecognizerResult)) {
            return false;
        }
        OfflineRecognizerResult offlineRecognizerResult = (OfflineRecognizerResult) obj;
        return nc2.a(this.text, offlineRecognizerResult.text) && nc2.a(this.tokens, offlineRecognizerResult.tokens) && nc2.a(this.timestamps, offlineRecognizerResult.timestamps) && nc2.a(this.lang, offlineRecognizerResult.lang) && nc2.a(this.emotion, offlineRecognizerResult.emotion) && nc2.a(this.event, offlineRecognizerResult.event) && nc2.a(this.durations, offlineRecognizerResult.durations);
    }

    public final float[] getDurations() {
        return this.durations;
    }

    public final String getEmotion() {
        return this.emotion;
    }

    public final String getEvent() {
        return this.event;
    }

    public final String getLang() {
        return this.lang;
    }

    public final String getText() {
        return this.text;
    }

    public final float[] getTimestamps() {
        return this.timestamps;
    }

    public final String[] getTokens() {
        return this.tokens;
    }

    public int hashCode() {
        return (((((((((((this.text.hashCode() * 31) + Arrays.hashCode(this.tokens)) * 31) + Arrays.hashCode(this.timestamps)) * 31) + this.lang.hashCode()) * 31) + this.emotion.hashCode()) * 31) + this.event.hashCode()) * 31) + Arrays.hashCode(this.durations);
    }

    public String toString() {
        return "OfflineRecognizerResult(text=" + this.text + ", tokens=" + Arrays.toString(this.tokens) + ", timestamps=" + Arrays.toString(this.timestamps) + ", lang=" + this.lang + ", emotion=" + this.emotion + ", event=" + this.event + ", durations=" + Arrays.toString(this.durations) + ')';
    }
}
