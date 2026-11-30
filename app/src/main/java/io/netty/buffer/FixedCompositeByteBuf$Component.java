package io.netty.buffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class FixedCompositeByteBuf$Component extends WrappedByteBuf {
    private final int endOffset;
    private final int index;
    private final int offset;

    public FixedCompositeByteBuf$Component(int i, int i2, ByteBuf byteBuf) {
        super(byteBuf);
        this.index = i;
        this.offset = i2;
        this.endOffset = i2 + byteBuf.readableBytes();
    }

    public static /* synthetic */ int access$000(FixedCompositeByteBuf$Component fixedCompositeByteBuf$Component) {
        return fixedCompositeByteBuf$Component.offset;
    }

    public static /* synthetic */ int access$100(FixedCompositeByteBuf$Component fixedCompositeByteBuf$Component) {
        return fixedCompositeByteBuf$Component.endOffset;
    }

    public static /* synthetic */ int access$200(FixedCompositeByteBuf$Component fixedCompositeByteBuf$Component) {
        return fixedCompositeByteBuf$Component.index;
    }
}
