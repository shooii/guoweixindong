package com.k2fsa.sherpa.onnx;

import java.util.Arrays;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class KeywordSpotterResult$toString$timestampsStr$1 extends qi2 implements Function1 {
    public static final KeywordSpotterResult$toString$timestampsStr$1 INSTANCE = new KeywordSpotterResult$toString$timestampsStr$1();

    public KeywordSpotterResult$toString$timestampsStr$1() {
        super(1);
    }

    public final CharSequence invoke(float f) {
        return String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).floatValue());
    }
}
