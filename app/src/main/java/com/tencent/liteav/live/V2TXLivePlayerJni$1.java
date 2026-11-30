package com.tencent.liteav.live;

import com.tencent.liteav.base.util.l;
import com.tencent.liteav.videobase.base.GLConstants$PixelFormatType;
import com.tencent.liteav.videobase.base.GLConstants$a;
import com.tencent.live2.V2TXLiveDef$V2TXLiveFillMode;
import com.tencent.live2.V2TXLiveDef$V2TXLiveRotation;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public /* synthetic */ class V2TXLivePlayerJni$1 {
    static final /* synthetic */ int[] a;
    static final /* synthetic */ int[] b;
    static final /* synthetic */ int[] c;
    static final /* synthetic */ int[] d;
    static final /* synthetic */ int[] e;

    static {
        int[] iArr = new int[l.values().length];
        e = iArr;
        try {
            iArr[l.NORMAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            e[l.ROTATION_90.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            e[l.ROTATION_180.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            e[l.ROTATION_270.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        int[] iArr2 = new int[GLConstants$a.values().length];
        d = iArr2;
        try {
            iArr2[GLConstants$a.BYTE_BUFFER.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            d[GLConstants$a.BYTE_ARRAY.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            d[GLConstants$a.TEXTURE_2D.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        int[] iArr3 = new int[GLConstants$PixelFormatType.values().length];
        c = iArr3;
        try {
            iArr3[GLConstants$PixelFormatType.I420.ordinal()] = 1;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            c[GLConstants$PixelFormatType.RGBA.ordinal()] = 2;
        } catch (NoSuchFieldError unused9) {
        }
        int[] iArr4 = new int[V2TXLiveDef$V2TXLiveFillMode.values().length];
        b = iArr4;
        try {
            iArr4[V2TXLiveDef$V2TXLiveFillMode.V2TXLiveFillModeFill.ordinal()] = 1;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            b[V2TXLiveDef$V2TXLiveFillMode.V2TXLiveFillModeScaleFill.ordinal()] = 2;
        } catch (NoSuchFieldError unused11) {
        }
        int[] iArr5 = new int[V2TXLiveDef$V2TXLiveRotation.values().length];
        a = iArr5;
        try {
            iArr5[V2TXLiveDef$V2TXLiveRotation.V2TXLiveRotation90.ordinal()] = 1;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            a[V2TXLiveDef$V2TXLiveRotation.V2TXLiveRotation180.ordinal()] = 2;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            a[V2TXLiveDef$V2TXLiveRotation.V2TXLiveRotation270.ordinal()] = 3;
        } catch (NoSuchFieldError unused14) {
        }
    }
}
