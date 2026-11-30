package com.k2fsa.sherpa.onnx;

import java.util.Arrays;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class KeywordSpotterResult {
    private final String keyword;
    private final float[] timestamps;
    private final String[] tokens;

    public KeywordSpotterResult(String str, String[] strArr, float[] fArr) {
        str.getClass();
        strArr.getClass();
        fArr.getClass();
        this.keyword = str;
        this.tokens = strArr;
        this.timestamps = fArr;
    }

    public static /* synthetic */ KeywordSpotterResult copy$default(KeywordSpotterResult keywordSpotterResult, String str, String[] strArr, float[] fArr, int i, Object obj) {
        if ((i & 1) != 0) {
            str = keywordSpotterResult.keyword;
        }
        if ((i & 2) != 0) {
            strArr = keywordSpotterResult.tokens;
        }
        if ((i & 4) != 0) {
            fArr = keywordSpotterResult.timestamps;
        }
        return keywordSpotterResult.copy(str, strArr, fArr);
    }

    public final String component1() {
        return this.keyword;
    }

    public final String[] component2() {
        return this.tokens;
    }

    public final float[] component3() {
        return this.timestamps;
    }

    public final KeywordSpotterResult copy(String str, String[] strArr, float[] fArr) {
        str.getClass();
        strArr.getClass();
        fArr.getClass();
        return new KeywordSpotterResult(str, strArr, fArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeywordSpotterResult)) {
            return false;
        }
        KeywordSpotterResult keywordSpotterResult = (KeywordSpotterResult) obj;
        return nc2.a(this.keyword, keywordSpotterResult.keyword) && nc2.a(this.tokens, keywordSpotterResult.tokens) && nc2.a(this.timestamps, keywordSpotterResult.timestamps);
    }

    public final String getKeyword() {
        return this.keyword;
    }

    public final float[] getTimestamps() {
        return this.timestamps;
    }

    public final String[] getTokens() {
        return this.tokens;
    }

    public int hashCode() {
        return (((this.keyword.hashCode() * 31) + Arrays.hashCode(this.tokens)) * 31) + Arrays.hashCode(this.timestamps);
    }

    public String toString() {
        return "Keyword: " + this.keyword + "\nTokens: [" + be.C(this.tokens, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + "]\nTimestamps: [" + be.B(this.timestamps, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, KeywordSpotterResult$toString$timestampsStr$1.INSTANCE, 30, (Object) null) + ']';
    }
}
