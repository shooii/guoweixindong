package io.netty.handler.codec.http.multipart;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.http.DefaultHttpContent;
import io.netty.handler.codec.http.FullHttpRequest;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.http.HttpContent;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaderValues;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpMethod;
import io.netty.handler.codec.http.HttpRequest;
import io.netty.handler.codec.http.HttpUtil;
import io.netty.handler.codec.http.LastHttpContent;
import io.netty.handler.stream.ChunkedInput;
import io.netty.util.AsciiString;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.AbstractMap$SimpleImmutableEntry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map$Entry;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class HttpPostRequestEncoder implements ChunkedInput<HttpContent> {
    private static final Map$Entry[] percentEncodings = {new AbstractMap$SimpleImmutableEntry(Pattern.compile("\\*"), "%2A"), new AbstractMap$SimpleImmutableEntry(Pattern.compile("\\+"), "%20"), new AbstractMap$SimpleImmutableEntry(Pattern.compile("~"), "%7E")};
    private final List<InterfaceHttpData> bodyListDatas;
    private final Charset charset;
    private ByteBuf currentBuffer;
    private InterfaceHttpData currentData;
    private FileUpload currentFileUpload;
    private boolean duringMixedMode;
    private final HttpPostRequestEncoder$EncoderMode encoderMode;
    private final HttpDataFactory factory;
    private long globalBodySize;
    private long globalProgress;
    private boolean headerFinalized;
    private boolean isChunked;
    private boolean isKey;
    private boolean isLastChunk;
    private boolean isLastChunkSent;
    private final boolean isMultipart;
    private ListIterator<InterfaceHttpData> iterator;
    String multipartDataBoundary;
    final List<InterfaceHttpData> multipartHttpDatas;
    String multipartMixedBoundary;
    private final HttpRequest request;

    public HttpPostRequestEncoder(HttpDataFactory httpDataFactory, HttpRequest httpRequest, boolean z, Charset charset, HttpPostRequestEncoder$EncoderMode httpPostRequestEncoder$EncoderMode) throws HttpPostRequestEncoder$ErrorDataEncoderException {
        this.isKey = true;
        this.request = (HttpRequest) ObjectUtil.checkNotNull(httpRequest, "request");
        this.charset = (Charset) ObjectUtil.checkNotNull(charset, "charset");
        this.factory = (HttpDataFactory) ObjectUtil.checkNotNull(httpDataFactory, "factory");
        if (HttpMethod.TRACE.equals(httpRequest.method())) {
            throw new HttpPostRequestEncoder$ErrorDataEncoderException("Cannot create a Encoder if request is a TRACE");
        }
        this.bodyListDatas = new ArrayList();
        this.isLastChunk = false;
        this.isLastChunkSent = false;
        this.isMultipart = z;
        this.multipartHttpDatas = new ArrayList();
        this.encoderMode = httpPostRequestEncoder$EncoderMode;
        if (z) {
            initDataMultipart();
        }
    }

    private int calculateRemainingSize() {
        ByteBuf byteBuf = this.currentBuffer;
        return byteBuf != null ? HttpPostBodyUtil.chunkSize - byteBuf.readableBytes() : HttpPostBodyUtil.chunkSize;
    }

    private String encodeAttribute(String str, Charset charset) throws HttpPostRequestEncoder$ErrorDataEncoderException {
        if (str == null) {
            return "";
        }
        try {
            String strEncode = URLEncoder.encode(str, charset.name());
            if (this.encoderMode == HttpPostRequestEncoder$EncoderMode.RFC3986) {
                for (Map$Entry map$Entry : percentEncodings) {
                    strEncode = ((Pattern) map$Entry.getKey()).matcher(strEncode).replaceAll((String) map$Entry.getValue());
                }
            }
            return strEncode;
        } catch (UnsupportedEncodingException e) {
            throw new HttpPostRequestEncoder$ErrorDataEncoderException(charset.name(), e);
        }
    }

    private HttpContent encodeNextChunkMultipart(int i) throws HttpPostRequestEncoder$ErrorDataEncoderException {
        ByteBuf chunk;
        InterfaceHttpData interfaceHttpData = this.currentData;
        if (interfaceHttpData == null) {
            return null;
        }
        if (interfaceHttpData instanceof InternalAttribute) {
            chunk = ((InternalAttribute) interfaceHttpData).toByteBuf();
            this.currentData = null;
        } else {
            try {
                chunk = ((HttpData) interfaceHttpData).getChunk(i);
                if (chunk.capacity() == 0) {
                    this.currentData = null;
                    return null;
                }
            } catch (IOException e) {
                throw new HttpPostRequestEncoder$ErrorDataEncoderException(e);
            }
        }
        ByteBuf byteBuf = this.currentBuffer;
        if (byteBuf == null) {
            this.currentBuffer = chunk;
        } else {
            chunk = Unpooled.wrappedBuffer(new ByteBuf[]{byteBuf, chunk});
            this.currentBuffer = chunk;
        }
        if (chunk.readableBytes() >= 8096) {
            return new DefaultHttpContent(fillByteBuf());
        }
        this.currentData = null;
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0088  */
    private HttpContent encodeNextChunkUrlEncoded(int i) throws HttpPostRequestEncoder$ErrorDataEncoderException {
        ByteBuf byteBufWrappedBuffer;
        InterfaceHttpData interfaceHttpData = this.currentData;
        if (interfaceHttpData == null) {
            return null;
        }
        if (this.isKey) {
            ByteBuf byteBufWrappedBuffer2 = Unpooled.wrappedBuffer(interfaceHttpData.getName().getBytes(this.charset));
            this.isKey = false;
            ByteBuf byteBuf = this.currentBuffer;
            Charset charset = this.charset;
            if (byteBuf == null) {
                this.currentBuffer = Unpooled.wrappedBuffer(new ByteBuf[]{byteBufWrappedBuffer2, Unpooled.wrappedBuffer("=".getBytes(charset))});
            } else {
                this.currentBuffer = Unpooled.wrappedBuffer(new ByteBuf[]{byteBuf, byteBufWrappedBuffer2, Unpooled.wrappedBuffer("=".getBytes(charset))});
            }
            i -= byteBufWrappedBuffer2.readableBytes() + 1;
            if (this.currentBuffer.readableBytes() >= 8096) {
                return new DefaultHttpContent(fillByteBuf());
            }
        }
        try {
            ByteBuf chunk = ((HttpData) this.currentData).getChunk(i);
            if (chunk.readableBytes() < i) {
                this.isKey = true;
                if (this.iterator.hasNext()) {
                    byteBufWrappedBuffer = Unpooled.wrappedBuffer("&".getBytes(this.charset));
                } else {
                    byteBufWrappedBuffer = null;
                }
            } else {
                byteBufWrappedBuffer = null;
            }
            if (chunk.capacity() == 0) {
                this.currentData = null;
                ByteBuf byteBuf2 = this.currentBuffer;
                if (byteBuf2 == null) {
                    if (byteBufWrappedBuffer == null) {
                        return null;
                    }
                    this.currentBuffer = byteBufWrappedBuffer;
                } else if (byteBufWrappedBuffer != null) {
                    byteBufWrappedBuffer = Unpooled.wrappedBuffer(new ByteBuf[]{byteBuf2, byteBufWrappedBuffer});
                    this.currentBuffer = byteBufWrappedBuffer;
                } else {
                    byteBufWrappedBuffer = byteBuf2;
                }
                if (byteBufWrappedBuffer.readableBytes() >= 8096) {
                    return new DefaultHttpContent(fillByteBuf());
                }
                return null;
            }
            ByteBuf byteBuf3 = this.currentBuffer;
            if (byteBuf3 == null) {
                if (byteBufWrappedBuffer != null) {
                    chunk = Unpooled.wrappedBuffer(new ByteBuf[]{chunk, byteBufWrappedBuffer});
                    this.currentBuffer = chunk;
                } else {
                    this.currentBuffer = chunk;
                }
            } else if (byteBufWrappedBuffer != null) {
                chunk = Unpooled.wrappedBuffer(new ByteBuf[]{byteBuf3, chunk, byteBufWrappedBuffer});
                this.currentBuffer = chunk;
            } else {
                chunk = Unpooled.wrappedBuffer(new ByteBuf[]{byteBuf3, chunk});
                this.currentBuffer = chunk;
            }
            if (chunk.readableBytes() >= 8096) {
                return new DefaultHttpContent(fillByteBuf());
            }
            this.currentData = null;
            this.isKey = true;
            return null;
        } catch (IOException e) {
            throw new HttpPostRequestEncoder$ErrorDataEncoderException(e);
        }
    }

    private ByteBuf fillByteBuf() {
        int i = this.currentBuffer.readableBytes();
        ByteBuf byteBuf = this.currentBuffer;
        if (i > 8096) {
            return byteBuf.readRetainedSlice(HttpPostBodyUtil.chunkSize);
        }
        this.currentBuffer = null;
        return byteBuf;
    }

    private static String getNewMultipartDelimiter() {
        return Long.toHexString(PlatformDependent.threadLocalRandom().nextLong());
    }

    private void initDataMultipart() {
        this.multipartDataBoundary = getNewMultipartDelimiter();
    }

    private void initMixedMultipart() {
        this.multipartMixedBoundary = getNewMultipartDelimiter();
    }

    private HttpContent lastChunk() {
        this.isLastChunk = true;
        ByteBuf byteBuf = this.currentBuffer;
        if (byteBuf == null) {
            this.isLastChunkSent = true;
            return LastHttpContent.EMPTY_LAST_CONTENT;
        }
        this.currentBuffer = null;
        return new DefaultHttpContent(byteBuf);
    }

    private HttpContent nextChunk() throws HttpPostRequestEncoder$ErrorDataEncoderException {
        if (this.isLastChunk) {
            this.isLastChunkSent = true;
            return LastHttpContent.EMPTY_LAST_CONTENT;
        }
        int iCalculateRemainingSize = calculateRemainingSize();
        if (iCalculateRemainingSize <= 0) {
            return new DefaultHttpContent(fillByteBuf());
        }
        if (this.currentData != null) {
            HttpContent httpContentEncodeNextChunkMultipart = this.isMultipart ? encodeNextChunkMultipart(iCalculateRemainingSize) : encodeNextChunkUrlEncoded(iCalculateRemainingSize);
            if (httpContentEncodeNextChunkMultipart != null) {
                return httpContentEncodeNextChunkMultipart;
            }
            iCalculateRemainingSize = calculateRemainingSize();
        }
        if (!this.iterator.hasNext()) {
            return lastChunk();
        }
        while (iCalculateRemainingSize > 0 && this.iterator.hasNext()) {
            this.currentData = this.iterator.next();
            HttpContent httpContentEncodeNextChunkMultipart2 = this.isMultipart ? encodeNextChunkMultipart(iCalculateRemainingSize) : encodeNextChunkUrlEncoded(iCalculateRemainingSize);
            if (httpContentEncodeNextChunkMultipart2 != null) {
                return httpContentEncodeNextChunkMultipart2;
            }
            iCalculateRemainingSize = calculateRemainingSize();
        }
        return lastChunk();
    }

    public void addBodyAttribute(String str, String str2) throws HttpPostRequestEncoder$ErrorDataEncoderException {
        if (str2 == null) {
            str2 = "";
        }
        addBodyHttpData(this.factory.createAttribute(this.request, (String) ObjectUtil.checkNotNull(str, "name"), str2));
    }

    public void addBodyFileUpload(String str, String str2, File file, String str3, boolean z) throws HttpPostRequestEncoder$ErrorDataEncoderException {
        ObjectUtil.checkNotNull(str, "name");
        ObjectUtil.checkNotNull(file, "file");
        if (str2 == null) {
            str2 = "";
        }
        String str4 = str2;
        if (str3 == null) {
            str3 = z ? HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE : HttpPostBodyUtil.DEFAULT_BINARY_CONTENT_TYPE;
        }
        FileUpload fileUploadCreateFileUpload = this.factory.createFileUpload(this.request, str, str4, str3, !z ? HttpPostBodyUtil$TransferEncodingMechanism.BINARY.value() : null, null, file.length());
        try {
            fileUploadCreateFileUpload.setContent(file);
            addBodyHttpData(fileUploadCreateFileUpload);
        } catch (IOException e) {
            throw new HttpPostRequestEncoder$ErrorDataEncoderException(e);
        }
    }

    public void addBodyFileUploads(String str, File[] fileArr, String[] strArr, boolean[] zArr) throws HttpPostRequestEncoder$ErrorDataEncoderException {
        if (fileArr.length != strArr.length && fileArr.length != zArr.length) {
            xm5.a("Different array length");
            return;
        }
        for (int i = 0; i < fileArr.length; i++) {
            addBodyFileUpload(str, fileArr[i], strArr[i], zArr[i]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x046d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0473  */
    /* JADX WARN: Code duplicated, block: B:73:0x0498  */
    /* JADX WARN: Instruction removed from duplicated block: B:72:0x0473, please report this as an issue */
    public void addBodyHttpData(InterfaceHttpData interfaceHttpData) throws HttpPostRequestEncoder$ErrorDataEncoderException {
        FileUpload fileUpload;
        if (this.headerFinalized) {
            throw new HttpPostRequestEncoder$ErrorDataEncoderException("Cannot add value once finalized");
        }
        this.bodyListDatas.add((InterfaceHttpData) ObjectUtil.checkNotNull(interfaceHttpData, "data"));
        boolean z = true;
        if (!this.isMultipart) {
            if (interfaceHttpData instanceof Attribute) {
                Attribute attribute = (Attribute) interfaceHttpData;
                try {
                    Attribute attributeCreateAttribute = this.factory.createAttribute(this.request, encodeAttribute(attribute.getName(), this.charset), encodeAttribute(attribute.getValue(), this.charset));
                    this.multipartHttpDatas.add(attributeCreateAttribute);
                    this.globalBodySize += ((long) (attributeCreateAttribute.getName().length() + 1)) + attributeCreateAttribute.length() + 1;
                    return;
                } catch (IOException e) {
                    throw new HttpPostRequestEncoder$ErrorDataEncoderException(e);
                }
            }
            if (interfaceHttpData instanceof FileUpload) {
                FileUpload fileUpload2 = (FileUpload) interfaceHttpData;
                Attribute attributeCreateAttribute2 = this.factory.createAttribute(this.request, encodeAttribute(fileUpload2.getName(), this.charset), encodeAttribute(fileUpload2.getFilename(), this.charset));
                this.multipartHttpDatas.add(attributeCreateAttribute2);
                this.globalBodySize += ((long) (attributeCreateAttribute2.getName().length() + 1)) + attributeCreateAttribute2.length() + 1;
                return;
            }
            return;
        }
        if (interfaceHttpData instanceof Attribute) {
            if (this.duringMixedMode) {
                InternalAttribute internalAttribute = new InternalAttribute(this.charset);
                internalAttribute.addValue("\r\n--" + this.multipartMixedBoundary + "--");
                this.multipartHttpDatas.add(internalAttribute);
                this.multipartMixedBoundary = null;
                this.currentFileUpload = null;
                this.duringMixedMode = false;
            }
            InternalAttribute internalAttribute2 = new InternalAttribute(this.charset);
            if (!this.multipartHttpDatas.isEmpty()) {
                internalAttribute2.addValue("\r\n");
            }
            internalAttribute2.addValue("--" + this.multipartDataBoundary + "\r\n");
            Attribute attribute2 = (Attribute) interfaceHttpData;
            internalAttribute2.addValue(((Object) HttpHeaderNames.CONTENT_DISPOSITION) + ": " + ((Object) HttpHeaderValues.FORM_DATA) + "; " + ((Object) HttpHeaderValues.NAME) + "=\"" + attribute2.getName() + "\"\r\n");
            StringBuilder sb = new StringBuilder();
            sb.append((Object) HttpHeaderNames.CONTENT_LENGTH);
            sb.append(": ");
            sb.append(attribute2.length());
            sb.append("\r\n");
            internalAttribute2.addValue(sb.toString());
            Charset charset = attribute2.getCharset();
            if (charset != null) {
                internalAttribute2.addValue(((Object) HttpHeaderNames.CONTENT_TYPE) + ": text/plain; " + ((Object) HttpHeaderValues.CHARSET) + '=' + charset.name() + "\r\n");
            }
            internalAttribute2.addValue("\r\n");
            this.multipartHttpDatas.add(internalAttribute2);
            this.multipartHttpDatas.add(interfaceHttpData);
            this.globalBodySize += attribute2.length() + ((long) internalAttribute2.size());
            return;
        }
        if (interfaceHttpData instanceof FileUpload) {
            FileUpload fileUpload3 = (FileUpload) interfaceHttpData;
            InternalAttribute internalAttribute3 = new InternalAttribute(this.charset);
            if (!this.multipartHttpDatas.isEmpty()) {
                internalAttribute3.addValue("\r\n");
            }
            if (this.duringMixedMode) {
                FileUpload fileUpload4 = this.currentFileUpload;
                if (fileUpload4 == null || !fileUpload4.getName().equals(fileUpload3.getName())) {
                    internalAttribute3.addValue("--" + this.multipartMixedBoundary + "--");
                    this.multipartHttpDatas.add(internalAttribute3);
                    this.multipartMixedBoundary = null;
                    internalAttribute3 = new InternalAttribute(this.charset);
                    internalAttribute3.addValue("\r\n");
                    this.currentFileUpload = fileUpload3;
                    this.duringMixedMode = false;
                    z = false;
                }
            } else if (this.encoderMode == HttpPostRequestEncoder$EncoderMode.HTML5 || (fileUpload = this.currentFileUpload) == null || !fileUpload.getName().equals(fileUpload3.getName())) {
                this.currentFileUpload = fileUpload3;
                this.duringMixedMode = false;
                z = false;
            } else {
                initMixedMultipart();
                List<InterfaceHttpData> list = this.multipartHttpDatas;
                InternalAttribute internalAttribute4 = (InternalAttribute) list.get(list.size() - 2);
                this.globalBodySize -= (long) internalAttribute4.size();
                StringBuilder sb2 = new StringBuilder(this.multipartDataBoundary.length() + 139 + (this.multipartMixedBoundary.length() * 2) + fileUpload3.getFilename().length() + fileUpload3.getName().length());
                sb2.append("--");
                sb2.append(this.multipartDataBoundary);
                sb2.append("\r\n");
                AsciiString asciiString = HttpHeaderNames.CONTENT_DISPOSITION;
                sb2.append((CharSequence) asciiString);
                sb2.append(": ");
                sb2.append((CharSequence) HttpHeaderValues.FORM_DATA);
                sb2.append("; ");
                sb2.append((CharSequence) HttpHeaderValues.NAME);
                sb2.append("=\"");
                sb2.append(fileUpload3.getName());
                sb2.append("\"\r\n");
                sb2.append((CharSequence) HttpHeaderNames.CONTENT_TYPE);
                sb2.append(": ");
                sb2.append((CharSequence) HttpHeaderValues.MULTIPART_MIXED);
                sb2.append("; ");
                sb2.append((CharSequence) HttpHeaderValues.BOUNDARY);
                sb2.append('=');
                sb2.append(this.multipartMixedBoundary);
                sb2.append("\r\n\r\n--");
                sb2.append(this.multipartMixedBoundary);
                sb2.append("\r\n");
                sb2.append((CharSequence) asciiString);
                sb2.append(": ");
                sb2.append((CharSequence) HttpHeaderValues.ATTACHMENT);
                if (!fileUpload3.getFilename().isEmpty()) {
                    sb2.append("; ");
                    sb2.append((CharSequence) HttpHeaderValues.FILENAME);
                    sb2.append("=\"");
                    sb2.append(this.currentFileUpload.getFilename());
                    sb2.append(StringUtil.DOUBLE_QUOTE);
                }
                sb2.append("\r\n");
                internalAttribute4.setValue(sb2.toString(), 1);
                internalAttribute4.setValue("", 2);
                this.globalBodySize += (long) internalAttribute4.size();
                this.duringMixedMode = true;
                z = true;
            }
            if (z) {
                internalAttribute3.addValue("--" + this.multipartMixedBoundary + "\r\n");
                if (fileUpload3.getFilename().isEmpty()) {
                    internalAttribute3.addValue(((Object) HttpHeaderNames.CONTENT_DISPOSITION) + ": " + ((Object) HttpHeaderValues.ATTACHMENT) + "\r\n");
                } else {
                    internalAttribute3.addValue(((Object) HttpHeaderNames.CONTENT_DISPOSITION) + ": " + ((Object) HttpHeaderValues.ATTACHMENT) + "; " + ((Object) HttpHeaderValues.FILENAME) + "=\"" + fileUpload3.getFilename() + "\"\r\n");
                }
            } else {
                internalAttribute3.addValue("--" + this.multipartDataBoundary + "\r\n");
                if (fileUpload3.getFilename().isEmpty()) {
                    internalAttribute3.addValue(((Object) HttpHeaderNames.CONTENT_DISPOSITION) + ": " + ((Object) HttpHeaderValues.FORM_DATA) + "; " + ((Object) HttpHeaderValues.NAME) + "=\"" + fileUpload3.getName() + "\"\r\n");
                } else {
                    internalAttribute3.addValue(((Object) HttpHeaderNames.CONTENT_DISPOSITION) + ": " + ((Object) HttpHeaderValues.FORM_DATA) + "; " + ((Object) HttpHeaderValues.NAME) + "=\"" + fileUpload3.getName() + "\"; " + ((Object) HttpHeaderValues.FILENAME) + "=\"" + fileUpload3.getFilename() + "\"\r\n");
                }
            }
            internalAttribute3.addValue(((Object) HttpHeaderNames.CONTENT_LENGTH) + ": " + fileUpload3.length() + "\r\n");
            StringBuilder sb3 = new StringBuilder();
            sb3.append((Object) HttpHeaderNames.CONTENT_TYPE);
            sb3.append(": ");
            sb3.append(fileUpload3.getContentType());
            internalAttribute3.addValue(sb3.toString());
            String contentTransferEncoding = fileUpload3.getContentTransferEncoding();
            if (contentTransferEncoding != null) {
                HttpPostBodyUtil$TransferEncodingMechanism httpPostBodyUtil$TransferEncodingMechanism = HttpPostBodyUtil$TransferEncodingMechanism.BINARY;
                if (contentTransferEncoding.equals(httpPostBodyUtil$TransferEncodingMechanism.value())) {
                    internalAttribute3.addValue("\r\n" + ((Object) HttpHeaderNames.CONTENT_TRANSFER_ENCODING) + ": " + httpPostBodyUtil$TransferEncodingMechanism.value() + "\r\n\r\n");
                } else if (fileUpload3.getCharset() != null) {
                    internalAttribute3.addValue("; " + ((Object) HttpHeaderValues.CHARSET) + '=' + fileUpload3.getCharset().name() + "\r\n\r\n");
                } else {
                    internalAttribute3.addValue("\r\n\r\n");
                }
            } else if (fileUpload3.getCharset() != null) {
                internalAttribute3.addValue("; " + ((Object) HttpHeaderValues.CHARSET) + '=' + fileUpload3.getCharset().name() + "\r\n\r\n");
            } else {
                internalAttribute3.addValue("\r\n\r\n");
            }
            this.multipartHttpDatas.add(internalAttribute3);
            this.multipartHttpDatas.add(interfaceHttpData);
            this.globalBodySize += fileUpload3.length() + ((long) internalAttribute3.size());
        }
    }

    public void cleanFiles() {
        this.factory.cleanRequestHttpData(this.request);
    }

    public HttpRequest finalizeRequest() throws HttpPostRequestEncoder$ErrorDataEncoderException {
        if (this.headerFinalized) {
            throw new HttpPostRequestEncoder$ErrorDataEncoderException("Header already encoded");
        }
        if (this.isMultipart) {
            InternalAttribute internalAttribute = new InternalAttribute(this.charset);
            if (this.duringMixedMode) {
                internalAttribute.addValue("\r\n--" + this.multipartMixedBoundary + "--");
            }
            internalAttribute.addValue("\r\n--" + this.multipartDataBoundary + "--\r\n");
            this.multipartHttpDatas.add(internalAttribute);
            this.multipartMixedBoundary = null;
            this.currentFileUpload = null;
            this.duringMixedMode = false;
            this.globalBodySize += (long) internalAttribute.size();
        }
        this.headerFinalized = true;
        HttpHeaders httpHeadersHeaders = this.request.headers();
        AsciiString asciiString = HttpHeaderNames.CONTENT_TYPE;
        List<String> all = httpHeadersHeaders.getAll(asciiString);
        List<String> all2 = httpHeadersHeaders.getAll(HttpHeaderNames.TRANSFER_ENCODING);
        if (all != null) {
            httpHeadersHeaders.remove(asciiString);
            for (String str : all) {
                String lowerCase = str.toLowerCase();
                if (!lowerCase.startsWith(HttpHeaderValues.MULTIPART_FORM_DATA.toString()) && !lowerCase.startsWith(HttpHeaderValues.APPLICATION_X_WWW_FORM_URLENCODED.toString())) {
                    httpHeadersHeaders.add(HttpHeaderNames.CONTENT_TYPE, str);
                }
            }
        }
        if (this.isMultipart) {
            httpHeadersHeaders.add(HttpHeaderNames.CONTENT_TYPE, ((Object) HttpHeaderValues.MULTIPART_FORM_DATA) + "; " + ((Object) HttpHeaderValues.BOUNDARY) + '=' + this.multipartDataBoundary);
        } else {
            httpHeadersHeaders.add(HttpHeaderNames.CONTENT_TYPE, HttpHeaderValues.APPLICATION_X_WWW_FORM_URLENCODED);
        }
        long j = this.globalBodySize;
        if (!this.isMultipart) {
            j--;
        }
        this.iterator = this.multipartHttpDatas.listIterator();
        httpHeadersHeaders.set(HttpHeaderNames.CONTENT_LENGTH, String.valueOf(j));
        if (j > 8096 || this.isMultipart) {
            this.isChunked = true;
            if (all2 != null) {
                httpHeadersHeaders.remove(HttpHeaderNames.TRANSFER_ENCODING);
                for (String str2 : all2) {
                    if (!HttpHeaderValues.CHUNKED.contentEqualsIgnoreCase(str2)) {
                        httpHeadersHeaders.add(HttpHeaderNames.TRANSFER_ENCODING, str2);
                    }
                }
            }
            HttpUtil.setTransferEncodingChunked(this.request, true);
            return new HttpPostRequestEncoder$WrappedHttpRequest(this.request);
        }
        HttpContent httpContentNextChunk = nextChunk();
        HttpRequest httpRequest = this.request;
        if (!(httpRequest instanceof FullHttpRequest)) {
            return new HttpPostRequestEncoder$WrappedFullHttpRequest(httpRequest, httpContentNextChunk, null);
        }
        FullHttpRequest fullHttpRequest = (FullHttpRequest) httpRequest;
        ByteBuf byteBufContent = httpContentNextChunk.content();
        if (fullHttpRequest.content() != byteBufContent) {
            fullHttpRequest.content().clear().writeBytes(byteBufContent);
            byteBufContent.release();
        }
        return fullHttpRequest;
    }

    public List<InterfaceHttpData> getBodyListAttributes() {
        return this.bodyListDatas;
    }

    public boolean isChunked() {
        return this.isChunked;
    }

    @Override // io.netty.handler.stream.ChunkedInput
    public boolean isEndOfInput() throws Exception {
        return this.isLastChunkSent;
    }

    public boolean isMultipart() {
        return this.isMultipart;
    }

    @Override // io.netty.handler.stream.ChunkedInput
    public long length() {
        boolean z = this.isMultipart;
        long j = this.globalBodySize;
        return z ? j : j - 1;
    }

    @Override // io.netty.handler.stream.ChunkedInput
    public long progress() {
        return this.globalProgress;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.netty.handler.stream.ChunkedInput
    public HttpContent readChunk(ByteBufAllocator byteBufAllocator) throws Exception {
        if (this.isLastChunkSent) {
            return null;
        }
        HttpContent httpContentNextChunk = nextChunk();
        this.globalProgress += (long) httpContentNextChunk.content().readableBytes();
        return httpContentNextChunk;
    }

    public void setBodyHttpDatas(List<InterfaceHttpData> list) throws HttpPostRequestEncoder$ErrorDataEncoderException {
        ObjectUtil.checkNotNull(list, "datas");
        this.globalBodySize = 0L;
        this.bodyListDatas.clear();
        this.currentFileUpload = null;
        this.duringMixedMode = false;
        this.multipartHttpDatas.clear();
        Iterator<InterfaceHttpData> it = list.iterator();
        while (it.hasNext()) {
            addBodyHttpData(it.next());
        }
    }

    @Override // io.netty.handler.stream.ChunkedInput
    @Deprecated
    public /* bridge */ /* synthetic */ HttpContent readChunk(ChannelHandlerContext channelHandlerContext) throws Exception {
        return readChunk(channelHandlerContext);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.netty.handler.stream.ChunkedInput
    @Deprecated
    public HttpContent readChunk(ChannelHandlerContext channelHandlerContext) throws Exception {
        return readChunk(channelHandlerContext.alloc());
    }

    @Override // io.netty.handler.stream.ChunkedInput
    public /* bridge */ /* synthetic */ HttpContent readChunk(ByteBufAllocator byteBufAllocator) throws Exception {
        return readChunk(byteBufAllocator);
    }

    @Override // io.netty.handler.stream.ChunkedInput
    public void close() throws Exception {
    }

    public void addBodyFileUpload(String str, File file, String str2, boolean z) throws HttpPostRequestEncoder$ErrorDataEncoderException {
        addBodyFileUpload(str, file.getName(), file, str2, z);
    }

    public HttpPostRequestEncoder(HttpDataFactory httpDataFactory, HttpRequest httpRequest, boolean z) throws HttpPostRequestEncoder$ErrorDataEncoderException {
        this(httpDataFactory, httpRequest, z, HttpConstants.DEFAULT_CHARSET, HttpPostRequestEncoder$EncoderMode.RFC1738);
    }

    public HttpPostRequestEncoder(HttpRequest httpRequest, boolean z) throws HttpPostRequestEncoder$ErrorDataEncoderException {
        this(new DefaultHttpDataFactory(16384L), httpRequest, z, HttpConstants.DEFAULT_CHARSET, HttpPostRequestEncoder$EncoderMode.RFC1738);
    }
}
