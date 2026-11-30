package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AiText extends a {
    public static String COMPRESS_DEFAULT = "raw";
    public static String COMPRESS_GZIP = "gzip";
    public static String COMPRESS_RAW = "raw";
    public static String ENCODING_DEFAULT = "utf8";
    public static String ENCODING_GB2312 = "gb2312";
    public static String ENCODING_GBK = "gbk";
    public static String ENCODING_UTF8 = "utf8";
    public static String FORMAT_DEFAULT = "plain";
    public static String FORMAT_JSON = "json";
    public static String FORMAT_PLAIN = "plain";
    public static String FORMAT_XML = "xml";

    public static AiText$Holder get(String str) {
        return new AiText$Holder(str, null);
    }

    public static void main(String[] strArr) {
        get("text").data("").compress(COMPRESS_GZIP).valid();
    }
}
