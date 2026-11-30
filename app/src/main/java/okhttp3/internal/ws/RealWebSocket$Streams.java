package okhttp3.internal.ws;

import java.io.Closeable;
import okio.BufferedSink;
import okio.BufferedSource;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class RealWebSocket$Streams implements Closeable {
    private final boolean client;
    private final BufferedSink sink;
    private final BufferedSource source;

    public RealWebSocket$Streams(boolean z, BufferedSource bufferedSource, BufferedSink bufferedSink) {
        bufferedSource.getClass();
        bufferedSink.getClass();
        this.client = z;
        this.source = bufferedSource;
        this.sink = bufferedSink;
    }

    public final boolean getClient() {
        return this.client;
    }

    public final BufferedSink getSink() {
        return this.sink;
    }

    public final BufferedSource getSource() {
        return this.source;
    }
}
