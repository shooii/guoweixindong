package com.k2fsa.sherpa.onnx;

import com.umeng.analytics.pro.bc;
import com.umeng.analytics.pro.bv;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class VadKt {
    public static final VadModelConfig getVadModelConfig(int i) {
        if (i == 0) {
            return new VadModelConfig(new SileroVadModelConfig("silero_vad.onnx", 0.5f, 0.25f, 0.25f, 512, 0.0f, 32, null), null, 16000, 1, bv.w, false, 34, null);
        }
        if (i != 1) {
            return null;
        }
        return new VadModelConfig(null, new TenVadModelConfig("ten-vad.onnx", 0.5f, 0.25f, 0.25f, bc.e, 0.0f, 32, null), 16000, 1, bv.w, false, 33, null);
    }
}
