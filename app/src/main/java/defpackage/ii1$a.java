package defpackage;

import android.hardware.camera2.params.OutputConfiguration;
import android.media.ImageReader;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ii1$a implements AutoCloseable {
    public final OutputConfiguration a;
    public final ImageReader b;

    public ii1$a(OutputConfiguration outputConfiguration, ImageReader imageReader) {
        outputConfiguration.getClass();
        this.a = outputConfiguration;
        this.b = imageReader;
    }

    public final OutputConfiguration a() {
        return this.a;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        ImageReader imageReader = this.b;
        if (imageReader != null) {
            imageReader.close();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ii1$a)) {
            return false;
        }
        ii1$a ii1_a = (ii1$a) obj;
        return nc2.a(this.a, ii1_a.a) && nc2.a(this.b, ii1_a.b);
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        ImageReader imageReader = this.b;
        return iHashCode + (imageReader == null ? 0 : imageReader.hashCode());
    }

    public String toString() {
        return "CloseableOutputConfiguration(value=" + this.a + ", backingImageReader=" + this.b + ')';
    }

    public /* synthetic */ ii1$a(OutputConfiguration outputConfiguration, ImageReader imageReader, int i, ts0 ts0Var) {
        this(outputConfiguration, (i & 2) != 0 ? null : imageReader);
    }
}
