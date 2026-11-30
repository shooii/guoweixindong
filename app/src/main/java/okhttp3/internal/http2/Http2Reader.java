package okhttp3.internal.http2;

import defpackage.hi5;
import defpackage.ii5;
import defpackage.l34;
import defpackage.nc2;
import defpackage.z92;
import io.netty.handler.codec.dns.DnsRecord;
import io.netty.handler.codec.http2.Http2CodecUtil;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import okhttp3.internal.Util;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Http2Reader implements Closeable {
    public static final Http2Reader$Companion Companion = new Http2Reader$Companion(null);
    private static final Logger logger;
    private final boolean client;
    private final Http2Reader$ContinuationSource continuation;
    private final Hpack$Reader hpackReader;
    private final BufferedSource source;

    static {
        Logger logger2 = Logger.getLogger(Http2.class.getName());
        logger2.getClass();
        logger = logger2;
    }

    public Http2Reader(BufferedSource bufferedSource, boolean z) {
        bufferedSource.getClass();
        this.source = bufferedSource;
        this.client = z;
        Http2Reader$ContinuationSource http2Reader$ContinuationSource = new Http2Reader$ContinuationSource(bufferedSource);
        this.continuation = http2Reader$ContinuationSource;
        this.hpackReader = new Hpack$Reader(http2Reader$ContinuationSource, 4096, 0, 4, null);
    }

    public static final /* synthetic */ Logger access$getLogger$cp() {
        return logger;
    }

    private final void readData(Http2Reader$Handler http2Reader$Handler, int i, int i2, int i3) throws IOException {
        if (i3 == 0) {
            sk5.a("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
            return;
        }
        boolean z = (i2 & 1) != 0;
        if ((i2 & 32) != 0) {
            sk5.a("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
            return;
        }
        int iAnd = (i2 & 8) != 0 ? Util.and(this.source.readByte(), DnsRecord.CLASS_ANY) : 0;
        http2Reader$Handler.data(z, i3, this.source, Companion.lengthWithoutPadding(i, i2, iAnd));
        this.source.skip(iAnd);
    }

    private final void readGoAway(Http2Reader$Handler http2Reader$Handler, int i, int i2, int i3) throws IOException {
        if (i < 8) {
            hi5.a("TYPE_GOAWAY length < 8: ", i);
            return;
        }
        if (i3 != 0) {
            sk5.a("TYPE_GOAWAY streamId != 0");
            return;
        }
        int i4 = this.source.readInt();
        int i5 = this.source.readInt();
        int i6 = i - 8;
        ErrorCode errorCodeFromHttp2 = ErrorCode.Companion.fromHttp2(i5);
        if (errorCodeFromHttp2 == null) {
            hi5.a("TYPE_GOAWAY unexpected error code: ", i5);
            return;
        }
        ByteString byteString = ByteString.EMPTY;
        if (i6 > 0) {
            byteString = this.source.readByteString(i6);
        }
        http2Reader$Handler.goAway(i4, errorCodeFromHttp2, byteString);
    }

    private final List<Header> readHeaderBlock(int i, int i2, int i3, int i4) throws IOException {
        this.continuation.setLeft(i);
        Http2Reader$ContinuationSource http2Reader$ContinuationSource = this.continuation;
        http2Reader$ContinuationSource.setLength(http2Reader$ContinuationSource.getLeft());
        this.continuation.setPadding(i2);
        this.continuation.setFlags(i3);
        this.continuation.setStreamId(i4);
        this.hpackReader.readHeaders();
        return this.hpackReader.getAndResetHeaderList();
    }

    private final void readHeaders(Http2Reader$Handler http2Reader$Handler, int i, int i2, int i3) throws IOException {
        if (i3 == 0) {
            sk5.a("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
            return;
        }
        boolean z = (i2 & 1) != 0;
        int iAnd = (i2 & 8) != 0 ? Util.and(this.source.readByte(), DnsRecord.CLASS_ANY) : 0;
        if ((i2 & 32) != 0) {
            readPriority(http2Reader$Handler, i3);
            i -= 5;
        }
        http2Reader$Handler.headers(z, i3, -1, readHeaderBlock(Companion.lengthWithoutPadding(i, i2, iAnd), iAnd, i2, i3));
    }

    private final void readPing(Http2Reader$Handler http2Reader$Handler, int i, int i2, int i3) throws IOException {
        if (i != 8) {
            hi5.a("TYPE_PING length != 8: ", i);
        } else {
            if (i3 != 0) {
                sk5.a("TYPE_PING streamId != 0");
                return;
            }
            http2Reader$Handler.ping((i2 & 1) != 0, this.source.readInt(), this.source.readInt());
        }
    }

    private final void readPriority(Http2Reader$Handler http2Reader$Handler, int i, int i2, int i3) throws IOException {
        if (i != 5) {
            throw new IOException("TYPE_PRIORITY length: " + i + " != 5");
        }
        if (i3 != 0) {
            readPriority(http2Reader$Handler, i3);
        } else {
            sk5.a("TYPE_PRIORITY streamId == 0");
        }
    }

    private final void readPushPromise(Http2Reader$Handler http2Reader$Handler, int i, int i2, int i3) throws IOException {
        if (i3 == 0) {
            sk5.a("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        } else {
            int iAnd = (i2 & 8) != 0 ? Util.and(this.source.readByte(), DnsRecord.CLASS_ANY) : 0;
            http2Reader$Handler.pushPromise(i3, this.source.readInt() & Http2CodecUtil.MAX_INITIAL_WINDOW_SIZE, readHeaderBlock(Companion.lengthWithoutPadding(i - 4, i2, iAnd), iAnd, i2, i3));
        }
    }

    private final void readRstStream(Http2Reader$Handler http2Reader$Handler, int i, int i2, int i3) throws IOException {
        if (i != 4) {
            throw new IOException("TYPE_RST_STREAM length: " + i + " != 4");
        }
        if (i3 == 0) {
            sk5.a("TYPE_RST_STREAM streamId == 0");
            return;
        }
        int i4 = this.source.readInt();
        ErrorCode errorCodeFromHttp2 = ErrorCode.Companion.fromHttp2(i4);
        if (errorCodeFromHttp2 != null) {
            http2Reader$Handler.rstStream(i3, errorCodeFromHttp2);
        } else {
            hi5.a("TYPE_RST_STREAM unexpected error code: ", i4);
        }
    }

    private final void readSettings(Http2Reader$Handler http2Reader$Handler, int i, int i2, int i3) throws IOException {
        if (i3 != 0) {
            sk5.a("TYPE_SETTINGS streamId != 0");
            return;
        }
        if ((i2 & 1) != 0) {
            if (i == 0) {
                http2Reader$Handler.ackSettings();
                return;
            } else {
                sk5.a("FRAME_SIZE_ERROR ack frame should be empty!");
                return;
            }
        }
        if (i % 6 != 0) {
            hi5.a("TYPE_SETTINGS length % 6 != 0: ", i);
            return;
        }
        Settings settings = new Settings();
        z92 z92VarF = l34.f(l34.g(0, i), 6);
        int iA = z92VarF.a();
        int iC = z92VarF.c();
        int iD = z92VarF.d();
        if ((iD > 0 && iA <= iC) || (iD < 0 && iC <= iA)) {
            while (true) {
                int iAnd = Util.and(this.source.readShort(), 65535);
                int i4 = this.source.readInt();
                if (iAnd != 2) {
                    if (iAnd == 3) {
                        iAnd = 4;
                    } else if (iAnd != 4) {
                        if (iAnd == 5 && (i4 < 16384 || i4 > 16777215)) {
                            hi5.a("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: ", i4);
                            return;
                        }
                    } else {
                        if (i4 < 0) {
                            sk5.a("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                            return;
                        }
                        iAnd = 7;
                    }
                } else if (i4 != 0 && i4 != 1) {
                    sk5.a("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                    return;
                }
                settings.set(iAnd, i4);
                if (iA != iC) {
                    iA += iD;
                }
            }
        }
        http2Reader$Handler.settings(false, settings);
    }

    private final void readWindowUpdate(Http2Reader$Handler http2Reader$Handler, int i, int i2, int i3) throws IOException {
        if (i != 4) {
            hi5.a("TYPE_WINDOW_UPDATE length !=4: ", i);
            return;
        }
        long jAnd = Util.and(this.source.readInt(), 2147483647L);
        if (jAnd != 0) {
            http2Reader$Handler.windowUpdate(i3, jAnd);
        } else {
            sk5.a("windowSizeIncrement was 0");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.source.close();
    }

    public final boolean nextFrame(boolean z, Http2Reader$Handler http2Reader$Handler) throws IOException {
        http2Reader$Handler.getClass();
        try {
            this.source.require(9L);
            int medium = Util.readMedium(this.source);
            if (medium > 16384) {
                hi5.a("FRAME_SIZE_ERROR: ", medium);
                return false;
            }
            int iAnd = Util.and(this.source.readByte(), DnsRecord.CLASS_ANY);
            int iAnd2 = Util.and(this.source.readByte(), DnsRecord.CLASS_ANY);
            int i = this.source.readInt() & Http2CodecUtil.MAX_INITIAL_WINDOW_SIZE;
            Logger logger2 = logger;
            if (logger2.isLoggable(Level.FINE)) {
                logger2.fine(Http2.INSTANCE.frameLog(true, i, medium, iAnd, iAnd2));
            }
            if (z && iAnd != 4) {
                ii5.a("Expected a SETTINGS frame but was ", Http2.INSTANCE.formattedType$okhttp(iAnd));
                return false;
            }
            switch (iAnd) {
                case 0:
                    readData(http2Reader$Handler, medium, iAnd2, i);
                    return true;
                case 1:
                    readHeaders(http2Reader$Handler, medium, iAnd2, i);
                    return true;
                case 2:
                    readPriority(http2Reader$Handler, medium, iAnd2, i);
                    return true;
                case 3:
                    readRstStream(http2Reader$Handler, medium, iAnd2, i);
                    return true;
                case 4:
                    readSettings(http2Reader$Handler, medium, iAnd2, i);
                    return true;
                case 5:
                    readPushPromise(http2Reader$Handler, medium, iAnd2, i);
                    return true;
                case 6:
                    readPing(http2Reader$Handler, medium, iAnd2, i);
                    return true;
                case 7:
                    readGoAway(http2Reader$Handler, medium, iAnd2, i);
                    return true;
                case 8:
                    readWindowUpdate(http2Reader$Handler, medium, iAnd2, i);
                    return true;
                default:
                    this.source.skip(medium);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    public final void readConnectionPreface(Http2Reader$Handler http2Reader$Handler) throws IOException {
        http2Reader$Handler.getClass();
        if (this.client) {
            if (nextFrame(true, http2Reader$Handler)) {
                return;
            }
            sk5.a("Required SETTINGS preface not received");
            return;
        }
        BufferedSource bufferedSource = this.source;
        ByteString byteString = Http2.CONNECTION_PREFACE;
        ByteString byteString2 = bufferedSource.readByteString(byteString.size());
        Logger logger2 = logger;
        if (logger2.isLoggable(Level.FINE)) {
            logger2.fine(Util.format("<< CONNECTION " + byteString2.hex(), new Object[0]));
        }
        if (nc2.a(byteString, byteString2)) {
            return;
        }
        ii5.a("Expected a connection header but was ", byteString2.utf8());
    }

    private final void readPriority(Http2Reader$Handler http2Reader$Handler, int i) throws IOException {
        int i2 = this.source.readInt();
        http2Reader$Handler.priority(i, i2 & Http2CodecUtil.MAX_INITIAL_WINDOW_SIZE, Util.and(this.source.readByte(), DnsRecord.CLASS_ANY) + 1, (Integer.MIN_VALUE & i2) != 0);
    }
}
