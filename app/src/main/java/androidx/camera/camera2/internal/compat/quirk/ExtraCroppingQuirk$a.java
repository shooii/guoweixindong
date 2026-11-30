package androidx.camera.camera2.internal.compat.quirk;

import defpackage.ps4$d;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public /* synthetic */ class ExtraCroppingQuirk$a {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[ps4$d.values().length];
        a = iArr;
        try {
            iArr[ps4$d.PRIV.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[ps4$d.YUV.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[ps4$d.JPEG.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
