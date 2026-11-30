package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AiVideo extends a {
    public static String ENCODING_DEFAULT = "h264";
    public static String ENCODING_H264 = "h264";

    public static AiVideo$Holder get(String str) {
        return new AiVideo$Holder(str);
    }

    public static void main(String[] strArr) {
        get("video").data("").frameRate(1).valid();
    }
}
