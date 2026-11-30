package okhttp3;

import java.io.Closeable;
import java.io.IOException;
import okio.BufferedSource;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class MultipartReader$Part implements Closeable {
    private final BufferedSource body;
    private final Headers headers;

    public MultipartReader$Part(Headers headers, BufferedSource bufferedSource) {
        headers.getClass();
        bufferedSource.getClass();
        this.headers = headers;
        this.body = bufferedSource;
    }

    public final BufferedSource body() {
        return this.body;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.body.close();
    }

    public final Headers headers() {
        return this.headers;
    }
}
