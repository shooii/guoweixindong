package io.netty.handler.codec.compression;

import com.aayushatharva.brotli4j.encoder.Encoder$Mode;
import com.aayushatharva.brotli4j.encoder.Encoder$Parameters;
import io.netty.util.internal.ObjectUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class BrotliOptions implements CompressionOptions {
    static final BrotliOptions DEFAULT = new BrotliOptions(new Encoder$Parameters().setQuality(4).setMode(Encoder$Mode.TEXT));
    private final Encoder$Parameters parameters;

    public BrotliOptions(Encoder$Parameters encoder$Parameters) {
        if (Brotli.isAvailable()) {
            this.parameters = (Encoder$Parameters) ObjectUtil.checkNotNull(encoder$Parameters, "Parameters");
        } else {
            wk0.a("Brotli is not available", Brotli.cause());
            throw null;
        }
    }

    public Encoder$Parameters parameters() {
        return this.parameters;
    }
}
