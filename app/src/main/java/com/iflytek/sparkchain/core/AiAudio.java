package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AiAudio extends a {
    public static String ENCODING_DEFAULT = "speex-wb";
    public static String ENCODING_ICO = "ico";
    public static String ENCODING_LAME = "lame";
    public static String ENCODING_OPUS = "opus";
    public static String ENCODING_OPUS_WB = "opus-wb";
    public static String ENCODING_PCM = "pcm";
    public static String ENCODING_RAW = "raw";
    public static String ENCODING_SPEEX = "speex";
    public static String ENCODING_SPEEX_WB = "speex-wb";

    public static AiAudio$Holder get(String str) {
        return new AiAudio$Holder(str);
    }

    public static void main(String[] strArr) {
        get("haha").data("111").status(AiStatus.BEGIN).bitDepth(1).valid().syncCtrl(1);
    }
}
