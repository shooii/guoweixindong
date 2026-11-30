package defpackage;

import android.media.MediaCodec$CodecException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class mt2 extends gp0 {
    public final nt2 codecInfo;
    public final String diagnosticInfo;
    public final int errorCode;

    public mt2(Throwable th, nt2 nt2Var) {
        StringBuilder sb = new StringBuilder("Decoder failed: ");
        sb.append(nt2Var == null ? null : nt2Var.a);
        super(sb.toString(), th);
        this.codecInfo = nt2Var;
        this.diagnosticInfo = th instanceof MediaCodec$CodecException ? ((MediaCodec$CodecException) th).getDiagnosticInfo() : null;
        this.errorCode = getErrorCode(th);
    }

    private static int getErrorCode(Throwable th) {
        if (th instanceof MediaCodec$CodecException) {
            return ((MediaCodec$CodecException) th).getErrorCode();
        }
        return 0;
    }
}
