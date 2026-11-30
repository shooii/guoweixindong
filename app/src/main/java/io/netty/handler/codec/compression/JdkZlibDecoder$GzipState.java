package io.netty.handler.codec.compression;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public enum JdkZlibDecoder$GzipState {
    HEADER_START,
    HEADER_END,
    FLG_READ,
    XLEN_READ,
    SKIP_FNAME,
    SKIP_COMMENT,
    PROCESS_FHCRC,
    FOOTER_START
}
