package defpackage;

import android.media.MediaCodec$CodecException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class qt2$c extends Exception {
    private static final int CUSTOM_ERROR_CODE_BASE = -50000;
    private static final int DECODER_QUERY_ERROR = -49998;
    private static final int NO_SUITABLE_DECODER_ERROR = -49999;
    public final nt2 codecInfo;
    public final String diagnosticInfo;
    public final qt2$c fallbackDecoderInitializationException;
    public final String mimeType;
    public final boolean secureDecoderRequired;

    public qt2$c(zr1 zr1Var, Throwable th, boolean z, nt2 nt2Var) {
        this("Decoder init failed: " + nt2Var.a + ", " + zr1Var, th, zr1Var.o, z, nt2Var, th instanceof MediaCodec$CodecException ? ((MediaCodec$CodecException) th).getDiagnosticInfo() : null, null);
    }

    public static /* synthetic */ qt2$c access$000(qt2$c qt2_c, qt2$c qt2_c2) {
        return qt2_c.copyWithFallbackException(qt2_c2);
    }

    private static String buildCustomDiagnosticInfo(int i) {
        return "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_" + (i < 0 ? "neg_" : "") + Math.abs(i);
    }

    private qt2$c copyWithFallbackException(qt2$c qt2_c) {
        return new qt2$c(getMessage(), getCause(), this.mimeType, this.secureDecoderRequired, this.codecInfo, this.diagnosticInfo, qt2_c);
    }

    public qt2$c(zr1 zr1Var, Throwable th, boolean z, int i) {
        this("Decoder init failed: [" + i + "], " + zr1Var, th, zr1Var.o, z, null, buildCustomDiagnosticInfo(i), null);
    }

    private qt2$c(String str, Throwable th, String str2, boolean z, nt2 nt2Var, String str3, qt2$c qt2_c) {
        super(str, th);
        this.mimeType = str2;
        this.secureDecoderRequired = z;
        this.codecInfo = nt2Var;
        this.diagnosticInfo = str3;
        this.fallbackDecoderInitializationException = qt2_c;
    }
}
