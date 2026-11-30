package io.netty.handler.codec.http.multipart;

import defpackage.p42;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.http.HttpContent;
import io.netty.handler.codec.http.HttpRequest;
import io.netty.handler.codec.http.LastHttpContent;
import io.netty.handler.codec.http.QueryStringDecoder;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class HttpPostStandardRequestDecoder implements InterfaceHttpPostRequestDecoder {
    private final List<InterfaceHttpData> bodyListHttpData;
    private int bodyListHttpDataRank;
    private final Map<String, List<InterfaceHttpData>> bodyMapHttpData;
    private final Charset charset;
    private Attribute currentAttribute;
    private HttpPostRequestDecoder$MultiPartStatus currentStatus;
    private boolean destroyed;
    private int discardThreshold;
    private final HttpDataFactory factory;
    private boolean isLastChunk;
    private final HttpRequest request;
    private ByteBuf undecodedChunk;

    public HttpPostStandardRequestDecoder(HttpDataFactory httpDataFactory, HttpRequest httpRequest, Charset charset) {
        this.bodyListHttpData = new ArrayList();
        this.bodyMapHttpData = new TreeMap(CaseIgnoringComparator.INSTANCE);
        this.currentStatus = HttpPostRequestDecoder$MultiPartStatus.NOTSTARTED;
        this.discardThreshold = 10485760;
        this.request = (HttpRequest) ObjectUtil.checkNotNull(httpRequest, "request");
        this.charset = (Charset) ObjectUtil.checkNotNull(charset, "charset");
        this.factory = (HttpDataFactory) ObjectUtil.checkNotNull(httpDataFactory, "factory");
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
            uk5.a(HttpPostStandardRequestDecoder.class.getSimpleName().concat(" was destroyed already"));
        }
    }

    private static ByteBuf decodeAttribute(ByteBuf byteBuf, Charset charset) {
        if (byteBuf.forEachByte(new HttpPostStandardRequestDecoder$UrlEncodedDetector(null)) == -1) {
            return null;
        }
        ByteBuf byteBufBuffer = byteBuf.alloc().buffer(byteBuf.readableBytes());
        HttpPostStandardRequestDecoder$UrlDecoder httpPostStandardRequestDecoder$UrlDecoder = new HttpPostStandardRequestDecoder$UrlDecoder(byteBufBuffer);
        int iForEachByte = byteBuf.forEachByte(httpPostStandardRequestDecoder$UrlDecoder);
        if (HttpPostStandardRequestDecoder$UrlDecoder.access$100(httpPostStandardRequestDecoder$UrlDecoder) == 0) {
            return byteBufBuffer;
        }
        if (iForEachByte == -1) {
            iForEachByte = byteBuf.readableBytes() - 1;
        }
        int iAccess$100 = iForEachByte - (HttpPostStandardRequestDecoder$UrlDecoder.access$100(httpPostStandardRequestDecoder$UrlDecoder) - 1);
        byteBufBuffer.release();
        throw new HttpPostRequestDecoder$ErrorDataDecoderException(String.format("Invalid hex byte at index '%d' in string: '%s'", Integer.valueOf(iAccess$100), byteBuf.toString(charset)));
    }

    private void parseBody() {
        HttpPostRequestDecoder$MultiPartStatus httpPostRequestDecoder$MultiPartStatus = this.currentStatus;
        if (httpPostRequestDecoder$MultiPartStatus != HttpPostRequestDecoder$MultiPartStatus.PREEPILOGUE && httpPostRequestDecoder$MultiPartStatus != HttpPostRequestDecoder$MultiPartStatus.EPILOGUE) {
            parseBodyAttributes();
        } else if (this.isLastChunk) {
            this.currentStatus = HttpPostRequestDecoder$MultiPartStatus.EPILOGUE;
        }
    }

    private void parseBodyAttributes() {
        Attribute attribute;
        Attribute attribute2;
        ByteBuf byteBuf = this.undecodedChunk;
        if (byteBuf == null) {
            return;
        }
        if (!byteBuf.hasArray()) {
            parseBodyAttributesStandard();
            return;
        }
        HttpPostBodyUtil$SeekAheadOptimize httpPostBodyUtil$SeekAheadOptimize = new HttpPostBodyUtil$SeekAheadOptimize(this.undecodedChunk);
        int i = this.undecodedChunk.readerIndex();
        if (this.currentStatus == HttpPostRequestDecoder$MultiPartStatus.NOTSTARTED) {
            this.currentStatus = HttpPostRequestDecoder$MultiPartStatus.DISPOSITION;
        }
        while (true) {
            int i2 = i;
            while (true) {
                try {
                    int i3 = httpPostBodyUtil$SeekAheadOptimize.pos;
                    boolean z = true;
                    if (i3 < httpPostBodyUtil$SeekAheadOptimize.limit) {
                        byte[] bArr = httpPostBodyUtil$SeekAheadOptimize.bytes;
                        httpPostBodyUtil$SeekAheadOptimize.pos = i3 + 1;
                        char c = (char) (bArr[i3] & 255);
                        int i4 = i + 1;
                        int i5 = HttpPostStandardRequestDecoder$1.$SwitchMap$io$netty$handler$codec$http$multipart$HttpPostRequestDecoder$MultiPartStatus[this.currentStatus.ordinal()];
                        if (i5 != 1) {
                            if (i5 != 2) {
                                httpPostBodyUtil$SeekAheadOptimize.setReadPosition(0);
                                i = i4;
                            } else if (c == '&') {
                                this.currentStatus = HttpPostRequestDecoder$MultiPartStatus.DISPOSITION;
                                setFinalBuffer(this.undecodedChunk.retainedSlice(i2, i - i2));
                                i = i4;
                            } else if (c == '\r') {
                                int i6 = httpPostBodyUtil$SeekAheadOptimize.pos;
                                int i7 = httpPostBodyUtil$SeekAheadOptimize.limit;
                                if (i6 < i7) {
                                    byte[] bArr2 = httpPostBodyUtil$SeekAheadOptimize.bytes;
                                    httpPostBodyUtil$SeekAheadOptimize.pos = i6 + 1;
                                    char c2 = (char) (bArr2[i6] & 255);
                                    i4 = i + 2;
                                    if (c2 != '\n') {
                                        httpPostBodyUtil$SeekAheadOptimize.setReadPosition(0);
                                        throw new HttpPostRequestDecoder$ErrorDataDecoderException("Bad end of line");
                                    }
                                    this.currentStatus = HttpPostRequestDecoder$MultiPartStatus.PREEPILOGUE;
                                    httpPostBodyUtil$SeekAheadOptimize.setReadPosition(0);
                                    setFinalBuffer(this.undecodedChunk.retainedSlice(i2, i - i2));
                                    i = i4;
                                    i2 = i;
                                } else if (i7 <= 0) {
                                    i = i4;
                                }
                            } else {
                                if (c == '\n') {
                                    this.currentStatus = HttpPostRequestDecoder$MultiPartStatus.PREEPILOGUE;
                                    httpPostBodyUtil$SeekAheadOptimize.setReadPosition(0);
                                    setFinalBuffer(this.undecodedChunk.retainedSlice(i2, i - i2));
                                    i = i4;
                                    i2 = i;
                                }
                                i = i4;
                            }
                            z = false;
                        } else {
                            if (c == '=') {
                                this.currentStatus = HttpPostRequestDecoder$MultiPartStatus.FIELD;
                                this.currentAttribute = this.factory.createAttribute(this.request, decodeAttribute(this.undecodedChunk.toString(i2, i - i2, this.charset), this.charset));
                            } else {
                                if (c == '&') {
                                    this.currentStatus = HttpPostRequestDecoder$MultiPartStatus.DISPOSITION;
                                    String strDecodeAttribute = decodeAttribute(this.undecodedChunk.toString(i2, i - i2, this.charset), this.charset);
                                    if (!strDecodeAttribute.isEmpty()) {
                                        Attribute attributeCreateAttribute = this.factory.createAttribute(this.request, strDecodeAttribute);
                                        this.currentAttribute = attributeCreateAttribute;
                                        attributeCreateAttribute.setValue("");
                                        addHttpData(this.currentAttribute);
                                    }
                                    this.currentAttribute = null;
                                }
                                i = i4;
                            }
                            i = i4;
                        }
                    }
                    if (!this.isLastChunk || (attribute2 = this.currentAttribute) == null) {
                        if (z && (attribute = this.currentAttribute) != null && this.currentStatus == HttpPostRequestDecoder$MultiPartStatus.FIELD) {
                            attribute.addContent(this.undecodedChunk.retainedSlice(i2, i - i2), false);
                        }
                        this.undecodedChunk.readerIndex(i2);
                        return;
                    }
                    if (i > i2) {
                        setFinalBuffer(this.undecodedChunk.retainedSlice(i2, i - i2));
                    } else if (!attribute2.isCompleted()) {
                        setFinalBuffer(Unpooled.EMPTY_BUFFER);
                    }
                    try {
                        this.currentStatus = HttpPostRequestDecoder$MultiPartStatus.EPILOGUE;
                    } catch (HttpPostRequestDecoder$ErrorDataDecoderException e) {
                        e = e;
                        i2 = i;
                        this.undecodedChunk.readerIndex(i2);
                        throw e;
                    } catch (IOException e2) {
                        e = e2;
                        i2 = i;
                        this.undecodedChunk.readerIndex(i2);
                        p42.a(e);
                        return;
                    } catch (IllegalArgumentException e3) {
                        e = e3;
                        i2 = i;
                        this.undecodedChunk.readerIndex(i2);
                        p42.a(e);
                        return;
                    }
                    i2 = i;
                    this.undecodedChunk.readerIndex(i2);
                    return;
                } catch (HttpPostRequestDecoder$ErrorDataDecoderException e4) {
                    e = e4;
                } catch (IOException e5) {
                    e = e5;
                } catch (IllegalArgumentException e6) {
                    e = e6;
                }
            }
        }
    }

    private void parseBodyAttributesStandard() {
        Attribute attribute;
        Attribute attribute2;
        int i = this.undecodedChunk.readerIndex();
        if (this.currentStatus == HttpPostRequestDecoder$MultiPartStatus.NOTSTARTED) {
            this.currentStatus = HttpPostRequestDecoder$MultiPartStatus.DISPOSITION;
        }
        int i2 = i;
        boolean z = true;
        while (this.undecodedChunk.isReadable() && z) {
            try {
                char unsignedByte = (char) this.undecodedChunk.readUnsignedByte();
                int i3 = i + 1;
                int i4 = HttpPostStandardRequestDecoder$1.$SwitchMap$io$netty$handler$codec$http$multipart$HttpPostRequestDecoder$MultiPartStatus[this.currentStatus.ordinal()];
                if (i4 != 1) {
                    if (i4 != 2) {
                        z = false;
                    } else if (unsignedByte == '&') {
                        this.currentStatus = HttpPostRequestDecoder$MultiPartStatus.DISPOSITION;
                        setFinalBuffer(this.undecodedChunk.retainedSlice(i2, i - i2));
                        z = true;
                        i = i3;
                        i2 = i;
                    } else if (unsignedByte == '\r') {
                        if (this.undecodedChunk.isReadable()) {
                            int i5 = i + 2;
                            if (((char) this.undecodedChunk.readUnsignedByte()) != '\n') {
                                throw new HttpPostRequestDecoder$ErrorDataDecoderException("Bad end of line");
                            }
                            this.currentStatus = HttpPostRequestDecoder$MultiPartStatus.PREEPILOGUE;
                            setFinalBuffer(this.undecodedChunk.retainedSlice(i2, i - i2));
                            i = i5;
                            i2 = i;
                            z = false;
                        } else {
                            continue;
                        }
                    } else if (unsignedByte == '\n') {
                        this.currentStatus = HttpPostRequestDecoder$MultiPartStatus.PREEPILOGUE;
                        setFinalBuffer(this.undecodedChunk.retainedSlice(i2, i - i2));
                        z = false;
                        i = i3;
                        i2 = i;
                    }
                    i = i3;
                } else {
                    if (unsignedByte == '=') {
                        this.currentStatus = HttpPostRequestDecoder$MultiPartStatus.FIELD;
                        this.currentAttribute = this.factory.createAttribute(this.request, decodeAttribute(this.undecodedChunk.toString(i2, i - i2, this.charset), this.charset));
                    } else if (unsignedByte == '&') {
                        this.currentStatus = HttpPostRequestDecoder$MultiPartStatus.DISPOSITION;
                        String strDecodeAttribute = decodeAttribute(this.undecodedChunk.toString(i2, i - i2, this.charset), this.charset);
                        if (!strDecodeAttribute.isEmpty()) {
                            Attribute attributeCreateAttribute = this.factory.createAttribute(this.request, strDecodeAttribute);
                            this.currentAttribute = attributeCreateAttribute;
                            attributeCreateAttribute.setValue("");
                            addHttpData(this.currentAttribute);
                        }
                        this.currentAttribute = null;
                        z = true;
                    } else {
                        i = i3;
                    }
                    i = i3;
                    i2 = i;
                }
            } catch (HttpPostRequestDecoder$ErrorDataDecoderException e) {
                e = e;
            } catch (IOException e2) {
                e = e2;
            } catch (IllegalArgumentException e3) {
                e = e3;
            }
        }
        if (this.isLastChunk && (attribute2 = this.currentAttribute) != null) {
            if (i > i2) {
                setFinalBuffer(this.undecodedChunk.retainedSlice(i2, i - i2));
            } else if (!attribute2.isCompleted()) {
                setFinalBuffer(Unpooled.EMPTY_BUFFER);
            }
            try {
                this.currentStatus = HttpPostRequestDecoder$MultiPartStatus.EPILOGUE;
            } catch (HttpPostRequestDecoder$ErrorDataDecoderException e4) {
                i2 = i;
                e = e4;
                this.undecodedChunk.readerIndex(i2);
                throw e;
            } catch (IOException e5) {
                i2 = i;
                e = e5;
                this.undecodedChunk.readerIndex(i2);
                p42.a(e);
                return;
            } catch (IllegalArgumentException e6) {
                i2 = i;
                e = e6;
                this.undecodedChunk.readerIndex(i2);
                p42.a(e);
                return;
            }
        } else if (z && (attribute = this.currentAttribute) != null && this.currentStatus == HttpPostRequestDecoder$MultiPartStatus.FIELD) {
            attribute.addContent(this.undecodedChunk.retainedSlice(i2, i - i2), false);
        } else {
            i = i2;
        }
        this.undecodedChunk.readerIndex(i);
    }

    private void setFinalBuffer(ByteBuf byteBuf) throws IOException {
        this.currentAttribute.addContent(byteBuf, true);
        ByteBuf byteBufDecodeAttribute = decodeAttribute(this.currentAttribute.getByteBuf(), this.charset);
        if (byteBufDecodeAttribute != null) {
            this.currentAttribute.setContent(byteBufDecodeAttribute);
        }
        addHttpData(this.currentAttribute);
        this.currentAttribute = null;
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
        return this.currentAttribute;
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

    @Override // io.netty.handler.codec.http.multipart.InterfaceHttpPostRequestDecoder
    public int getDiscardThreshold() {
        return this.discardThreshold;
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
        return false;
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
    public HttpPostStandardRequestDecoder offer(HttpContent httpContent) {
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

    public HttpPostStandardRequestDecoder(HttpDataFactory httpDataFactory, HttpRequest httpRequest) {
        this(httpDataFactory, httpRequest, HttpConstants.DEFAULT_CHARSET);
    }

    public HttpPostStandardRequestDecoder(HttpRequest httpRequest) {
        this(new DefaultHttpDataFactory(16384L), httpRequest, HttpConstants.DEFAULT_CHARSET);
    }

    private static String decodeAttribute(String str, Charset charset) {
        try {
            return QueryStringDecoder.decodeComponent(str, charset);
        } catch (IllegalArgumentException e) {
            throw new HttpPostRequestDecoder$ErrorDataDecoderException("Bad string: '" + str + '\'', e);
        }
    }

    @Override // io.netty.handler.codec.http.multipart.InterfaceHttpPostRequestDecoder
    public /* bridge */ /* synthetic */ InterfaceHttpPostRequestDecoder offer(HttpContent httpContent) {
        return offer(httpContent);
    }
}
