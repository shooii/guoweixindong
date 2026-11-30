package com.tencent.liteav.videobase.base;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum GLConstants$PixelFormatType {
    I420(0),
    NV12(1),
    NV21(2),
    RGB(3),
    YUY2(4),
    RGBA(5),
    BGR(6),
    YV12(7),
    BGRA(8),
    ARGB(9),
    YUV422P(10),
    UYVY(11),
    YUYV(12),
    JPG(13),
    H264(14),
    MAX(100);

    private static final GLConstants$PixelFormatType[] q = values();
    private final int mJniValue;

    GLConstants$PixelFormatType(int i) {
        this.mJniValue = i;
    }

    public static GLConstants$PixelFormatType a(int i) {
        for (GLConstants$PixelFormatType gLConstants$PixelFormatType : q) {
            if (gLConstants$PixelFormatType.mJniValue == i) {
                return gLConstants$PixelFormatType;
            }
        }
        return null;
    }

    public final int getValue() {
        return this.mJniValue;
    }
}
