package io.netty.handler.codec;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.util.AsciiString;
import io.netty.util.CharsetUtil;
import io.netty.util.internal.ObjectUtil;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class AsciiHeadersEncoder {
    private final ByteBuf buf;
    private final AsciiHeadersEncoder$NewlineType newlineType;
    private final AsciiHeadersEncoder$SeparatorType separatorType;

    public AsciiHeadersEncoder(ByteBuf byteBuf, AsciiHeadersEncoder$SeparatorType asciiHeadersEncoder$SeparatorType, AsciiHeadersEncoder$NewlineType asciiHeadersEncoder$NewlineType) {
        this.buf = (ByteBuf) ObjectUtil.checkNotNull(byteBuf, "buf");
        this.separatorType = (AsciiHeadersEncoder$SeparatorType) ObjectUtil.checkNotNull(asciiHeadersEncoder$SeparatorType, "separatorType");
        this.newlineType = (AsciiHeadersEncoder$NewlineType) ObjectUtil.checkNotNull(asciiHeadersEncoder$NewlineType, "newlineType");
    }

    private static void writeAscii(ByteBuf byteBuf, int i, CharSequence charSequence) {
        if (charSequence instanceof AsciiString) {
            ByteBufUtil.copy((AsciiString) charSequence, 0, byteBuf, i, charSequence.length());
        } else {
            byteBuf.setCharSequence(i, charSequence, CharsetUtil.US_ASCII);
        }
    }

    public void encode(Map$Entry<CharSequence, CharSequence> map$Entry) {
        int i;
        int i2;
        CharSequence key = map$Entry.getKey();
        CharSequence value = map$Entry.getValue();
        ByteBuf byteBuf = this.buf;
        int length = key.length();
        int length2 = value.length();
        int iWriterIndex = byteBuf.writerIndex();
        byteBuf.ensureWritable(length + length2 + 4);
        writeAscii(byteBuf, iWriterIndex, key);
        int i3 = iWriterIndex + length;
        int i4 = AsciiHeadersEncoder$1.$SwitchMap$io$netty$handler$codec$AsciiHeadersEncoder$SeparatorType[this.separatorType.ordinal()];
        if (i4 == 1) {
            byteBuf.setByte(i3, 58);
            i = i3 + 1;
        } else {
            if (i4 != 2) {
                nv3.a();
                return;
            }
            int i5 = i3 + 1;
            byteBuf.setByte(i3, 58);
            i = i3 + 2;
            byteBuf.setByte(i5, 32);
        }
        writeAscii(byteBuf, i, value);
        int i6 = i + length2;
        int i7 = AsciiHeadersEncoder$1.$SwitchMap$io$netty$handler$codec$AsciiHeadersEncoder$NewlineType[this.newlineType.ordinal()];
        if (i7 == 1) {
            byteBuf.setByte(i6, 10);
            i2 = i6 + 1;
        } else {
            if (i7 != 2) {
                nv3.a();
                return;
            }
            int i8 = i6 + 1;
            byteBuf.setByte(i6, 13);
            i2 = i6 + 2;
            byteBuf.setByte(i8, 10);
        }
        byteBuf.writerIndex(i2);
    }

    public AsciiHeadersEncoder(ByteBuf byteBuf) {
        this(byteBuf, AsciiHeadersEncoder$SeparatorType.COLON_SPACE, AsciiHeadersEncoder$NewlineType.CRLF);
    }
}
