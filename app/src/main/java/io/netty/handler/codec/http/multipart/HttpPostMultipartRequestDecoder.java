package io.netty.handler.codec.http.multipart;

import defpackage.p42;
import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.http.HttpContent;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaderValues;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpRequest;
import io.netty.handler.codec.http.LastHttpContent;
import io.netty.handler.codec.http.QueryStringDecoder;
import io.netty.util.AsciiString;
import io.netty.util.CharsetUtil;
import io.netty.util.internal.InternalThreadLocalMap;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.IllegalCharsetNameException;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class HttpPostMultipartRequestDecoder implements InterfaceHttpPostRequestDecoder {
    private static final String FILENAME_ENCODED = HttpHeaderValues.FILENAME.toString() + '*';
    private final List<InterfaceHttpData> bodyListHttpData;
    private int bodyListHttpDataRank;
    private final Map<String, List<InterfaceHttpData>> bodyMapHttpData;
    private Charset charset;
    private Attribute currentAttribute;
    private Map<CharSequence, Attribute> currentFieldAttributes;
    private FileUpload currentFileUpload;
    private HttpPostRequestDecoder$MultiPartStatus currentStatus;
    private boolean destroyed;
    private int discardThreshold;
    private final HttpDataFactory factory;
    private boolean isLastChunk;
    private final String multipartDataBoundary;
    private String multipartMixedBoundary;
    private final HttpRequest request;
    private ByteBuf undecodedChunk;

    public HttpPostMultipartRequestDecoder(HttpDataFactory httpDataFactory, HttpRequest httpRequest, Charset charset) {
        String str;
        this.bodyListHttpData = new ArrayList();
        this.bodyMapHttpData = new TreeMap(CaseIgnoringComparator.INSTANCE);
        this.currentStatus = HttpPostRequestDecoder$MultiPartStatus.NOTSTARTED;
        this.discardThreshold = 10485760;
        HttpRequest httpRequest2 = (HttpRequest) ObjectUtil.checkNotNull(httpRequest, "request");
        this.request = httpRequest2;
        this.charset = (Charset) ObjectUtil.checkNotNull(charset, "charset");
        this.factory = (HttpDataFactory) ObjectUtil.checkNotNull(httpDataFactory, "factory");
        HttpHeaders httpHeadersHeaders = httpRequest2.headers();
        AsciiString asciiString = HttpHeaderNames.CONTENT_TYPE;
        String str2 = httpHeadersHeaders.get(asciiString);
        if (str2 == null) {
            throw new HttpPostRequestDecoder$ErrorDataDecoderException("No '" + ((Object) asciiString) + "' header present.");
        }
        String[] multipartDataBoundary = HttpPostRequestDecoder.getMultipartDataBoundary(str2);
        if (multipartDataBoundary != null) {
            this.multipartDataBoundary = multipartDataBoundary[0];
            if (multipartDataBoundary.length > 1 && (str = multipartDataBoundary[1]) != null) {
                try {
                    this.charset = Charset.forName(str);
                } catch (IllegalCharsetNameException e) {
                    p42.a(e);
                    throw null;
                }
            }
        } else {
            this.multipartDataBoundary = null;
        }
        this.currentStatus = HttpPostRequestDecoder$MultiPartStatus.HEADERDELIMITER;
        try {
            if (httpRequest instanceof HttpContent) {
                offer((HttpContent) httpRequest);
            } else {
                parseBody();
            }
        } catch (Throwable th) {
            destroy();
            PlatformDependent.throwException(th);
        }
    }

    private void checkDestroyed() {
        if (this.destroyed) {
            uk5.a(HttpPostMultipartRequestDecoder.class.getSimpleName().concat(" was destroyed already"));
        }
    }

    private void cleanMixedAttributes() {
        this.currentFieldAttributes.remove(HttpHeaderValues.CHARSET);
        this.currentFieldAttributes.remove(HttpHeaderNames.CONTENT_LENGTH);
        this.currentFieldAttributes.remove(HttpHeaderNames.CONTENT_TRANSFER_ENCODING);
        this.currentFieldAttributes.remove(HttpHeaderNames.CONTENT_TYPE);
        this.currentFieldAttributes.remove(HttpHeaderValues.FILENAME);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002c  */
    private static String cleanString(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\t') {
                sb.append(' ');
            } else if (cCharAt != '\"') {
                if (cCharAt == ',' || cCharAt == '=' || cCharAt == ':' || cCharAt == ';') {
                    sb.append(' ');
                } else {
                    sb.append(cCharAt);
                }
            }
        }
        return sb.toString().trim();
    }

    private InterfaceHttpData decodeMultipart(HttpPostRequestDecoder$MultiPartStatus httpPostRequestDecoder$MultiPartStatus) {
        Charset charsetForName;
        long j;
        Attribute attributeCreateAttribute;
        switch (HttpPostMultipartRequestDecoder$1.$SwitchMap$io$netty$handler$codec$http$multipart$HttpPostRequestDecoder$MultiPartStatus[httpPostRequestDecoder$MultiPartStatus.ordinal()]) {
            case 1:
                throw new HttpPostRequestDecoder$ErrorDataDecoderException("Should not be called with the current getStatus");
            case 2:
                throw new HttpPostRequestDecoder$ErrorDataDecoderException("Should not be called with the current getStatus");
            case 3:
                return findMultipartDelimiter(this.multipartDataBoundary, HttpPostRequestDecoder$MultiPartStatus.DISPOSITION, HttpPostRequestDecoder$MultiPartStatus.PREEPILOGUE);
            case 4:
                return findMultipartDisposition();
            case 5:
                Attribute attribute = this.currentFieldAttributes.get(HttpHeaderValues.CHARSET);
                if (attribute != null) {
                    try {
                        charsetForName = Charset.forName(attribute.getValue());
                    } catch (IOException e) {
                        p42.a(e);
                        return null;
                    } catch (UnsupportedCharsetException e2) {
                        p42.a(e2);
                        return null;
                    }
                    break;
                } else {
                    charsetForName = null;
                }
                Attribute attribute2 = this.currentFieldAttributes.get(HttpHeaderValues.NAME);
                if (this.currentAttribute == null) {
                    Attribute attribute3 = this.currentFieldAttributes.get(HttpHeaderNames.CONTENT_LENGTH);
                    if (attribute3 != null) {
                        try {
                            j = Long.parseLong(attribute3.getValue());
                        } catch (IOException e3) {
                            p42.a(e3);
                            return null;
                        } catch (NumberFormatException unused) {
                            j = 0;
                        }
                    } else {
                        j = 0;
                    }
                    HttpDataFactory httpDataFactory = this.factory;
                    try {
                        if (j > 0) {
                            attributeCreateAttribute = httpDataFactory.createAttribute(this.request, cleanString(attribute2.getValue()), j);
                            this.currentAttribute = attributeCreateAttribute;
                        } else {
                            attributeCreateAttribute = httpDataFactory.createAttribute(this.request, cleanString(attribute2.getValue()));
                            this.currentAttribute = attributeCreateAttribute;
                        }
                        if (charsetForName != null) {
                            attributeCreateAttribute.setCharset(charsetForName);
                        }
                    } catch (IOException e4) {
                        p42.a(e4);
                        return null;
                    } catch (IllegalArgumentException e5) {
                        p42.a(e5);
                        return null;
                    } catch (NullPointerException e6) {
                        p42.a(e6);
                        return null;
                    }
                    break;
                }
                if (!loadDataMultipartOptimized(this.undecodedChunk, this.multipartDataBoundary, this.currentAttribute)) {
                    return null;
                }
                Attribute attribute4 = this.currentAttribute;
                this.currentAttribute = null;
                this.currentFieldAttributes = null;
                this.currentStatus = HttpPostRequestDecoder$MultiPartStatus.HEADERDELIMITER;
                return attribute4;
            case 6:
                return getFileUpload(this.multipartDataBoundary);
            case 7:
                return findMultipartDelimiter(this.multipartMixedBoundary, HttpPostRequestDecoder$MultiPartStatus.MIXEDDISPOSITION, HttpPostRequestDecoder$MultiPartStatus.HEADERDELIMITER);
            case 8:
                return findMultipartDisposition();
            case 9:
                return getFileUpload(this.multipartMixedBoundary);
            case 10:
            case 11:
                return null;
            default:
                throw new HttpPostRequestDecoder$ErrorDataDecoderException("Shouldn't reach here.");
        }
    }

    private InterfaceHttpData findMultipartDelimiter(String str, HttpPostRequestDecoder$MultiPartStatus httpPostRequestDecoder$MultiPartStatus, HttpPostRequestDecoder$MultiPartStatus httpPostRequestDecoder$MultiPartStatus2) {
        int i = this.undecodedChunk.readerIndex();
        try {
            skipControlCharacters(this.undecodedChunk);
            skipOneLine();
            try {
                String delimiterOptimized = readDelimiterOptimized(this.undecodedChunk, str, this.charset);
                if (delimiterOptimized.equals(str)) {
                    this.currentStatus = httpPostRequestDecoder$MultiPartStatus;
                    return decodeMultipart(httpPostRequestDecoder$MultiPartStatus);
                }
                if (!delimiterOptimized.equals(str + "--")) {
                    this.undecodedChunk.readerIndex(i);
                    throw new HttpPostRequestDecoder$ErrorDataDecoderException("No Multipart delimiter found");
                }
                this.currentStatus = httpPostRequestDecoder$MultiPartStatus2;
                HttpPostRequestDecoder$MultiPartStatus httpPostRequestDecoder$MultiPartStatus3 = HttpPostRequestDecoder$MultiPartStatus.HEADERDELIMITER;
                if (httpPostRequestDecoder$MultiPartStatus2 != httpPostRequestDecoder$MultiPartStatus3) {
                    return null;
                }
                this.currentFieldAttributes = null;
                return decodeMultipart(httpPostRequestDecoder$MultiPartStatus3);
            } catch (HttpPostRequestDecoder$NotEnoughDataDecoderException unused) {
                this.undecodedChunk.readerIndex(i);
                return null;
            }
        } catch (HttpPostRequestDecoder$NotEnoughDataDecoderException unused2) {
            this.undecodedChunk.readerIndex(i);
            return null;
        }
    }

    private InterfaceHttpData findMultipartDisposition() {
        int i = this.undecodedChunk.readerIndex();
        if (this.currentStatus == HttpPostRequestDecoder$MultiPartStatus.DISPOSITION) {
            this.currentFieldAttributes = new TreeMap(CaseIgnoringComparator.INSTANCE);
        }
        while (!skipOneLine()) {
            try {
                skipControlCharacters(this.undecodedChunk);
                String[] strArrSplitMultipartHeader = splitMultipartHeader(readLineOptimized(this.undecodedChunk, this.charset));
                if (HttpHeaderNames.CONTENT_DISPOSITION.contentEqualsIgnoreCase(strArrSplitMultipartHeader[0])) {
                    if (this.currentStatus == HttpPostRequestDecoder$MultiPartStatus.DISPOSITION ? HttpHeaderValues.FORM_DATA.contentEqualsIgnoreCase(strArrSplitMultipartHeader[1]) : HttpHeaderValues.ATTACHMENT.contentEqualsIgnoreCase(strArrSplitMultipartHeader[1]) || HttpHeaderValues.FILE.contentEqualsIgnoreCase(strArrSplitMultipartHeader[1])) {
                        for (int i2 = 2; i2 < strArrSplitMultipartHeader.length; i2++) {
                            try {
                                Attribute contentDispositionAttribute = getContentDispositionAttribute(strArrSplitMultipartHeader[i2].split("=", 2));
                                this.currentFieldAttributes.put(contentDispositionAttribute.getName(), contentDispositionAttribute);
                            } catch (IllegalArgumentException e) {
                                p42.a(e);
                                return null;
                            } catch (NullPointerException e2) {
                                p42.a(e2);
                                return null;
                            }
                        }
                    } else {
                        continue;
                    }
                } else {
                    AsciiString asciiString = HttpHeaderNames.CONTENT_TRANSFER_ENCODING;
                    if (asciiString.contentEqualsIgnoreCase(strArrSplitMultipartHeader[0])) {
                        try {
                            this.currentFieldAttributes.put(asciiString, this.factory.createAttribute(this.request, asciiString.toString(), cleanString(strArrSplitMultipartHeader[1])));
                        } catch (IllegalArgumentException e3) {
                            p42.a(e3);
                            return null;
                        } catch (NullPointerException e4) {
                            p42.a(e4);
                            return null;
                        }
                    } else {
                        AsciiString asciiString2 = HttpHeaderNames.CONTENT_LENGTH;
                        if (asciiString2.contentEqualsIgnoreCase(strArrSplitMultipartHeader[0])) {
                            try {
                                this.currentFieldAttributes.put(asciiString2, this.factory.createAttribute(this.request, asciiString2.toString(), cleanString(strArrSplitMultipartHeader[1])));
                            } catch (IllegalArgumentException e5) {
                                p42.a(e5);
                                return null;
                            } catch (NullPointerException e6) {
                                p42.a(e6);
                                return null;
                            }
                        } else if (!HttpHeaderNames.CONTENT_TYPE.contentEqualsIgnoreCase(strArrSplitMultipartHeader[0])) {
                            continue;
                        } else {
                            if (HttpHeaderValues.MULTIPART_MIXED.contentEqualsIgnoreCase(strArrSplitMultipartHeader[1])) {
                                if (this.currentStatus != HttpPostRequestDecoder$MultiPartStatus.DISPOSITION) {
                                    throw new HttpPostRequestDecoder$ErrorDataDecoderException("Mixed Multipart found in a previous Mixed Multipart");
                                }
                                this.multipartMixedBoundary = "--" + StringUtil.substringAfter(strArrSplitMultipartHeader[2], '=');
                                HttpPostRequestDecoder$MultiPartStatus httpPostRequestDecoder$MultiPartStatus = HttpPostRequestDecoder$MultiPartStatus.MIXEDDELIMITER;
                                this.currentStatus = httpPostRequestDecoder$MultiPartStatus;
                                return decodeMultipart(httpPostRequestDecoder$MultiPartStatus);
                            }
                            for (int i3 = 1; i3 < strArrSplitMultipartHeader.length; i3++) {
                                AsciiString asciiString3 = HttpHeaderValues.CHARSET;
                                String string = asciiString3.toString();
                                if (strArrSplitMultipartHeader[i3].regionMatches(true, 0, string, 0, string.length())) {
                                    try {
                                        this.currentFieldAttributes.put(asciiString3, this.factory.createAttribute(this.request, string, cleanString(StringUtil.substringAfter(strArrSplitMultipartHeader[i3], '='))));
                                    } catch (IllegalArgumentException e7) {
                                        p42.a(e7);
                                        return null;
                                    } catch (NullPointerException e8) {
                                        p42.a(e8);
                                        return null;
                                    }
                                } else if (strArrSplitMultipartHeader[i3].contains("=")) {
                                    String strSubstringBefore = StringUtil.substringBefore(strArrSplitMultipartHeader[i3], '=');
                                    try {
                                        this.currentFieldAttributes.put(strSubstringBefore, this.factory.createAttribute(this.request, cleanString(strSubstringBefore), StringUtil.substringAfter(strArrSplitMultipartHeader[i3], '=')));
                                    } catch (IllegalArgumentException e9) {
                                        p42.a(e9);
                                        return null;
                                    } catch (NullPointerException e10) {
                                        p42.a(e10);
                                        return null;
                                    }
                                } else {
                                    try {
                                        Attribute attributeCreateAttribute = this.factory.createAttribute(this.request, cleanString(strArrSplitMultipartHeader[0]), strArrSplitMultipartHeader[i3]);
                                        this.currentFieldAttributes.put(attributeCreateAttribute.getName(), attributeCreateAttribute);
                                    } catch (IllegalArgumentException e11) {
                                        p42.a(e11);
                                        return null;
                                    } catch (NullPointerException e12) {
                                        p42.a(e12);
                                        return null;
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (HttpPostRequestDecoder$NotEnoughDataDecoderException unused) {
                this.undecodedChunk.readerIndex(i);
                return null;
            }
        }
        Attribute attribute = this.currentFieldAttributes.get(HttpHeaderValues.FILENAME);
        if (this.currentStatus != HttpPostRequestDecoder$MultiPartStatus.DISPOSITION) {
            if (attribute == null) {
                throw new HttpPostRequestDecoder$ErrorDataDecoderException("Filename not found");
            }
            HttpPostRequestDecoder$MultiPartStatus httpPostRequestDecoder$MultiPartStatus2 = HttpPostRequestDecoder$MultiPartStatus.MIXEDFILEUPLOAD;
            this.currentStatus = httpPostRequestDecoder$MultiPartStatus2;
            return decodeMultipart(httpPostRequestDecoder$MultiPartStatus2);
        }
        if (attribute != null) {
            HttpPostRequestDecoder$MultiPartStatus httpPostRequestDecoder$MultiPartStatus3 = HttpPostRequestDecoder$MultiPartStatus.FILEUPLOAD;
            this.currentStatus = httpPostRequestDecoder$MultiPartStatus3;
            return decodeMultipart(httpPostRequestDecoder$MultiPartStatus3);
        }
        HttpPostRequestDecoder$MultiPartStatus httpPostRequestDecoder$MultiPartStatus4 = HttpPostRequestDecoder$MultiPartStatus.FIELD;
        this.currentStatus = httpPostRequestDecoder$MultiPartStatus4;
        return decodeMultipart(httpPostRequestDecoder$MultiPartStatus4);
    }

    private Attribute getContentDispositionAttribute(String... strArr) {
        String strCleanString = cleanString(strArr[0]);
        String strCleanString2 = strArr[1];
        AsciiString asciiString = HttpHeaderValues.FILENAME;
        if (asciiString.contentEquals(strCleanString)) {
            int length = strCleanString2.length() - 1;
            if (length > 0 && strCleanString2.charAt(0) == '\"' && strCleanString2.charAt(length) == '\"') {
                strCleanString2 = strCleanString2.substring(1, length);
            }
        } else if (FILENAME_ENCODED.equals(strCleanString)) {
            try {
                String string = asciiString.toString();
                String[] strArrSplit = cleanString(strCleanString2).split("'", 3);
                strCleanString2 = QueryStringDecoder.decodeComponent(strArrSplit[2], Charset.forName(strArrSplit[0]));
                strCleanString = string;
            } catch (ArrayIndexOutOfBoundsException e) {
                p42.a(e);
                return null;
            } catch (UnsupportedCharsetException e2) {
                p42.a(e2);
                return null;
            }
        } else {
            strCleanString2 = cleanString(strCleanString2);
        }
        return this.factory.createAttribute(this.request, strCleanString, strCleanString2);
    }

    private static boolean loadDataMultipartOptimized(ByteBuf byteBuf, String str, HttpData httpData) {
        if (!byteBuf.isReadable()) {
            return false;
        }
        int i = byteBuf.readerIndex();
        byte[] bytes = str.getBytes(httpData.getCharset());
        int iFindDelimiter = HttpPostBodyUtil.findDelimiter(byteBuf, i, bytes, true);
        if (iFindDelimiter >= 0) {
            try {
                httpData.addContent(byteBuf.copy(i, iFindDelimiter), true);
                rewriteCurrentBuffer(byteBuf, iFindDelimiter);
                return true;
            } catch (IOException e) {
                p42.a(e);
                return false;
            }
        }
        int i2 = byteBuf.readableBytes();
        int length = (i2 - bytes.length) - 1;
        if (length < 0) {
            length = 0;
        }
        int iFindLastLineBreak = HttpPostBodyUtil.findLastLineBreak(byteBuf, i + length);
        if (iFindLastLineBreak < 0 && httpData.definedLength() == (httpData.length() + ((long) i2)) - 1 && byteBuf.getByte((i2 + i) - 1) == 13) {
            iFindLastLineBreak = i2 - 1;
            length = 0;
        }
        if (iFindLastLineBreak < 0) {
            try {
                httpData.addContent(byteBuf.copy(), false);
                byteBuf.readerIndex(i);
                byteBuf.writerIndex(i);
                return false;
            } catch (IOException e2) {
                p42.a(e2);
                return false;
            }
        }
        int i3 = iFindLastLineBreak + length;
        if (i3 == 0) {
            return false;
        }
        try {
            httpData.addContent(byteBuf.copy(i, i3), false);
            rewriteCurrentBuffer(byteBuf, i3);
            return false;
        } catch (IOException e3) {
            p42.a(e3);
            return false;
        }
    }

    private void parseBody() {
        HttpPostRequestDecoder$MultiPartStatus httpPostRequestDecoder$MultiPartStatus = this.currentStatus;
        if (httpPostRequestDecoder$MultiPartStatus != HttpPostRequestDecoder$MultiPartStatus.PREEPILOGUE && httpPostRequestDecoder$MultiPartStatus != HttpPostRequestDecoder$MultiPartStatus.EPILOGUE) {
            parseBodyMultipart();
        } else if (this.isLastChunk) {
            this.currentStatus = HttpPostRequestDecoder$MultiPartStatus.EPILOGUE;
        }
    }

    private void parseBodyMultipart() {
        ByteBuf byteBuf = this.undecodedChunk;
        if (byteBuf == null || byteBuf.readableBytes() == 0) {
            return;
        }
        InterfaceHttpData interfaceHttpDataDecodeMultipart = decodeMultipart(this.currentStatus);
        while (interfaceHttpDataDecodeMultipart != null) {
            addHttpData(interfaceHttpDataDecodeMultipart);
            HttpPostRequestDecoder$MultiPartStatus httpPostRequestDecoder$MultiPartStatus = this.currentStatus;
            if (httpPostRequestDecoder$MultiPartStatus == HttpPostRequestDecoder$MultiPartStatus.PREEPILOGUE || httpPostRequestDecoder$MultiPartStatus == HttpPostRequestDecoder$MultiPartStatus.EPILOGUE) {
                return;
            } else {
                interfaceHttpDataDecodeMultipart = decodeMultipart(httpPostRequestDecoder$MultiPartStatus);
            }
        }
    }

    private static String readDelimiterOptimized(ByteBuf byteBuf, String str, Charset charset) {
        int i = byteBuf.readerIndex();
        byte[] bytes = str.getBytes(charset);
        int length = bytes.length;
        try {
            int iFindDelimiter = HttpPostBodyUtil.findDelimiter(byteBuf, i, bytes, false);
            if (iFindDelimiter < 0) {
                byteBuf.readerIndex(i);
                throw new HttpPostRequestDecoder$NotEnoughDataDecoderException();
            }
            StringBuilder sb = new StringBuilder(str);
            byteBuf.readerIndex(iFindDelimiter + i + length);
            if (byteBuf.isReadable()) {
                byte b = byteBuf.readByte();
                if (b == 13) {
                    if (byteBuf.readByte() == 10) {
                        return sb.toString();
                    }
                    byteBuf.readerIndex(i);
                    throw new HttpPostRequestDecoder$NotEnoughDataDecoderException();
                }
                if (b == 10) {
                    return sb.toString();
                }
                if (b == 45) {
                    sb.append("--");
                    if (byteBuf.readByte() == 45) {
                        if (!byteBuf.isReadable()) {
                            return sb.toString();
                        }
                        byte b2 = byteBuf.readByte();
                        if (b2 == 13) {
                            if (byteBuf.readByte() == 10) {
                                return sb.toString();
                            }
                            byteBuf.readerIndex(i);
                            throw new HttpPostRequestDecoder$NotEnoughDataDecoderException();
                        }
                        if (b2 == 10) {
                            return sb.toString();
                        }
                        byteBuf.readerIndex(byteBuf.readerIndex() - 1);
                        return sb.toString();
                    }
                }
            }
            byteBuf.readerIndex(i);
            throw new HttpPostRequestDecoder$NotEnoughDataDecoderException();
        } catch (IndexOutOfBoundsException e) {
            byteBuf.readerIndex(i);
            throw new HttpPostRequestDecoder$NotEnoughDataDecoderException(e);
        }
    }

    private static String readLineOptimized(ByteBuf byteBuf, Charset charset) {
        int i = byteBuf.readerIndex();
        try {
            if (!byteBuf.isReadable()) {
                byteBuf.readerIndex(i);
                throw new HttpPostRequestDecoder$NotEnoughDataDecoderException();
            }
            int iFindLineBreak = HttpPostBodyUtil.findLineBreak(byteBuf, byteBuf.readerIndex());
            if (iFindLineBreak <= 0) {
                throw new HttpPostRequestDecoder$NotEnoughDataDecoderException();
            }
            ByteBuf byteBufHeapBuffer = null;
            try {
                byteBufHeapBuffer = byteBuf.alloc().heapBuffer(iFindLineBreak);
                byteBufHeapBuffer.writeBytes(byteBuf, iFindLineBreak);
                if (byteBuf.readByte() == 13) {
                    byteBuf.readByte();
                }
                return byteBufHeapBuffer.toString(charset);
            } finally {
                byteBufHeapBuffer.release();
            }
        } catch (IndexOutOfBoundsException e) {
            byteBuf.readerIndex(i);
            throw new HttpPostRequestDecoder$NotEnoughDataDecoderException(e);
        }
    }

    private static void rewriteCurrentBuffer(ByteBuf byteBuf, int i) {
        if (i == 0) {
            return;
        }
        int i2 = byteBuf.readerIndex();
        int i3 = byteBuf.readableBytes();
        if (i3 == i) {
            byteBuf.readerIndex(i2);
            byteBuf.writerIndex(i2);
        } else {
            byteBuf.setBytes(i2, byteBuf, i2 + i, i3 - i);
            byteBuf.readerIndex(i2);
            byteBuf.writerIndex((i2 + i3) - i);
        }
    }

    private static void skipControlCharacters(ByteBuf byteBuf) {
        if (!byteBuf.hasArray()) {
            try {
                skipControlCharactersStandard(byteBuf);
                return;
            } catch (IndexOutOfBoundsException e) {
                throw new HttpPostRequestDecoder$NotEnoughDataDecoderException(e);
            }
        }
        HttpPostBodyUtil$SeekAheadOptimize httpPostBodyUtil$SeekAheadOptimize = new HttpPostBodyUtil$SeekAheadOptimize(byteBuf);
        while (true) {
            int i = httpPostBodyUtil$SeekAheadOptimize.pos;
            if (i >= httpPostBodyUtil$SeekAheadOptimize.limit) {
                throw new HttpPostRequestDecoder$NotEnoughDataDecoderException("Access out of bounds");
            }
            byte[] bArr = httpPostBodyUtil$SeekAheadOptimize.bytes;
            httpPostBodyUtil$SeekAheadOptimize.pos = i + 1;
            char c = (char) (bArr[i] & 255);
            if (!Character.isISOControl(c) && !Character.isWhitespace(c)) {
                httpPostBodyUtil$SeekAheadOptimize.setReadPosition(1);
                return;
            }
        }
    }

    private static void skipControlCharactersStandard(ByteBuf byteBuf) {
        while (true) {
            char unsignedByte = (char) byteBuf.readUnsignedByte();
            if (!Character.isISOControl(unsignedByte) && !Character.isWhitespace(unsignedByte)) {
                byteBuf.readerIndex(byteBuf.readerIndex() - 1);
                return;
            }
        }
    }

    private boolean skipOneLine() {
        if (!this.undecodedChunk.isReadable()) {
            return false;
        }
        byte b = this.undecodedChunk.readByte();
        if (b != 13) {
            if (b == 10) {
                return true;
            }
            ByteBuf byteBuf = this.undecodedChunk;
            byteBuf.readerIndex(byteBuf.readerIndex() - 1);
            return false;
        }
        boolean zIsReadable = this.undecodedChunk.isReadable();
        ByteBuf byteBuf2 = this.undecodedChunk;
        if (!zIsReadable) {
            byteBuf2.readerIndex(byteBuf2.readerIndex() - 1);
            return false;
        }
        if (byteBuf2.readByte() == 10) {
            return true;
        }
        ByteBuf byteBuf3 = this.undecodedChunk;
        byteBuf3.readerIndex(byteBuf3.readerIndex() - 2);
        return false;
    }

    private static String[] splitMultipartHeader(String str) {
        char cCharAt;
        ArrayList arrayList = new ArrayList(1);
        int iFindNonWhitespace = HttpPostBodyUtil.findNonWhitespace(str, 0);
        int i = iFindNonWhitespace;
        while (i < str.length() && (cCharAt = str.charAt(i)) != ':' && !Character.isWhitespace(cCharAt)) {
            i++;
        }
        int i2 = i;
        while (i2 < str.length()) {
            if (str.charAt(i2) == ':') {
                i2++;
                break;
            }
            i2++;
        }
        int iFindNonWhitespace2 = HttpPostBodyUtil.findNonWhitespace(str, i2);
        int iFindEndOfString = HttpPostBodyUtil.findEndOfString(str);
        arrayList.add(str.substring(iFindNonWhitespace, i));
        String strSubstring = iFindNonWhitespace2 >= iFindEndOfString ? "" : str.substring(iFindNonWhitespace2, iFindEndOfString);
        for (String str2 : strSubstring.indexOf(59) >= 0 ? splitMultipartHeaderValues(strSubstring) : strSubstring.split(",")) {
            arrayList.add(str2.trim());
        }
        String[] strArr = new String[arrayList.size()];
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            strArr[i3] = (String) arrayList.get(i3);
        }
        return strArr;
    }

    private static String[] splitMultipartHeaderValues(String str) {
        ArrayList arrayList = InternalThreadLocalMap.get().arrayList(1);
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (z) {
                if (z2) {
                    z2 = false;
                } else if (cCharAt == '\\') {
                    z2 = true;
                } else if (cCharAt == '\"') {
                    z = false;
                }
            } else if (cCharAt == '\"') {
                z = true;
            } else if (cCharAt == ';') {
                arrayList.add(str.substring(i, i2));
                i = i2 + 1;
            }
        }
        arrayList.add(str.substring(i));
        return (String[]) arrayList.toArray(new String[0]);
    }

    public void addHttpData(InterfaceHttpData interfaceHttpData) {
        if (interfaceHttpData == null) {
            return;
        }
        List<InterfaceHttpData> arrayList = this.bodyMapHttpData.get(interfaceHttpData.getName());
        if (arrayList == null) {
            arrayList = new ArrayList<>(1);
            this.bodyMapHttpData.put(interfaceHttpData.getName(), arrayList);
        }
        arrayList.add(interfaceHttpData);
        this.bodyListHttpData.add(interfaceHttpData);
    }

    @Override // io.netty.handler.codec.http.multipart.InterfaceHttpPostRequestDecoder
    public void cleanFiles() {
        checkDestroyed();
        this.factory.cleanRequestHttpData(this.request);
    }

    @Override // io.netty.handler.codec.http.multipart.InterfaceHttpPostRequestDecoder
    public InterfaceHttpData currentPartialHttpData() {
        FileUpload fileUpload = this.currentFileUpload;
        return fileUpload != null ? fileUpload : this.currentAttribute;
    }

    @Override // io.netty.handler.codec.http.multipart.InterfaceHttpPostRequestDecoder
    public void destroy() {
        cleanFiles();
        for (InterfaceHttpData interfaceHttpData : this.bodyListHttpData) {
            if (interfaceHttpData.refCnt() > 0) {
                interfaceHttpData.release();
            }
        }
        this.destroyed = true;
        ByteBuf byteBuf = this.undecodedChunk;
        if (byteBuf == null || byteBuf.refCnt() <= 0) {
            return;
        }
        this.undecodedChunk.release();
        this.undecodedChunk = null;
    }

    @Override // io.netty.handler.codec.http.multipart.InterfaceHttpPostRequestDecoder
    public InterfaceHttpData getBodyHttpData(String str) {
        checkDestroyed();
        if (!this.isLastChunk) {
            throw new HttpPostRequestDecoder$NotEnoughDataDecoderException();
        }
        List<InterfaceHttpData> list = this.bodyMapHttpData.get(str);
        if (list != null) {
            return list.get(0);
        }
        return null;
    }

    @Override // io.netty.handler.codec.http.multipart.InterfaceHttpPostRequestDecoder
    public List<InterfaceHttpData> getBodyHttpDatas(String str) {
        checkDestroyed();
        if (this.isLastChunk) {
            return this.bodyMapHttpData.get(str);
        }
        throw new HttpPostRequestDecoder$NotEnoughDataDecoderException();
    }

    public int getCurrentAllocatedCapacity() {
        return this.undecodedChunk.capacity();
    }

    @Override // io.netty.handler.codec.http.multipart.InterfaceHttpPostRequestDecoder
    public int getDiscardThreshold() {
        return this.discardThreshold;
    }

    public InterfaceHttpData getFileUpload(String str) {
        String value;
        Attribute attribute = this.currentFieldAttributes.get(HttpHeaderNames.CONTENT_TRANSFER_ENCODING);
        Charset charsetForName = this.charset;
        HttpPostBodyUtil$TransferEncodingMechanism httpPostBodyUtil$TransferEncodingMechanism = HttpPostBodyUtil$TransferEncodingMechanism.BIT7;
        if (attribute != null) {
            try {
                String lowerCase = attribute.getValue().toLowerCase();
                if (lowerCase.equals(httpPostBodyUtil$TransferEncodingMechanism.value())) {
                    charsetForName = CharsetUtil.US_ASCII;
                } else {
                    httpPostBodyUtil$TransferEncodingMechanism = HttpPostBodyUtil$TransferEncodingMechanism.BIT8;
                    if (lowerCase.equals(httpPostBodyUtil$TransferEncodingMechanism.value())) {
                        charsetForName = CharsetUtil.ISO_8859_1;
                    } else {
                        httpPostBodyUtil$TransferEncodingMechanism = HttpPostBodyUtil$TransferEncodingMechanism.BINARY;
                        if (!lowerCase.equals(httpPostBodyUtil$TransferEncodingMechanism.value())) {
                            throw new HttpPostRequestDecoder$ErrorDataDecoderException("TransferEncoding Unknown: ".concat(lowerCase));
                        }
                    }
                }
            } catch (IOException e) {
                p42.a(e);
                return null;
            }
        }
        Attribute attribute2 = this.currentFieldAttributes.get(HttpHeaderValues.CHARSET);
        if (attribute2 != null) {
            try {
                charsetForName = Charset.forName(attribute2.getValue());
            } catch (IOException e2) {
                p42.a(e2);
                return null;
            } catch (UnsupportedCharsetException e3) {
                p42.a(e3);
                return null;
            }
        }
        Charset charset = charsetForName;
        FileUpload fileUploadCreateFileUpload = this.currentFileUpload;
        if (fileUploadCreateFileUpload == null) {
            Attribute attribute3 = this.currentFieldAttributes.get(HttpHeaderValues.FILENAME);
            Attribute attribute4 = this.currentFieldAttributes.get(HttpHeaderValues.NAME);
            Attribute attribute5 = this.currentFieldAttributes.get(HttpHeaderNames.CONTENT_TYPE);
            Attribute attribute6 = this.currentFieldAttributes.get(HttpHeaderNames.CONTENT_LENGTH);
            long j = 0;
            if (attribute6 != null) {
                try {
                    j = Long.parseLong(attribute6.getValue());
                } catch (IOException e4) {
                    p42.a(e4);
                    return null;
                } catch (NumberFormatException unused) {
                }
            }
            long j2 = j;
            if (attribute5 != null) {
                try {
                    value = attribute5.getValue();
                } catch (IOException e5) {
                    p42.a(e5);
                    return null;
                } catch (IllegalArgumentException e6) {
                    p42.a(e6);
                    return null;
                } catch (NullPointerException e7) {
                    p42.a(e7);
                    return null;
                }
            } else {
                value = HttpPostBodyUtil.DEFAULT_BINARY_CONTENT_TYPE;
            }
            fileUploadCreateFileUpload = this.factory.createFileUpload(this.request, cleanString(attribute4.getValue()), cleanString(attribute3.getValue()), value, httpPostBodyUtil$TransferEncodingMechanism.value(), charset, j2);
            this.currentFileUpload = fileUploadCreateFileUpload;
        }
        if (!loadDataMultipartOptimized(this.undecodedChunk, str, fileUploadCreateFileUpload) || !this.currentFileUpload.isCompleted()) {
            return null;
        }
        if (this.currentStatus == HttpPostRequestDecoder$MultiPartStatus.FILEUPLOAD) {
            this.currentStatus = HttpPostRequestDecoder$MultiPartStatus.HEADERDELIMITER;
            this.currentFieldAttributes = null;
        } else {
            this.currentStatus = HttpPostRequestDecoder$MultiPartStatus.MIXEDDELIMITER;
            cleanMixedAttributes();
        }
        FileUpload fileUpload = this.currentFileUpload;
        this.currentFileUpload = null;
        return fileUpload;
    }

    @Override // io.netty.handler.codec.http.multipart.InterfaceHttpPostRequestDecoder
    public boolean hasNext() {
        checkDestroyed();
        if (this.currentStatus != HttpPostRequestDecoder$MultiPartStatus.EPILOGUE || this.bodyListHttpDataRank < this.bodyListHttpData.size()) {
            return !this.bodyListHttpData.isEmpty() && this.bodyListHttpDataRank < this.bodyListHttpData.size();
        }
        throw new HttpPostRequestDecoder$EndOfDataDecoderException();
    }

    @Override // io.netty.handler.codec.http.multipart.InterfaceHttpPostRequestDecoder
    public boolean isMultipart() {
        checkDestroyed();
        return true;
    }

    @Override // io.netty.handler.codec.http.multipart.InterfaceHttpPostRequestDecoder
    public InterfaceHttpData next() {
        checkDestroyed();
        if (!hasNext()) {
            return null;
        }
        List<InterfaceHttpData> list = this.bodyListHttpData;
        int i = this.bodyListHttpDataRank;
        this.bodyListHttpDataRank = i + 1;
        return list.get(i);
    }

    @Override // io.netty.handler.codec.http.multipart.InterfaceHttpPostRequestDecoder
    public HttpPostMultipartRequestDecoder offer(HttpContent httpContent) {
        checkDestroyed();
        if (httpContent instanceof LastHttpContent) {
            this.isLastChunk = true;
        }
        ByteBuf byteBufContent = httpContent.content();
        ByteBuf byteBuf = this.undecodedChunk;
        if (byteBuf == null) {
            this.undecodedChunk = byteBufContent.alloc().buffer(byteBufContent.readableBytes()).writeBytes(byteBufContent);
        } else {
            byteBuf.writeBytes(byteBufContent);
        }
        parseBody();
        ByteBuf byteBuf2 = this.undecodedChunk;
        if (byteBuf2 != null && byteBuf2.writerIndex() > this.discardThreshold) {
            int iRefCnt = this.undecodedChunk.refCnt();
            ByteBuf byteBuf3 = this.undecodedChunk;
            if (iRefCnt == 1) {
                byteBuf3.discardReadBytes();
                return this;
            }
            ByteBuf byteBufBuffer = byteBuf3.alloc().buffer(this.undecodedChunk.readableBytes());
            byteBufBuffer.writeBytes(this.undecodedChunk);
            this.undecodedChunk.release();
            this.undecodedChunk = byteBufBuffer;
        }
        return this;
    }

    @Override // io.netty.handler.codec.http.multipart.InterfaceHttpPostRequestDecoder
    public void removeHttpDataFromClean(InterfaceHttpData interfaceHttpData) {
        checkDestroyed();
        this.factory.removeHttpDataFromClean(this.request, interfaceHttpData);
    }

    @Override // io.netty.handler.codec.http.multipart.InterfaceHttpPostRequestDecoder
    public void setDiscardThreshold(int i) {
        this.discardThreshold = ObjectUtil.checkPositiveOrZero(i, "discardThreshold");
    }

    @Override // io.netty.handler.codec.http.multipart.InterfaceHttpPostRequestDecoder
    public List<InterfaceHttpData> getBodyHttpDatas() {
        checkDestroyed();
        if (this.isLastChunk) {
            return this.bodyListHttpData;
        }
        throw new HttpPostRequestDecoder$NotEnoughDataDecoderException();
    }

    @Override // io.netty.handler.codec.http.multipart.InterfaceHttpPostRequestDecoder
    public /* bridge */ /* synthetic */ InterfaceHttpPostRequestDecoder offer(HttpContent httpContent) {
        return offer(httpContent);
    }

    public HttpPostMultipartRequestDecoder(HttpDataFactory httpDataFactory, HttpRequest httpRequest) {
        this(httpDataFactory, httpRequest, HttpConstants.DEFAULT_CHARSET);
    }

    public HttpPostMultipartRequestDecoder(HttpRequest httpRequest) {
        this(new DefaultHttpDataFactory(16384L), httpRequest, HttpConstants.DEFAULT_CHARSET);
    }
}
