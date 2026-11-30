package io.netty.handler.codec.compression;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public /* synthetic */ class SnappyFrameDecoder$1 {
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$compression$SnappyFrameDecoder$ChunkType;

    static {
        int[] iArr = new int[SnappyFrameDecoder$ChunkType.values().length];
        $SwitchMap$io$netty$handler$codec$compression$SnappyFrameDecoder$ChunkType = iArr;
        try {
            iArr[SnappyFrameDecoder$ChunkType.STREAM_IDENTIFIER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$compression$SnappyFrameDecoder$ChunkType[SnappyFrameDecoder$ChunkType.RESERVED_SKIPPABLE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$compression$SnappyFrameDecoder$ChunkType[SnappyFrameDecoder$ChunkType.RESERVED_UNSKIPPABLE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$compression$SnappyFrameDecoder$ChunkType[SnappyFrameDecoder$ChunkType.UNCOMPRESSED_DATA.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$compression$SnappyFrameDecoder$ChunkType[SnappyFrameDecoder$ChunkType.COMPRESSED_DATA.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
