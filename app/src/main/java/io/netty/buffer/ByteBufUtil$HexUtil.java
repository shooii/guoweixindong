package io.netty.buffer;

import com.iflytek.sparkchain.utils.Encrypter;
import com.umeng.analytics.pro.bc;
import io.netty.channel.internal.ChannelUtils;
import io.netty.util.internal.MathUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ByteBufUtil$HexUtil {
    private static final char[] BYTE2CHAR = new char[bc.e];
    private static final char[] HEXDUMP_TABLE = new char[Encrypter.BUFFER_SIZE];
    private static final String[] HEXPADDING = new String[16];
    private static final String[] HEXDUMP_ROWPREFIXES = new String[ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD];
    private static final String[] BYTE2HEX = new String[bc.e];
    private static final String[] BYTEPADDING = new String[16];

    static {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        int i = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            char[] cArr2 = HEXDUMP_TABLE;
            int i3 = i2 << 1;
            cArr2[i3] = cArr[(i2 >>> 4) & 15];
            cArr2[i3 + 1] = cArr[i2 & 15];
        }
        int i4 = 0;
        while (true) {
            String[] strArr = HEXPADDING;
            if (i4 >= strArr.length) {
                break;
            }
            int length = strArr.length - i4;
            StringBuilder sb = new StringBuilder(length * 3);
            for (int i5 = 0; i5 < length; i5++) {
                sb.append("   ");
            }
            HEXPADDING[i4] = sb.toString();
            i4++;
        }
        int i6 = 0;
        while (true) {
            String[] strArr2 = HEXDUMP_ROWPREFIXES;
            if (i6 >= strArr2.length) {
                break;
            }
            StringBuilder sb2 = new StringBuilder(12);
            sb2.append(StringUtil.NEWLINE);
            sb2.append(Long.toHexString((((long) (i6 << 4)) & 4294967295L) | 4294967296L));
            sb2.setCharAt(sb2.length() - 9, '|');
            sb2.append('|');
            strArr2[i6] = sb2.toString();
            i6++;
        }
        int i7 = 0;
        while (true) {
            String[] strArr3 = BYTE2HEX;
            if (i7 >= strArr3.length) {
                break;
            }
            strArr3[i7] = " " + StringUtil.byteToHexStringPadded(i7);
            i7++;
        }
        int i8 = 0;
        while (true) {
            String[] strArr4 = BYTEPADDING;
            if (i8 >= strArr4.length) {
                break;
            }
            int length2 = strArr4.length - i8;
            StringBuilder sb3 = new StringBuilder(length2);
            for (int i9 = 0; i9 < length2; i9++) {
                sb3.append(' ');
            }
            BYTEPADDING[i8] = sb3.toString();
            i8++;
        }
        while (true) {
            char[] cArr3 = BYTE2CHAR;
            if (i >= cArr3.length) {
                return;
            }
            if (i <= 31 || i >= 127) {
                cArr3[i] = '.';
            } else {
                cArr3[i] = (char) i;
            }
            i++;
        }
    }

    private ByteBufUtil$HexUtil() {
    }

    public static /* synthetic */ String access$000(ByteBuf byteBuf, int i, int i2) {
        return hexDump(byteBuf, i, i2);
    }

    public static /* synthetic */ String access$100(byte[] bArr, int i, int i2) {
        return hexDump(bArr, i, i2);
    }

    public static /* synthetic */ String access$400(ByteBuf byteBuf, int i, int i2) {
        return prettyHexDump(byteBuf, i, i2);
    }

    public static /* synthetic */ void access$500(StringBuilder sb, ByteBuf byteBuf, int i, int i2) {
        appendPrettyHexDump(sb, byteBuf, i, i2);
    }

    private static void appendHexDumpRowPrefix(StringBuilder sb, int i, int i2) {
        String[] strArr = HEXDUMP_ROWPREFIXES;
        if (i < strArr.length) {
            sb.append(strArr[i]);
            return;
        }
        sb.append(StringUtil.NEWLINE);
        sb.append(Long.toHexString((((long) i2) & 4294967295L) | 4294967296L));
        sb.setCharAt(sb.length() - 9, '|');
        sb.append('|');
    }

    private static void appendPrettyHexDump(StringBuilder sb, ByteBuf byteBuf, int i, int i2) {
        if (MathUtil.isOutOfBounds(i, i2, byteBuf.capacity())) {
            ge.a("expected: 0 <= offset(", i, ") <= offset + length(", i2, ") <= buf.capacity(", byteBuf.capacity());
            return;
        }
        if (i2 == 0) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("         +-------------------------------------------------+");
        String str = StringUtil.NEWLINE;
        sb2.append(str);
        sb2.append("         |  0  1  2  3  4  5  6  7  8  9  a  b  c  d  e  f |");
        sb2.append(str);
        sb2.append("+--------+-------------------------------------------------+----------------+");
        sb.append(sb2.toString());
        int i3 = i2 >>> 4;
        int i4 = i2 & 15;
        for (int i5 = 0; i5 < i3; i5++) {
            int i6 = (i5 << 4) + i;
            appendHexDumpRowPrefix(sb, i5, i6);
            int i7 = i6 + 16;
            for (int i8 = i6; i8 < i7; i8++) {
                sb.append(BYTE2HEX[byteBuf.getUnsignedByte(i8)]);
            }
            sb.append(" |");
            while (i6 < i7) {
                sb.append(BYTE2CHAR[byteBuf.getUnsignedByte(i6)]);
                i6++;
            }
            sb.append('|');
        }
        if (i4 != 0) {
            int i9 = (i3 << 4) + i;
            appendHexDumpRowPrefix(sb, i3, i9);
            int i10 = i9 + i4;
            for (int i11 = i9; i11 < i10; i11++) {
                sb.append(BYTE2HEX[byteBuf.getUnsignedByte(i11)]);
            }
            sb.append(HEXPADDING[i4]);
            sb.append(" |");
            while (i9 < i10) {
                sb.append(BYTE2CHAR[byteBuf.getUnsignedByte(i9)]);
                i9++;
            }
            sb.append(BYTEPADDING[i4]);
            sb.append('|');
        }
        sb.append(StringUtil.NEWLINE + "+--------+-------------------------------------------------+----------------+");
    }

    private static String hexDump(ByteBuf byteBuf, int i, int i2) {
        ObjectUtil.checkPositiveOrZero(i2, "length");
        if (i2 == 0) {
            return "";
        }
        int i3 = i + i2;
        char[] cArr = new char[i2 << 1];
        int i4 = 0;
        while (i < i3) {
            System.arraycopy(HEXDUMP_TABLE, byteBuf.getUnsignedByte(i) << 1, cArr, i4, 2);
            i++;
            i4 += 2;
        }
        return new String(cArr);
    }

    private static String prettyHexDump(ByteBuf byteBuf, int i, int i2) {
        if (i2 == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(((i2 / 16) + ((i2 & 15) == 0 ? 0 : 1) + 4) * 80);
        appendPrettyHexDump(sb, byteBuf, i, i2);
        return sb.toString();
    }

    private static String hexDump(byte[] bArr, int i, int i2) {
        ObjectUtil.checkPositiveOrZero(i2, "length");
        if (i2 == 0) {
            return "";
        }
        int i3 = i + i2;
        char[] cArr = new char[i2 << 1];
        int i4 = 0;
        while (i < i3) {
            System.arraycopy(HEXDUMP_TABLE, (bArr[i] & 255) << 1, cArr, i4, 2);
            i++;
            i4 += 2;
        }
        return new String(cArr);
    }
}
