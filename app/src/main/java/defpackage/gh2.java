package defpackage;

import androidx.camera.core.c;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class gh2 {
    public final IncorrectJpegMetadataQuirk a;

    public gh2(xz3 xz3Var) {
        this.a = (IncorrectJpegMetadataQuirk) xz3Var.b(IncorrectJpegMetadataQuirk.class);
    }

    public byte[] a(c cVar) {
        IncorrectJpegMetadataQuirk incorrectJpegMetadataQuirk = this.a;
        if (incorrectJpegMetadataQuirk != null) {
            return incorrectJpegMetadataQuirk.g(cVar);
        }
        ByteBuffer buffer = cVar.C()[0].getBuffer();
        byte[] bArr = new byte[buffer.capacity()];
        buffer.rewind();
        buffer.get(bArr);
        return bArr;
    }
}
