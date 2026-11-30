package io.netty.handler.ssl;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.ByteToMessageDecoder$Cumulator;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLEngineResult;
import javax.net.ssl.SSLException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class SslHandler$SslEngineType {
    private static final /* synthetic */ SslHandler$SslEngineType[] $VALUES;
    public static final SslHandler$SslEngineType CONSCRYPT;
    public static final SslHandler$SslEngineType JDK;
    public static final SslHandler$SslEngineType TCNATIVE;
    final ByteToMessageDecoder$Cumulator cumulator;
    final boolean wantsDirectBuffer;

    static {
        ByteToMessageDecoder$Cumulator byteToMessageDecoder$Cumulator = ByteToMessageDecoder.COMPOSITE_CUMULATOR;
        SslHandler$SslEngineType$1 sslHandler$SslEngineType$1 = new SslHandler$SslEngineType$1("TCNATIVE", 0, true, byteToMessageDecoder$Cumulator);
        TCNATIVE = sslHandler$SslEngineType$1;
        SslHandler$SslEngineType$2 sslHandler$SslEngineType$2 = new SslHandler$SslEngineType$2("CONSCRYPT", 1, true, byteToMessageDecoder$Cumulator);
        CONSCRYPT = sslHandler$SslEngineType$2;
        SslHandler$SslEngineType$3 sslHandler$SslEngineType$3 = new SslHandler$SslEngineType$3("JDK", 2, false, ByteToMessageDecoder.MERGE_CUMULATOR);
        JDK = sslHandler$SslEngineType$3;
        $VALUES = new SslHandler$SslEngineType[]{sslHandler$SslEngineType$1, sslHandler$SslEngineType$2, sslHandler$SslEngineType$3};
    }

    private SslHandler$SslEngineType(String str, int i, boolean z, ByteToMessageDecoder$Cumulator byteToMessageDecoder$Cumulator) {
        super(str, i);
        this.wantsDirectBuffer = z;
        this.cumulator = byteToMessageDecoder$Cumulator;
    }

    public static SslHandler$SslEngineType forEngine(SSLEngine sSLEngine) {
        if (sSLEngine instanceof ReferenceCountedOpenSslEngine) {
            return TCNATIVE;
        }
        return sSLEngine instanceof ConscryptAlpnSslEngine ? CONSCRYPT : JDK;
    }

    public static SslHandler$SslEngineType valueOf(String str) {
        return (SslHandler$SslEngineType) Enum.valueOf(SslHandler$SslEngineType.class, str);
    }

    public static SslHandler$SslEngineType[] values() {
        return (SslHandler$SslEngineType[]) $VALUES.clone();
    }

    public abstract ByteBuf allocateWrapBuffer(SslHandler sslHandler, ByteBufAllocator byteBufAllocator, int i, int i2);

    public abstract int calculatePendingData(SslHandler sslHandler, int i);

    public abstract boolean jdkCompatibilityMode(SSLEngine sSLEngine);

    public abstract SSLEngineResult unwrap(SslHandler sslHandler, ByteBuf byteBuf, int i, ByteBuf byteBuf2) throws SSLException;

    public /* synthetic */ SslHandler$SslEngineType(String str, int i, boolean z, ByteToMessageDecoder$Cumulator byteToMessageDecoder$Cumulator, SslHandler$1 sslHandler$1) {
        this(str, i, z, byteToMessageDecoder$Cumulator);
    }
}
