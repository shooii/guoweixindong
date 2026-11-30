package io.netty.buffer;

import io.netty.util.ByteProcessor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@Deprecated
public interface ByteBufProcessor extends ByteProcessor {

    @Deprecated
    public static final ByteBufProcessor FIND_NUL = new ByteBufProcessor$1();

    @Deprecated
    public static final ByteBufProcessor FIND_NON_NUL = new ByteBufProcessor$2();

    @Deprecated
    public static final ByteBufProcessor FIND_CR = new ByteBufProcessor$3();

    @Deprecated
    public static final ByteBufProcessor FIND_NON_CR = new ByteBufProcessor$4();

    @Deprecated
    public static final ByteBufProcessor FIND_LF = new ByteBufProcessor$5();

    @Deprecated
    public static final ByteBufProcessor FIND_NON_LF = new ByteBufProcessor$6();

    @Deprecated
    public static final ByteBufProcessor FIND_CRLF = new ByteBufProcessor$7();

    @Deprecated
    public static final ByteBufProcessor FIND_NON_CRLF = new ByteBufProcessor$8();

    @Deprecated
    public static final ByteBufProcessor FIND_LINEAR_WHITESPACE = new ByteBufProcessor$9();

    @Deprecated
    public static final ByteBufProcessor FIND_NON_LINEAR_WHITESPACE = new ByteBufProcessor$10();
}
