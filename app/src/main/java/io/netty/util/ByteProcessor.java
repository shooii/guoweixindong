package io.netty.util;

import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public interface ByteProcessor {
    public static final ByteProcessor FIND_NUL = new ByteProcessor$IndexOfProcessor((byte) 0);
    public static final ByteProcessor FIND_NON_NUL = new ByteProcessor$IndexNotOfProcessor((byte) 0);
    public static final ByteProcessor FIND_CR = new ByteProcessor$IndexOfProcessor(HttpConstants.CR);
    public static final ByteProcessor FIND_NON_CR = new ByteProcessor$IndexNotOfProcessor(HttpConstants.CR);
    public static final ByteProcessor FIND_LF = new ByteProcessor$IndexOfProcessor((byte) 10);
    public static final ByteProcessor FIND_NON_LF = new ByteProcessor$IndexNotOfProcessor((byte) 10);
    public static final ByteProcessor FIND_SEMI_COLON = new ByteProcessor$IndexOfProcessor(HttpConstants.SEMICOLON);
    public static final ByteProcessor FIND_COMMA = new ByteProcessor$IndexOfProcessor(HttpConstants.COMMA);
    public static final ByteProcessor FIND_ASCII_SPACE = new ByteProcessor$IndexOfProcessor((byte) 32);
    public static final ByteProcessor FIND_CRLF = new ByteProcessor$1();
    public static final ByteProcessor FIND_NON_CRLF = new ByteProcessor$2();
    public static final ByteProcessor FIND_LINEAR_WHITESPACE = new ByteProcessor$3();
    public static final ByteProcessor FIND_NON_LINEAR_WHITESPACE = new ByteProcessor$4();

    boolean process(byte b) throws Exception;
}
