package com.k2fsa.sherpa.onnx;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OnlineRecognizerResult {
    private final String text;
    private final float[] timestamps;
    private final String[] tokens;
    private final float[] ysProbs;

    public OnlineRecognizerResult(String str, String[] strArr, float[] fArr, float[] fArr2) {
        str.getClass();
        strArr.getClass();
        fArr.getClass();
        fArr2.getClass();
        this.text = str;
        this.tokens = strArr;
        this.timestamps = fArr;
        this.ysProbs = fArr2;
    }

    public static /* synthetic */ OnlineRecognizerResult copy$default(OnlineRecognizerResult onlineRecognizerResult, String str, String[] strArr, float[] fArr, float[] fArr2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = onlineRecognizerResult.text;
        }
        if ((i & 2) != 0) {
            strArr = onlineRecognizerResult.tokens;
        }
        if ((i & 4) != 0) {
            fArr = onlineRecognizerResult.timestamps;
        }
        if ((i & 8) != 0) {
            fArr2 = onlineRecognizerResult.ysProbs;
        }
        return onlineRecognizerResult.copy(str, strArr, fArr, fArr2);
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

    public final float[] component4() {
        return this.ysProbs;
    }

    public final OnlineRecognizerResult copy(String str, String[] strArr, float[] fArr, float[] fArr2) {
        str.getClass();
        strArr.getClass();
        fArr.getClass();
        fArr2.getClass();
        return new OnlineRecognizerResult(str, strArr, fArr, fArr2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OnlineRecognizerResult)) {
            return false;
        }
        OnlineRecognizerResult onlineRecognizerResult = (OnlineRecognizerResult) obj;
        return nc2.a(this.text, onlineRecognizerResult.text) && nc2.a(this.tokens, onlineRecognizerResult.tokens) && nc2.a(this.timestamps, onlineRecognizerResult.timestamps) && nc2.a(this.ysProbs, onlineRecognizerResult.ysProbs);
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

    public final float[] getYsProbs() {
        return this.ysProbs;
    }

    public int hashCode() {
        return (((((this.text.hashCode() * 31) + Arrays.hashCode(this.tokens)) * 31) + Arrays.hashCode(this.timestamps)) * 31) + Arrays.hashCode(this.ysProbs);
    }

    public String toString() {
        return "OnlineRecognizerResult(text=" + this.text + ", tokens=" + Arrays.toString(this.tokens) + ", timestamps=" + Arrays.toString(this.timestamps) + ", ysProbs=" + Arrays.toString(this.ysProbs) + ')';
    }
}
