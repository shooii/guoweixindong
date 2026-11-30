package com.tencent.liteav.videoconsumer.renderer;

import com.tencent.liteav.videobase.videobase.DisplayTarget$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public /* synthetic */ class RenderViewHelperInterface$1 {
    static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[DisplayTarget$a.values().length];
        a = iArr;
        try {
            iArr[DisplayTarget$a.SURFACEVIEW.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[DisplayTarget$a.TEXTUREVIEW.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[DisplayTarget$a.SURFACE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[DisplayTarget$a.TXCLOUDVIEW.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
