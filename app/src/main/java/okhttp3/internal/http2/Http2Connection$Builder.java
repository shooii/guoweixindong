package okhttp3.internal.http2;

import defpackage.nc2;
import java.io.IOException;
import java.net.Socket;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.TaskRunner;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Http2Connection$Builder {
    private boolean client;
    public String connectionName;
    private Http2Connection$Listener listener;
    private int pingIntervalMillis;
    private PushObserver pushObserver;
    public BufferedSink sink;
    public Socket socket;
    public BufferedSource source;
    private final TaskRunner taskRunner;

    public Http2Connection$Builder(boolean z, TaskRunner taskRunner) {
        taskRunner.getClass();
        this.client = z;
        this.taskRunner = taskRunner;
        this.listener = Http2Connection$Listener.REFUSE_INCOMING_STREAMS;
        this.pushObserver = PushObserver.CANCEL;
    }

    public static /* synthetic */ Http2Connection$Builder socket$default(Http2Connection$Builder http2Connection$Builder, Socket socket, String str, BufferedSource bufferedSource, BufferedSink bufferedSink, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            str = Util.peerName(socket);
        }
        if ((i & 4) != 0) {
            bufferedSource = Okio.buffer(Okio.source(socket));
        }
        if ((i & 8) != 0) {
            bufferedSink = Okio.buffer(Okio.sink(socket));
        }
        return http2Connection$Builder.socket(socket, str, bufferedSource, bufferedSink);
    }

    public final Http2Connection build() {
        return new Http2Connection(this);
    }

    public final boolean getClient$okhttp() {
        return this.client;
    }

    public final String getConnectionName$okhttp() {
        String str = this.connectionName;
        if (str != null) {
            return str;
        }
        nc2.f("connectionName");
        return null;
    }

    public final Http2Connection$Listener getListener$okhttp() {
        return this.listener;
    }

    public final int getPingIntervalMillis$okhttp() {
        return this.pingIntervalMillis;
    }

    public final PushObserver getPushObserver$okhttp() {
        return this.pushObserver;
    }

    public final BufferedSink getSink$okhttp() {
        BufferedSink bufferedSink = this.sink;
        if (bufferedSink != null) {
            return bufferedSink;
        }
        nc2.f("sink");
        return null;
    }

    public final Socket getSocket$okhttp() {
        Socket socket = this.socket;
        if (socket != null) {
            return socket;
        }
        nc2.f("socket");
        return null;
    }

    public final BufferedSource getSource$okhttp() {
        BufferedSource bufferedSource = this.source;
        if (bufferedSource != null) {
            return bufferedSource;
        }
        nc2.f("source");
        return null;
    }

    public final TaskRunner getTaskRunner$okhttp() {
        return this.taskRunner;
    }

    public final Http2Connection$Builder listener(Http2Connection$Listener http2Connection$Listener) {
        http2Connection$Listener.getClass();
        this.listener = http2Connection$Listener;
        return this;
    }

    public final Http2Connection$Builder pingIntervalMillis(int i) {
        this.pingIntervalMillis = i;
        return this;
    }

    public final Http2Connection$Builder pushObserver(PushObserver pushObserver) {
        pushObserver.getClass();
        this.pushObserver = pushObserver;
        return this;
    }

    public final void setClient$okhttp(boolean z) {
        this.client = z;
    }

    public final void setConnectionName$okhttp(String str) {
        str.getClass();
        this.connectionName = str;
    }

    public final void setListener$okhttp(Http2Connection$Listener http2Connection$Listener) {
        http2Connection$Listener.getClass();
        this.listener = http2Connection$Listener;
    }

    public final void setPingIntervalMillis$okhttp(int i) {
        this.pingIntervalMillis = i;
    }

    public final void setPushObserver$okhttp(PushObserver pushObserver) {
        pushObserver.getClass();
        this.pushObserver = pushObserver;
    }

    public final void setSink$okhttp(BufferedSink bufferedSink) {
        bufferedSink.getClass();
        this.sink = bufferedSink;
    }

    public final void setSocket$okhttp(Socket socket) {
        socket.getClass();
        this.socket = socket;
    }

    public final void setSource$okhttp(BufferedSource bufferedSource) {
        bufferedSource.getClass();
        this.source = bufferedSource;
    }

    public final Http2Connection$Builder socket(Socket socket, String str, BufferedSource bufferedSource, BufferedSink bufferedSink) throws IOException {
        String str2;
        socket.getClass();
        str.getClass();
        bufferedSource.getClass();
        bufferedSink.getClass();
        setSocket$okhttp(socket);
        if (this.client) {
            str2 = Util.okHttpName + ' ' + str;
        } else {
            str2 = "MockWebServer " + str;
        }
        setConnectionName$okhttp(str2);
        setSource$okhttp(bufferedSource);
        setSink$okhttp(bufferedSink);
        return this;
    }

    public final Http2Connection$Builder socket(Socket socket, String str) throws IOException {
        socket.getClass();
        str.getClass();
        return socket$default(this, socket, str, null, null, 12, null);
    }

    public final Http2Connection$Builder socket(Socket socket, String str, BufferedSource bufferedSource) throws IOException {
        socket.getClass();
        str.getClass();
        bufferedSource.getClass();
        return socket$default(this, socket, str, bufferedSource, null, 8, null);
    }

    public final Http2Connection$Builder socket(Socket socket) throws IOException {
        socket.getClass();
        return socket$default(this, socket, null, null, null, 14, null);
    }
}
