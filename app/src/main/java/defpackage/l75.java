package defpackage;

import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.view.SurfaceHolder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public enum l75 {
    PREVIEW(SurfaceHolder.class, 34),
    IMAGE_CAPTURE(null, 256),
    VIDEO_CAPTURE(MediaCodec.class, 34),
    STREAM_SHARING(SurfaceTexture.class, 34),
    UNDEFINED(null, 34);

    private final int defaultImageFormat;
    private final Class<?> surfaceClass;
    private static final /* synthetic */ t81 $ENTRIES = u81.a(values());
    public static final l75$a Companion = new l75$a(null);

    l75(Class cls, int i) {
        this.surfaceClass = cls;
        this.defaultImageFormat = i;
    }

    public static t81 getEntries() {
        return $ENTRIES;
    }

    public static final l75 getFeatureGroupUseCaseType(c75 c75Var) {
        return Companion.b(c75Var);
    }

    public static /* synthetic */ int getImageFormat$default(l75 l75Var, Integer num, int i, Object obj) {
        if (obj != null) {
            zu.a("Super calls with default arguments not supported in this target, function: getImageFormat");
            return 0;
        }
        if ((i & 1) != 0) {
            num = null;
        }
        return l75Var.getImageFormat(num);
    }

    public final int getDefaultImageFormat() {
        return this.defaultImageFormat;
    }

    public final int getImageFormat(Integer num) {
        return (this != IMAGE_CAPTURE || num == null) ? this.defaultImageFormat : num.intValue();
    }

    public final Class<?> getSurfaceClass() {
        return this.surfaceClass;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i = l75$b.a[ordinal()];
        if (i == 1) {
            return "Preview";
        }
        if (i == 2) {
            return "ImageCapture";
        }
        if (i == 3) {
            return "VideoCapture";
        }
        if (i == 4) {
            return "StreamSharing";
        }
        if (i == 5) {
            return "Undefined";
        }
        throw new a53();
    }

    public static final l75 getFeatureGroupUseCaseType(j75 j75Var) {
        return Companion.c(j75Var);
    }
}
