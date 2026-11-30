package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.DecoderResult;
import io.netty.handler.codec.PrematureChannelClosureException;
import io.netty.util.AsciiString;
import io.netty.util.ByteProcessor;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class HttpObjectDecoder extends ByteToMessageDecoder {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final boolean DEFAULT_ALLOW_DUPLICATE_CONTENT_LENGTHS = false;
    public static final boolean DEFAULT_ALLOW_PARTIAL_CHUNKS = true;
    public static final boolean DEFAULT_CHUNKED_SUPPORTED = true;
    public static final int DEFAULT_INITIAL_BUFFER_SIZE = 128;
    public static final int DEFAULT_MAX_CHUNK_SIZE = 8192;
    public static final int DEFAULT_MAX_HEADER_SIZE = 8192;
    public static final int DEFAULT_MAX_INITIAL_LINE_LENGTH = 4096;
    public static final boolean DEFAULT_VALIDATE_HEADERS = true;
    private static final boolean[] ISO_CONTROL_OR_WHITESPACE;
    private static final boolean[] LATIN_WHITESPACE;
    private static final ByteProcessor SKIP_CONTROL_CHARS_BYTES;
    private static final boolean[] SP_LENIENT_BYTES;
    private final boolean allowDuplicateContentLengths;
    private final boolean allowPartialChunks;
    private long chunkSize;
    private final boolean chunkedSupported;
    private long contentLength;
    private HttpObjectDecoder$State currentState;
    private final HttpObjectDecoder$HeaderParser headerParser;
    private final HttpObjectDecoder$LineParser lineParser;
    private final int maxChunkSize;
    private HttpMessage message;
    private AsciiString name;
    private final ByteBuf parserScratchBuffer;
    private volatile boolean resetRequested;
    private LastHttpContent trailer;
    protected final boolean validateHeaders;
    private String value;

    static {
        boolean[] zArr = new boolean[256];
        SP_LENIENT_BYTES = zArr;
        zArr[160] = true;
        zArr[137] = true;
        zArr[139] = true;
        zArr[140] = true;
        zArr[141] = true;
        LATIN_WHITESPACE = new boolean[256];
        for (byte b = -128; b < 127; b = (byte) (b + 1)) {
            LATIN_WHITESPACE[b + 128] = Character.isWhitespace(b);
        }
        ISO_CONTROL_OR_WHITESPACE = new boolean[256];
        for (byte b2 = -128; b2 < 127; b2 = (byte) (b2 + 1)) {
            ISO_CONTROL_OR_WHITESPACE[b2 + 128] = Character.isISOControl(b2) || isWhitespace(b2);
        }
        SKIP_CONTROL_CHARS_BYTES = new HttpObjectDecoder$1();
    }

    public HttpObjectDecoder(int i, int i2, int i3, boolean z, boolean z2, int i4, boolean z3, boolean z4) {
        this.contentLength = Long.MIN_VALUE;
        this.currentState = HttpObjectDecoder$State.SKIP_CONTROL_CHARS;
        ObjectUtil.checkPositive(i, "maxInitialLineLength");
        ObjectUtil.checkPositive(i2, "maxHeaderSize");
        ObjectUtil.checkPositive(i3, "maxChunkSize");
        ByteBuf byteBufBuffer = Unpooled.buffer(i4);
        this.parserScratchBuffer = byteBufBuffer;
        this.lineParser = new HttpObjectDecoder$LineParser(this, byteBufBuffer, i);
        this.headerParser = new HttpObjectDecoder$HeaderParser(byteBufBuffer, i2);
        this.maxChunkSize = i3;
        this.chunkedSupported = z;
        this.validateHeaders = z2;
        this.allowDuplicateContentLengths = z3;
        this.allowPartialChunks = z4;
    }

    public static /* synthetic */ HttpObjectDecoder$State access$000(HttpObjectDecoder httpObjectDecoder) {
        return httpObjectDecoder.currentState;
    }

    public static /* synthetic */ HttpObjectDecoder$State access$002(HttpObjectDecoder httpObjectDecoder, HttpObjectDecoder$State httpObjectDecoder$State) {
        httpObjectDecoder.currentState = httpObjectDecoder$State;
        return httpObjectDecoder$State;
    }

    public static /* synthetic */ ByteProcessor access$100() {
        return SKIP_CONTROL_CHARS_BYTES;
    }

    public static /* synthetic */ boolean[] access$200() {
        return ISO_CONTROL_OR_WHITESPACE;
    }

    private long contentLength() {
        long j = this.contentLength;
        if (j != Long.MIN_VALUE) {
            return j;
        }
        long contentLength = HttpUtil.getContentLength(this.message, -1L);
        this.contentLength = contentLength;
        return contentLength;
    }

    private static int findEndOfString(byte[] bArr, int i, int i2) {
        for (int i3 = i2 - 1; i3 > i; i3--) {
            if (!isWhitespace(bArr[i3])) {
                return i3 + 1;
            }
        }
        return 0;
    }

    private static int findNonSPLenient(byte[] bArr, int i, int i2) {
        while (i < i2) {
            byte b = bArr[i];
            if (!isSPLenient(b)) {
                if (!isWhitespace(b)) {
                    return i;
                }
                xm5.a("Invalid separator");
                return 0;
            }
            i++;
        }
        return i2;
    }

    private static int findNonWhitespace(byte[] bArr, int i, int i2) {
        while (i < i2) {
            byte b = bArr[i];
            if (!isWhitespace(b)) {
                return i;
            }
            if (!isOWS(b)) {
                throw new IllegalArgumentException("Invalid separator, only a single space or horizontal tab allowed, but received a '" + ((int) b) + "' (0x" + Integer.toHexString(b) + ")");
            }
            i++;
        }
        return i2;
    }

    private static int findSPLenient(byte[] bArr, int i, int i2) {
        while (i < i2) {
            if (isSPLenient(bArr[i])) {
                return i;
            }
            i++;
        }
        return i2;
    }

    private static int getChunkSize(byte[] bArr, int i, int i2) {
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = i + i4;
            int iDecodeHexNibble = StringUtil.decodeHexNibble(bArr[i5]);
            if (iDecodeHexNibble == -1) {
                if (bArr[i5] == 59) {
                    break;
                }
                throw new NumberFormatException();
            }
            i3 = (i3 * 16) + iDecodeHexNibble;
        }
        return i3;
    }

    private HttpContent invalidChunk(ByteBuf byteBuf, Exception exc) {
        this.currentState = HttpObjectDecoder$State.BAD_MESSAGE;
        byteBuf.skipBytes(byteBuf.readableBytes());
        DefaultLastHttpContent defaultLastHttpContent = new DefaultLastHttpContent(Unpooled.EMPTY_BUFFER);
        defaultLastHttpContent.setDecoderResult(DecoderResult.failure(exc));
        this.message = null;
        this.trailer = null;
        return defaultLastHttpContent;
    }

    private HttpMessage invalidMessage(ByteBuf byteBuf, Exception exc) {
        this.currentState = HttpObjectDecoder$State.BAD_MESSAGE;
        byteBuf.skipBytes(byteBuf.readableBytes());
        HttpMessage httpMessageCreateInvalidMessage = this.message;
        if (httpMessageCreateInvalidMessage == null) {
            httpMessageCreateInvalidMessage = createInvalidMessage();
            this.message = httpMessageCreateInvalidMessage;
        }
        httpMessageCreateInvalidMessage.setDecoderResult(DecoderResult.failure(exc));
        HttpMessage httpMessage = this.message;
        this.message = null;
        return httpMessage;
    }

    private static boolean isOWS(byte b) {
        return b == 32 || b == 9;
    }

    private static boolean isSPLenient(byte b) {
        return SP_LENIENT_BYTES[b + 128];
    }

    private static boolean isWhitespace(byte b) {
        return LATIN_WHITESPACE[b + 128];
    }

    private static String langAsciiString(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return "";
        }
        if (i == 0) {
            return i2 == bArr.length ? new String(bArr, 0, 0, bArr.length) : new String(bArr, 0, 0, i2);
        }
        return new String(bArr, 0, i, i2);
    }

    private HttpObjectDecoder$State readHeaders(ByteBuf byteBuf) {
        HttpMessage httpMessage = this.message;
        HttpHeaders httpHeadersHeaders = httpMessage.headers();
        HttpObjectDecoder$HeaderParser httpObjectDecoder$HeaderParser = this.headerParser;
        ByteBuf byteBuf2 = httpObjectDecoder$HeaderParser.parse(byteBuf);
        if (byteBuf2 == null) {
            return null;
        }
        int i = byteBuf2.readableBytes();
        while (i > 0) {
            byte[] bArrArray = byteBuf2.array();
            int iArrayOffset = byteBuf2.arrayOffset() + byteBuf2.readerIndex();
            byte b = bArrArray[iArrayOffset];
            AsciiString asciiString = this.name;
            if (asciiString == null || !(b == 32 || b == 9)) {
                if (asciiString != null) {
                    httpHeadersHeaders.add(asciiString, this.value);
                }
                splitHeader(bArrArray, iArrayOffset, i);
            } else {
                String strTrim = langAsciiString(bArrArray, iArrayOffset, i).trim();
                this.value = this.value + ' ' + strTrim;
            }
            byteBuf2 = httpObjectDecoder$HeaderParser.parse(byteBuf);
            if (byteBuf2 == null) {
                return null;
            }
            i = byteBuf2.readableBytes();
        }
        AsciiString asciiString2 = this.name;
        if (asciiString2 != null) {
            httpHeadersHeaders.add(asciiString2, this.value);
        }
        this.name = null;
        this.value = null;
        httpMessage.setDecoderResult(new HttpMessageDecoderResult(this.lineParser.size, httpObjectDecoder$HeaderParser.size));
        AsciiString asciiString3 = HttpHeaderNames.CONTENT_LENGTH;
        List<String> all = httpHeadersHeaders.getAll(asciiString3);
        if (!all.isEmpty()) {
            HttpVersion httpVersionProtocolVersion = httpMessage.protocolVersion();
            long jNormalizeAndGetContentLength = HttpUtil.normalizeAndGetContentLength(all, httpVersionProtocolVersion.majorVersion() < 1 || (httpVersionProtocolVersion.majorVersion() == 1 && httpVersionProtocolVersion.minorVersion() == 0), this.allowDuplicateContentLengths);
            this.contentLength = jNormalizeAndGetContentLength;
            if (jNormalizeAndGetContentLength != -1) {
                String strTrim2 = all.get(0).trim();
                if (all.size() > 1 || !strTrim2.equals(Long.toString(this.contentLength))) {
                    httpHeadersHeaders.set(asciiString3, Long.valueOf(this.contentLength));
                }
            }
        }
        if (isContentAlwaysEmpty(httpMessage)) {
            HttpUtil.setTransferEncodingChunked(httpMessage, false);
            return HttpObjectDecoder$State.SKIP_CONTROL_CHARS;
        }
        if (!HttpUtil.isTransferEncodingChunked(httpMessage)) {
            return contentLength() >= 0 ? HttpObjectDecoder$State.READ_FIXED_LENGTH_CONTENT : HttpObjectDecoder$State.READ_VARIABLE_LENGTH_CONTENT;
        }
        if (!all.isEmpty() && httpMessage.protocolVersion() == HttpVersion.HTTP_1_1) {
            handleTransferEncodingChunkedWithContentLength(httpMessage);
        }
        return HttpObjectDecoder$State.READ_CHUNK_SIZE;
    }

    private LastHttpContent readTrailingHeaders(ByteBuf byteBuf) {
        HttpObjectDecoder$HeaderParser httpObjectDecoder$HeaderParser = this.headerParser;
        ByteBuf byteBuf2 = httpObjectDecoder$HeaderParser.parse(byteBuf);
        if (byteBuf2 == null) {
            return null;
        }
        LastHttpContent defaultLastHttpContent = this.trailer;
        int i = byteBuf2.readableBytes();
        if (i == 0 && defaultLastHttpContent == null) {
            return LastHttpContent.EMPTY_LAST_CONTENT;
        }
        if (defaultLastHttpContent == null) {
            defaultLastHttpContent = new DefaultLastHttpContent(Unpooled.EMPTY_BUFFER, this.validateHeaders);
            this.trailer = defaultLastHttpContent;
        }
        AsciiString asciiString = null;
        while (i > 0) {
            byte[] bArrArray = byteBuf2.array();
            int iArrayOffset = byteBuf2.arrayOffset() + byteBuf2.readerIndex();
            byte b = bArrArray[iArrayOffset];
            if (asciiString == null || !(b == 32 || b == 9)) {
                splitHeader(bArrArray, iArrayOffset, i);
                AsciiString asciiString2 = this.name;
                if (!HttpHeaderNames.CONTENT_LENGTH.contentEqualsIgnoreCase(asciiString2) && !HttpHeaderNames.TRANSFER_ENCODING.contentEqualsIgnoreCase(asciiString2) && !HttpHeaderNames.TRAILER.contentEqualsIgnoreCase(asciiString2)) {
                    defaultLastHttpContent.trailingHeaders().add(asciiString2, this.value);
                }
                asciiString = this.name;
                this.name = null;
                this.value = null;
            } else {
                List<String> all = defaultLastHttpContent.trailingHeaders().getAll(asciiString);
                if (!all.isEmpty()) {
                    int size = all.size() - 1;
                    String strTrim = langAsciiString(bArrArray, iArrayOffset, byteBuf2.readableBytes()).trim();
                    all.set(size, all.get(size) + strTrim);
                }
            }
            byteBuf2 = httpObjectDecoder$HeaderParser.parse(byteBuf);
            if (byteBuf2 == null) {
                return null;
            }
            i = byteBuf2.readableBytes();
        }
        this.trailer = null;
        return defaultLastHttpContent;
    }

    private void resetNow() {
        HttpResponse httpResponse;
        HttpMessage httpMessage = this.message;
        this.message = null;
        this.name = null;
        this.value = null;
        this.contentLength = Long.MIN_VALUE;
        this.lineParser.reset();
        this.headerParser.reset();
        this.trailer = null;
        if (!isDecodingRequest() && (httpResponse = (HttpResponse) httpMessage) != null && isSwitchingToNonHttp1Protocol(httpResponse)) {
            this.currentState = HttpObjectDecoder$State.UPGRADED;
        } else {
            this.resetRequested = false;
            this.currentState = HttpObjectDecoder$State.SKIP_CONTROL_CHARS;
        }
    }

    private void splitHeader(byte[] bArr, int i, int i2) {
        byte b;
        int i3 = i2 + i;
        int iFindNonWhitespace = findNonWhitespace(bArr, i, i3);
        boolean zIsDecodingRequest = isDecodingRequest();
        int i4 = iFindNonWhitespace;
        while (i4 < i3 && (b = bArr[i4]) != 58 && (zIsDecodingRequest || !isOWS(b))) {
            i4++;
        }
        if (i4 == i3) {
            xm5.a("No colon found");
            return;
        }
        int i5 = i4;
        while (i5 < i3) {
            if (bArr[i5] == 58) {
                i5++;
                break;
            }
            i5++;
        }
        this.name = splitHeaderName(bArr, iFindNonWhitespace, i4 - iFindNonWhitespace);
        int iFindNonWhitespace2 = findNonWhitespace(bArr, i5, i3);
        if (iFindNonWhitespace2 == i3) {
            this.value = "";
        } else {
            this.value = langAsciiString(bArr, iFindNonWhitespace2, findEndOfString(bArr, i, i3) - iFindNonWhitespace2);
        }
    }

    private String[] splitInitialLine(ByteBuf byteBuf) {
        byte[] bArrArray = byteBuf.array();
        int iArrayOffset = byteBuf.arrayOffset() + byteBuf.readerIndex();
        int i = byteBuf.readableBytes() + iArrayOffset;
        int iFindNonSPLenient = findNonSPLenient(bArrArray, iArrayOffset, i);
        int iFindSPLenient = findSPLenient(bArrArray, iFindNonSPLenient, i);
        int iFindNonSPLenient2 = findNonSPLenient(bArrArray, iFindSPLenient, i);
        int iFindSPLenient2 = findSPLenient(bArrArray, iFindNonSPLenient2, i);
        int iFindNonSPLenient3 = findNonSPLenient(bArrArray, iFindSPLenient2, i);
        int iFindEndOfString = findEndOfString(bArrArray, Math.max(iFindNonSPLenient3 - 1, iArrayOffset), i);
        return new String[]{splitFirstWordInitialLine(bArrArray, iFindNonSPLenient, iFindSPLenient - iFindNonSPLenient), splitSecondWordInitialLine(bArrArray, iFindNonSPLenient2, iFindSPLenient2 - iFindNonSPLenient2), iFindNonSPLenient3 < iFindEndOfString ? splitThirdWordInitialLine(bArrArray, iFindNonSPLenient3, iFindEndOfString - iFindNonSPLenient3) : ""};
    }

    public abstract HttpMessage createInvalidMessage();

    public abstract HttpMessage createMessage(String[] strArr) throws Exception;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x0197 A[Catch: Exception -> 0x0171, TryCatch #3 {Exception -> 0x0171, blocks: (B:74:0x0147, B:77:0x014e, B:81:0x015c, B:85:0x016a, B:90:0x0173, B:92:0x017c, B:94:0x017f, B:96:0x018d, B:98:0x0191, B:100:0x0197, B:101:0x019e, B:102:0x019f), top: B:114:0x0147 }] */
    /* JADX WARN: Code duplicated, block: B:102:0x019f A[Catch: Exception -> 0x0171, TRY_LEAVE, TryCatch #3 {Exception -> 0x0171, blocks: (B:74:0x0147, B:77:0x014e, B:81:0x015c, B:85:0x016a, B:90:0x0173, B:92:0x017c, B:94:0x017f, B:96:0x018d, B:98:0x0191, B:100:0x0197, B:101:0x019e, B:102:0x019f), top: B:114:0x0147 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x011c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0104  */
    /* JADX WARN: Code duplicated, block: B:62:0x0112  */
    /* JADX WARN: Code duplicated, block: B:65:0x0122 A[LOOP:0: B:61:0x0110->B:65:0x0122, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:76:0x014d  */
    /* JADX WARN: Code duplicated, block: B:77:0x014e A[Catch: Exception -> 0x0171, TryCatch #3 {Exception -> 0x0171, blocks: (B:74:0x0147, B:77:0x014e, B:81:0x015c, B:85:0x016a, B:90:0x0173, B:92:0x017c, B:94:0x017f, B:96:0x018d, B:98:0x0191, B:100:0x0197, B:101:0x019e, B:102:0x019f), top: B:114:0x0147 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0159  */
    /* JADX WARN: Code duplicated, block: B:81:0x015c A[Catch: Exception -> 0x0171, TryCatch #3 {Exception -> 0x0171, blocks: (B:74:0x0147, B:77:0x014e, B:81:0x015c, B:85:0x016a, B:90:0x0173, B:92:0x017c, B:94:0x017f, B:96:0x018d, B:98:0x0191, B:100:0x0197, B:101:0x019e, B:102:0x019f), top: B:114:0x0147 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x017c A[Catch: Exception -> 0x0171, TryCatch #3 {Exception -> 0x0171, blocks: (B:74:0x0147, B:77:0x014e, B:81:0x015c, B:85:0x016a, B:90:0x0173, B:92:0x017c, B:94:0x017f, B:96:0x018d, B:98:0x0191, B:100:0x0197, B:101:0x019e, B:102:0x019f), top: B:114:0x0147 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x018d A[Catch: Exception -> 0x0171, TryCatch #3 {Exception -> 0x0171, blocks: (B:74:0x0147, B:77:0x014e, B:81:0x015c, B:85:0x016a, B:90:0x0173, B:92:0x017c, B:94:0x017f, B:96:0x018d, B:98:0x0191, B:100:0x0197, B:101:0x019e, B:102:0x019f), top: B:114:0x0147 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0191 A[Catch: Exception -> 0x0171, TryCatch #3 {Exception -> 0x0171, blocks: (B:74:0x0147, B:77:0x014e, B:81:0x015c, B:85:0x016a, B:90:0x0173, B:92:0x017c, B:94:0x017f, B:96:0x018d, B:98:0x0191, B:100:0x0197, B:101:0x019e, B:102:0x019f), top: B:114:0x0147 }] */
    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        HttpObjectDecoder$State headers;
        int i;
        long jContentLength;
        int iWriterIndex;
        int i2;
        int i3;
        int iMin;
        if (this.resetRequested) {
            resetNow();
        }
        int[] iArr = HttpObjectDecoder$2.$SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State;
        switch (iArr[this.currentState.ordinal()]) {
            case 1:
            case 3:
                try {
                    ByteBuf byteBuf2 = this.lineParser.parse(byteBuf);
                    if (byteBuf2 == null) {
                        return;
                    }
                    this.message = createMessage(splitInitialLine(byteBuf2));
                    this.currentState = HttpObjectDecoder$State.READ_HEADER;
                    try {
                        headers = readHeaders(byteBuf);
                        if (headers == null) {
                            return;
                        }
                        this.currentState = headers;
                        i = iArr[headers.ordinal()];
                        if (i != 1) {
                            list.add(this.message);
                            list.add(LastHttpContent.EMPTY_LAST_CONTENT);
                            resetNow();
                            return;
                        }
                        if (i != 2) {
                            if (this.chunkedSupported) {
                                throw new IllegalArgumentException("Chunked messages not supported");
                            }
                            list.add(this.message);
                            return;
                        }
                        jContentLength = contentLength();
                        if (jContentLength != 0 && (jContentLength != -1 || !isDecodingRequest())) {
                            list.add(this.message);
                            if (headers == HttpObjectDecoder$State.READ_FIXED_LENGTH_CONTENT) {
                                this.chunkSize = jContentLength;
                                return;
                            }
                            return;
                        }
                        list.add(this.message);
                        list.add(LastHttpContent.EMPTY_LAST_CONTENT);
                        resetNow();
                        return;
                    } catch (Exception e) {
                        list.add(invalidMessage(byteBuf, e));
                        return;
                    }
                } catch (Exception e2) {
                    list.add(invalidMessage(byteBuf, e2));
                    return;
                }
            case 2:
                try {
                    ByteBuf byteBuf3 = this.lineParser.parse(byteBuf);
                    if (byteBuf3 == null) {
                        return;
                    }
                    int chunkSize = getChunkSize(byteBuf3.array(), byteBuf3.arrayOffset() + byteBuf3.readerIndex(), byteBuf3.readableBytes());
                    this.chunkSize = chunkSize;
                    if (chunkSize == 0) {
                        this.currentState = HttpObjectDecoder$State.READ_CHUNK_FOOTER;
                        return;
                    }
                    this.currentState = HttpObjectDecoder$State.READ_CHUNKED_CONTENT;
                    int iMin2 = Math.min((int) this.chunkSize, this.maxChunkSize);
                    if ((!this.allowPartialChunks || byteBuf.readableBytes() >= iMin2) && (iMin = Math.min(iMin2, byteBuf.readableBytes())) != 0) {
                        DefaultHttpContent defaultHttpContent = new DefaultHttpContent(byteBuf.readRetainedSlice(iMin));
                        this.chunkSize -= (long) iMin;
                        list.add(defaultHttpContent);
                        if (this.chunkSize != 0) {
                            return;
                        }
                        this.currentState = HttpObjectDecoder$State.READ_CHUNK_DELIMITER;
                        iWriterIndex = byteBuf.writerIndex();
                        i2 = byteBuf.readerIndex();
                        while (iWriterIndex > i2) {
                            i3 = i2 + 1;
                            if (byteBuf.getByte(i2) == 10) {
                                this.currentState = HttpObjectDecoder$State.READ_CHUNK_SIZE;
                                i2 = i3;
                                byteBuf.readerIndex(i2);
                                return;
                            }
                            i2 = i3;
                        }
                        byteBuf.readerIndex(i2);
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    list.add(invalidChunk(byteBuf, e3));
                    return;
                }
            case 4:
                headers = readHeaders(byteBuf);
                if (headers == null) {
                    return;
                }
                this.currentState = headers;
                i = iArr[headers.ordinal()];
                if (i != 1) {
                    list.add(this.message);
                    list.add(LastHttpContent.EMPTY_LAST_CONTENT);
                    resetNow();
                    return;
                }
                if (i != 2) {
                    if (this.chunkedSupported) {
                        throw new IllegalArgumentException("Chunked messages not supported");
                    }
                    list.add(this.message);
                    return;
                }
                jContentLength = contentLength();
                if (jContentLength != 0) {
                    list.add(this.message);
                    if (headers == HttpObjectDecoder$State.READ_FIXED_LENGTH_CONTENT) {
                        this.chunkSize = jContentLength;
                        return;
                    }
                    return;
                }
                list.add(this.message);
                list.add(LastHttpContent.EMPTY_LAST_CONTENT);
                resetNow();
                return;
            case 5:
                int iMin3 = Math.min(byteBuf.readableBytes(), this.maxChunkSize);
                if (iMin3 > 0) {
                    list.add(new DefaultHttpContent(byteBuf.readRetainedSlice(iMin3)));
                    return;
                }
                return;
            case 6:
                int i4 = byteBuf.readableBytes();
                if (i4 == 0) {
                    return;
                }
                int iMin4 = Math.min(i4, this.maxChunkSize);
                long j = iMin4;
                long j2 = this.chunkSize;
                if (j > j2) {
                    iMin4 = (int) j2;
                }
                ByteBuf retainedSlice = byteBuf.readRetainedSlice(iMin4);
                long j3 = this.chunkSize - ((long) iMin4);
                this.chunkSize = j3;
                if (j3 != 0) {
                    list.add(new DefaultHttpContent(retainedSlice));
                    return;
                } else {
                    list.add(new DefaultLastHttpContent(retainedSlice, this.validateHeaders));
                    resetNow();
                    return;
                }
            case 7:
                int iMin5 = Math.min((int) this.chunkSize, this.maxChunkSize);
                if (this.allowPartialChunks) {
                    break;
                }
                DefaultHttpContent defaultHttpContent2 = new DefaultHttpContent(byteBuf.readRetainedSlice(iMin));
                this.chunkSize -= (long) iMin;
                list.add(defaultHttpContent2);
                if (this.chunkSize != 0) {
                    return;
                }
                this.currentState = HttpObjectDecoder$State.READ_CHUNK_DELIMITER;
                iWriterIndex = byteBuf.writerIndex();
                i2 = byteBuf.readerIndex();
                while (iWriterIndex > i2) {
                    i3 = i2 + 1;
                    if (byteBuf.getByte(i2) == 10) {
                        this.currentState = HttpObjectDecoder$State.READ_CHUNK_SIZE;
                        i2 = i3;
                        byteBuf.readerIndex(i2);
                        return;
                    }
                    i2 = i3;
                }
                byteBuf.readerIndex(i2);
                return;
            case 8:
                iWriterIndex = byteBuf.writerIndex();
                i2 = byteBuf.readerIndex();
                while (iWriterIndex > i2) {
                    i3 = i2 + 1;
                    if (byteBuf.getByte(i2) == 10) {
                        this.currentState = HttpObjectDecoder$State.READ_CHUNK_SIZE;
                        i2 = i3;
                        byteBuf.readerIndex(i2);
                        return;
                    }
                    i2 = i3;
                }
                byteBuf.readerIndex(i2);
                return;
            case 9:
                try {
                    LastHttpContent trailingHeaders = readTrailingHeaders(byteBuf);
                    if (trailingHeaders == null) {
                        return;
                    }
                    list.add(trailingHeaders);
                    resetNow();
                    return;
                } catch (Exception e4) {
                    list.add(invalidChunk(byteBuf, e4));
                    return;
                }
            case 10:
                byteBuf.skipBytes(byteBuf.readableBytes());
                return;
            case 11:
                int i5 = byteBuf.readableBytes();
                if (i5 > 0) {
                    list.add(byteBuf.readBytes(i5));
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public void decodeLast(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        super.decodeLast(channelHandlerContext, byteBuf, list);
        if (this.resetRequested) {
            resetNow();
        }
        HttpMessage httpMessage = this.message;
        if (httpMessage != null) {
            boolean zIsTransferEncodingChunked = HttpUtil.isTransferEncodingChunked(httpMessage);
            if (this.currentState == HttpObjectDecoder$State.READ_VARIABLE_LENGTH_CONTENT && !byteBuf.isReadable() && !zIsTransferEncodingChunked) {
                list.add(LastHttpContent.EMPTY_LAST_CONTENT);
                resetNow();
            } else {
                if (this.currentState == HttpObjectDecoder$State.READ_HEADER) {
                    list.add(invalidMessage(Unpooled.EMPTY_BUFFER, new PrematureChannelClosureException("Connection closed before received headers")));
                    resetNow();
                    return;
                }
                if (!isDecodingRequest() && !zIsTransferEncodingChunked && contentLength() <= 0) {
                    list.add(LastHttpContent.EMPTY_LAST_CONTENT);
                }
                resetNow();
            }
        }
    }

    public void handleTransferEncodingChunkedWithContentLength(HttpMessage httpMessage) {
        httpMessage.headers().remove(HttpHeaderNames.CONTENT_LENGTH);
        this.contentLength = Long.MIN_VALUE;
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public void handlerRemoved0(ChannelHandlerContext channelHandlerContext) throws Exception {
        try {
            this.parserScratchBuffer.release();
        } finally {
            super.handlerRemoved0(channelHandlerContext);
        }
    }

    public boolean isContentAlwaysEmpty(HttpMessage httpMessage) {
        if (!(httpMessage instanceof HttpResponse)) {
            return false;
        }
        HttpResponse httpResponse = (HttpResponse) httpMessage;
        HttpResponseStatus httpResponseStatusStatus = httpResponse.status();
        int iCode = httpResponseStatusStatus.code();
        if (httpResponseStatusStatus.codeClass() == HttpStatusClass.INFORMATIONAL) {
            return (iCode == 101 && !httpResponse.headers().contains(HttpHeaderNames.SEC_WEBSOCKET_ACCEPT) && httpResponse.headers().contains((CharSequence) HttpHeaderNames.UPGRADE, (CharSequence) HttpHeaderValues.WEBSOCKET, true)) ? false : true;
        }
        return iCode == 204 || iCode == 304;
    }

    public abstract boolean isDecodingRequest();

    public boolean isSwitchingToNonHttp1Protocol(HttpResponse httpResponse) {
        if (httpResponse.status().code() != HttpResponseStatus.SWITCHING_PROTOCOLS.code()) {
            return false;
        }
        String str = httpResponse.headers().get(HttpHeaderNames.UPGRADE);
        if (str != null) {
            return (str.contains(HttpVersion.HTTP_1_0.text()) || str.contains(HttpVersion.HTTP_1_1.text())) ? false : true;
        }
        return true;
    }

    public void reset() {
        this.resetRequested = true;
    }

    public String splitFirstWordInitialLine(byte[] bArr, int i, int i2) {
        return langAsciiString(bArr, i, i2);
    }

    public AsciiString splitHeaderName(byte[] bArr, int i, int i2) {
        return new AsciiString(bArr, i, i2, true);
    }

    public String splitSecondWordInitialLine(byte[] bArr, int i, int i2) {
        return langAsciiString(bArr, i, i2);
    }

    public String splitThirdWordInitialLine(byte[] bArr, int i, int i2) {
        return langAsciiString(bArr, i, i2);
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder, io.netty.channel.ChannelInboundHandlerAdapter
    public void userEventTriggered(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        int i;
        if ((obj instanceof HttpExpectationFailedEvent) && ((i = HttpObjectDecoder$2.$SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State[this.currentState.ordinal()]) == 2 || i == 5 || i == 6)) {
            reset();
        }
        super.userEventTriggered(channelHandlerContext, obj);
    }

    public HttpObjectDecoder(int i, int i2, int i3, boolean z) {
        this(i, i2, i3, z, true);
    }

    public HttpObjectDecoder(int i, int i2, int i3, boolean z, boolean z2) {
        this(i, i2, i3, z, z2, 128);
    }

    public HttpObjectDecoder(int i, int i2, int i3, boolean z, boolean z2, int i4) {
        this(i, i2, i3, z, z2, i4, false);
    }

    public HttpObjectDecoder(int i, int i2, int i3, boolean z, boolean z2, int i4, boolean z3) {
        this(i, i2, i3, z, z2, i4, z3, true);
    }

    public HttpObjectDecoder() {
        this(4096, 8192, 8192, true);
    }
}
