package okhttp3.internal.http2;

import defpackage.ev1;
import defpackage.p44;
import defpackage.y55;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import okhttp3.internal.Util;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Http2Connection$ReaderRunnable implements Http2Reader$Handler, ev1 {
    private final Http2Reader reader;
    final /* synthetic */ Http2Connection this$0;

    public Http2Connection$ReaderRunnable(Http2Connection http2Connection, Http2Reader http2Reader) {
        http2Reader.getClass();
        this.this$0 = http2Connection;
        this.reader = http2Reader;
    }

    @Override // okhttp3.internal.http2.Http2Reader$Handler
    public void alternateService(int i, String str, ByteString byteString, String str2, int i2, long j) {
        str.getClass();
        byteString.getClass();
        str2.getClass();
    }

    public final void applyAndAckSettings(boolean z, Settings settings) {
        long initialWindowSize;
        int i;
        Http2Stream[] http2StreamArr;
        settings.getClass();
        p44 p44Var = new p44();
        Http2Writer writer = this.this$0.getWriter();
        Http2Connection http2Connection = this.this$0;
        synchronized (writer) {
            synchronized (http2Connection) {
                try {
                    Settings peerSettings = http2Connection.getPeerSettings();
                    if (!z) {
                        Settings settings2 = new Settings();
                        settings2.merge(peerSettings);
                        settings2.merge(settings);
                        settings = settings2;
                    }
                    p44Var.element = settings;
                    initialWindowSize = ((long) settings.getInitialWindowSize()) - ((long) peerSettings.getInitialWindowSize());
                    http2StreamArr = (initialWindowSize == 0 || http2Connection.getStreams$okhttp().isEmpty()) ? null : (Http2Stream[]) http2Connection.getStreams$okhttp().values().toArray(new Http2Stream[0]);
                    http2Connection.setPeerSettings((Settings) p44Var.element);
                    Http2Connection.access$getSettingsListenerQueue$p(http2Connection).schedule(new Http2Connection$ReaderRunnable$applyAndAckSettings$lambda$7$lambda$6$$inlined$execute$default$1(http2Connection.getConnectionName$okhttp() + " onSettings", true, http2Connection, p44Var), 0L);
                    y55 y55Var = y55.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            try {
                http2Connection.getWriter().applyAndAckSettings((Settings) p44Var.element);
            } catch (IOException e) {
                Http2Connection.access$failConnection(http2Connection, e);
            }
            y55 y55Var2 = y55.a;
        }
        if (http2StreamArr != null) {
            for (Http2Stream http2Stream : http2StreamArr) {
                synchronized (http2Stream) {
                    http2Stream.addBytesToWriteWindow(initialWindowSize);
                    y55 y55Var3 = y55.a;
                }
            }
        }
    }

    @Override // okhttp3.internal.http2.Http2Reader$Handler
    public void data(boolean z, int i, BufferedSource bufferedSource, int i2) throws IOException {
        bufferedSource.getClass();
        boolean zPushedStream$okhttp = this.this$0.pushedStream$okhttp(i);
        Http2Connection http2Connection = this.this$0;
        if (zPushedStream$okhttp) {
            http2Connection.pushDataLater$okhttp(i, bufferedSource, i2, z);
            return;
        }
        Http2Stream stream = http2Connection.getStream(i);
        if (stream == null) {
            this.this$0.writeSynResetLater$okhttp(i, ErrorCode.PROTOCOL_ERROR);
            long j = i2;
            this.this$0.updateConnectionFlowControl$okhttp(j);
            bufferedSource.skip(j);
            return;
        }
        stream.receiveData(bufferedSource, i2);
        if (z) {
            stream.receiveHeaders(Util.EMPTY_HEADERS, true);
        }
    }

    public final Http2Reader getReader$okhttp() {
        return this.reader;
    }

    @Override // okhttp3.internal.http2.Http2Reader$Handler
    public void goAway(int i, ErrorCode errorCode, ByteString byteString) {
        int i2;
        Object[] array;
        errorCode.getClass();
        byteString.getClass();
        byteString.size();
        Http2Connection http2Connection = this.this$0;
        synchronized (http2Connection) {
            array = http2Connection.getStreams$okhttp().values().toArray(new Http2Stream[0]);
            Http2Connection.access$setShutdown$p(http2Connection, true);
            y55 y55Var = y55.a;
        }
        for (Http2Stream http2Stream : (Http2Stream[]) array) {
            if (http2Stream.getId() > i && http2Stream.isLocallyInitiated()) {
                http2Stream.receiveRstStream(ErrorCode.REFUSED_STREAM);
                this.this$0.removeStream$okhttp(http2Stream.getId());
            }
        }
    }

    @Override // okhttp3.internal.http2.Http2Reader$Handler
    public void headers(boolean z, int i, int i2, List<Header> list) {
        list.getClass();
        boolean zPushedStream$okhttp = this.this$0.pushedStream$okhttp(i);
        Http2Connection http2Connection = this.this$0;
        if (zPushedStream$okhttp) {
            http2Connection.pushHeadersLater$okhttp(i, list, z);
            return;
        }
        synchronized (http2Connection) {
            Http2Stream stream = http2Connection.getStream(i);
            if (stream != null) {
                y55 y55Var = y55.a;
                stream.receiveHeaders(Util.toHeaders(list), z);
                return;
            }
            if (Http2Connection.access$isShutdown$p(http2Connection)) {
                return;
            }
            if (i <= http2Connection.getLastGoodStreamId$okhttp()) {
                return;
            }
            if (i % 2 == http2Connection.getNextStreamId$okhttp() % 2) {
                return;
            }
            Http2Stream http2Stream = new Http2Stream(i, http2Connection, false, z, Util.toHeaders(list));
            http2Connection.setLastGoodStreamId$okhttp(i);
            http2Connection.getStreams$okhttp().put(Integer.valueOf(i), http2Stream);
            Http2Connection.access$getTaskRunner$p(http2Connection).newQueue().schedule(new Http2Connection$ReaderRunnable$headers$lambda$2$$inlined$execute$default$1(http2Connection.getConnectionName$okhttp() + '[' + i + "] onStream", true, http2Connection, http2Stream), 0L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.io.Closeable, okhttp3.internal.http2.Http2Reader] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public void m249invoke() throws Throwable {
        ErrorCode errorCode;
        ErrorCode errorCode2 = ErrorCode.INTERNAL_ERROR;
        IOException e = null;
        try {
            try {
                this.reader.readConnectionPreface(this);
                while (this.reader.nextFrame(false, this)) {
                }
                ErrorCode errorCode3 = ErrorCode.NO_ERROR;
                try {
                    errorCode2 = ErrorCode.CANCEL;
                    this.this$0.close$okhttp(errorCode3, errorCode2, null);
                    errorCode = errorCode3;
                } catch (IOException e2) {
                    e = e2;
                    errorCode2 = ErrorCode.PROTOCOL_ERROR;
                    Http2Connection http2Connection = this.this$0;
                    http2Connection.close$okhttp(errorCode2, errorCode2, e);
                    errorCode = http2Connection;
                }
            } catch (Throwable th) {
                th = th;
                this.this$0.close$okhttp(errorCode, errorCode2, e);
                Util.closeQuietly(this.reader);
                throw th;
            }
        } catch (IOException e3) {
            e = e3;
        } catch (Throwable th2) {
            th = th2;
            errorCode = errorCode2;
            this.this$0.close$okhttp(errorCode, errorCode2, e);
            Util.closeQuietly(this.reader);
            throw th;
        }
        this = this.reader;
        Util.closeQuietly((Closeable) this);
    }

    @Override // okhttp3.internal.http2.Http2Reader$Handler
    public void ping(boolean z, int i, int i2) {
        Http2Connection http2Connection = this.this$0;
        if (!z) {
            Http2Connection.access$getWriterQueue$p(http2Connection).schedule(new Http2Connection$ReaderRunnable$ping$$inlined$execute$default$1(this.this$0.getConnectionName$okhttp() + " ping", true, this.this$0, i, i2), 0L);
            return;
        }
        synchronized (http2Connection) {
            try {
                if (i == 1) {
                    Http2Connection.access$setIntervalPongsReceived$p(http2Connection, Http2Connection.access$getIntervalPongsReceived$p(http2Connection) + 1);
                } else if (i != 2) {
                    if (i == 3) {
                        Http2Connection.access$setAwaitPongsReceived$p(http2Connection, Http2Connection.access$getAwaitPongsReceived$p(http2Connection) + 1);
                        http2Connection.getClass();
                        http2Connection.notifyAll();
                    }
                    y55 y55Var = y55.a;
                } else {
                    Http2Connection.access$setDegradedPongsReceived$p(http2Connection, Http2Connection.access$getDegradedPongsReceived$p(http2Connection) + 1);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // okhttp3.internal.http2.Http2Reader$Handler
    public void pushPromise(int i, int i2, List<Header> list) throws Throwable {
        list.getClass();
        this.this$0.pushRequestLater$okhttp(i2, list);
    }

    @Override // okhttp3.internal.http2.Http2Reader$Handler
    public void rstStream(int i, ErrorCode errorCode) {
        errorCode.getClass();
        boolean zPushedStream$okhttp = this.this$0.pushedStream$okhttp(i);
        Http2Connection http2Connection = this.this$0;
        if (zPushedStream$okhttp) {
            http2Connection.pushResetLater$okhttp(i, errorCode);
            return;
        }
        Http2Stream http2StreamRemoveStream$okhttp = http2Connection.removeStream$okhttp(i);
        if (http2StreamRemoveStream$okhttp != null) {
            http2StreamRemoveStream$okhttp.receiveRstStream(errorCode);
        }
    }

    @Override // okhttp3.internal.http2.Http2Reader$Handler
    public void settings(boolean z, Settings settings) {
        settings.getClass();
        Http2Connection.access$getWriterQueue$p(this.this$0).schedule(new Http2Connection$ReaderRunnable$settings$$inlined$execute$default$1(this.this$0.getConnectionName$okhttp() + " applyAndAckSettings", true, this, z, settings), 0L);
    }

    @Override // okhttp3.internal.http2.Http2Reader$Handler
    public void windowUpdate(int i, long j) {
        Http2Connection http2Connection = this.this$0;
        if (i == 0) {
            synchronized (http2Connection) {
                Http2Connection.access$setWriteBytesMaximum$p(http2Connection, http2Connection.getWriteBytesMaximum() + j);
                http2Connection.notifyAll();
                y55 y55Var = y55.a;
            }
            return;
        }
        Http2Stream stream = http2Connection.getStream(i);
        if (stream != null) {
            synchronized (stream) {
                stream.addBytesToWriteWindow(j);
                y55 y55Var2 = y55.a;
            }
        }
    }

    @Override // okhttp3.internal.http2.Http2Reader$Handler
    public void ackSettings() {
    }

    @Override // defpackage.ev1
    public /* bridge */ /* synthetic */ Object invoke() throws Throwable {
        m249invoke();
        return y55.a;
    }

    @Override // okhttp3.internal.http2.Http2Reader$Handler
    public void priority(int i, int i2, int i3, boolean z) {
    }
}
