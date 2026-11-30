package io.netty.handler.codec.compression;

import com.aayushatharva.brotli4j.decoder.DecoderJNI$Status;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public /* synthetic */ class BrotliDecoder$1 {
    static final /* synthetic */ int[] $SwitchMap$com$aayushatharva$brotli4j$decoder$DecoderJNI$Status;

    static {
        int[] iArr = new int[DecoderJNI$Status.values().length];
        $SwitchMap$com$aayushatharva$brotli4j$decoder$DecoderJNI$Status = iArr;
        try {
            iArr[DecoderJNI$Status.DONE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$com$aayushatharva$brotli4j$decoder$DecoderJNI$Status[DecoderJNI$Status.OK.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            $SwitchMap$com$aayushatharva$brotli4j$decoder$DecoderJNI$Status[DecoderJNI$Status.NEEDS_MORE_INPUT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            $SwitchMap$com$aayushatharva$brotli4j$decoder$DecoderJNI$Status[DecoderJNI$Status.NEEDS_MORE_OUTPUT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
