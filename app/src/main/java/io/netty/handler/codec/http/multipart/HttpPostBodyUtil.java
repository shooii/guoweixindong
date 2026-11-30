package io.netty.handler.codec.http.multipart;

import io.netty.buffer.ByteBuf;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
final class HttpPostBodyUtil {
    public static final String DEFAULT_BINARY_CONTENT_TYPE = "application/octet-stream";
    public static final String DEFAULT_TEXT_CONTENT_TYPE = "text/plain";
    public static final int chunkSize = 8096;

    private HttpPostBodyUtil() {
    }

    public static int findDelimiter(ByteBuf byteBuf, int i, byte[] bArr, boolean z) {
        int iBytesBefore;
        int length = bArr.length;
        int i2 = byteBuf.readerIndex();
        int iWriterIndex = byteBuf.writerIndex() - i;
        loop0: while (true) {
            boolean z2 = true;
            while (z2 && length <= iWriterIndex && (iBytesBefore = byteBuf.bytesBefore(i, iWriterIndex, bArr[0])) >= 0) {
                i += iBytesBefore;
                iWriterIndex -= iBytesBefore;
                if (iWriterIndex >= length) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            z2 = false;
                            break;
                        }
                        if (byteBuf.getByte(i + i3) != bArr[i3]) {
                            i++;
                            iWriterIndex--;
                            z2 = true;
                            break;
                        }
                        i3++;
                    }
                }
                if (!z2) {
                    if (z && i > i2) {
                        if (byteBuf.getByte(i - 1) == 10) {
                            int i4 = i - 1;
                            i = (i4 <= i2 || byteBuf.getByte(i + (-2)) != 13) ? i4 : i - 2;
                        } else {
                            i++;
                            iWriterIndex--;
                        }
                    }
                    return i - i2;
                }
            }
            return -1;
        }
        return -1;
    }

    public static int findEndOfString(String str) {
        int length = str.length();
        while (length > 0 && Character.isWhitespace(str.charAt(length - 1))) {
            length--;
        }
        return length;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0015, code lost:
    
        r4 = 1;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0029 -> B:6:0x0012). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int findLastLineBreak(ByteBuf byteBuf, int i) {
        int i2;
        int iFindLineBreak;
        int iFindLineBreak2 = findLineBreak(byteBuf, i);
        if (iFindLineBreak2 < 0) {
            i2 = 0;
            if (iFindLineBreak2 > 0) {
            }
            return iFindLineBreak2 - i2;
        }
        if (byteBuf.getByte(i + iFindLineBreak2) != 13) {
            i2 = 1;
        }
        iFindLineBreak2 += i2;
        if (iFindLineBreak2 > 0 || (iFindLineBreak = findLineBreak(byteBuf, i + iFindLineBreak2)) < 0) {
            return iFindLineBreak2 - i2;
        }
        iFindLineBreak2 += iFindLineBreak;
        if (byteBuf.getByte(i + iFindLineBreak2) != 13) {
            i2 = 1;
        }
        iFindLineBreak2 += i2;
        if (iFindLineBreak2 > 0) {
        }
        return iFindLineBreak2 - i2;
        i2 = 2;
        iFindLineBreak2 += i2;
        if (iFindLineBreak2 > 0) {
        }
        return iFindLineBreak2 - i2;
    }

    public static int findLineBreak(ByteBuf byteBuf, int i) {
        int iBytesBefore = byteBuf.bytesBefore(i, byteBuf.readableBytes() - (i - byteBuf.readerIndex()), (byte) 10);
        if (iBytesBefore == -1) {
            return -1;
        }
        return (iBytesBefore <= 0 || byteBuf.getByte((i + iBytesBefore) + (-1)) != 13) ? iBytesBefore : iBytesBefore - 1;
    }

    public static int findNonWhitespace(String str, int i) {
        while (i < str.length() && Character.isWhitespace(str.charAt(i))) {
            i++;
        }
        return i;
    }
}
