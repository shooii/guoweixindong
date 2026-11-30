package io.netty.handler.codec.compression;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public enum Bzip2Decoder$State {
    INIT,
    INIT_BLOCK,
    INIT_BLOCK_PARAMS,
    RECEIVE_HUFFMAN_USED_MAP,
    RECEIVE_HUFFMAN_USED_BITMAPS,
    RECEIVE_SELECTORS_NUMBER,
    RECEIVE_SELECTORS,
    RECEIVE_HUFFMAN_LENGTH,
    DECODE_HUFFMAN_DATA,
    EOF
}
