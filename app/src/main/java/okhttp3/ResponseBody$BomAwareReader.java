package okhttp3;

import defpackage.y55;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import okhttp3.internal.Util;
import okio.BufferedSource;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ResponseBody$BomAwareReader extends Reader {
    private final Charset charset;
    private boolean closed;
    private Reader delegate;
    private final BufferedSource source;

    public ResponseBody$BomAwareReader(BufferedSource bufferedSource, Charset charset) {
        bufferedSource.getClass();
        charset.getClass();
        this.source = bufferedSource;
        this.charset = charset;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        y55 y55Var;
        this.closed = true;
        Reader reader = this.delegate;
        if (reader != null) {
            reader.close();
            y55Var = y55.a;
        } else {
            y55Var = null;
        }
        if (y55Var == null) {
            this.source.close();
        }
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i, int i2) throws IOException {
        cArr.getClass();
        if (this.closed) {
            sk5.a("Stream closed");
            return 0;
        }
        Reader inputStreamReader = this.delegate;
        if (inputStreamReader == null) {
            inputStreamReader = new InputStreamReader(this.source.inputStream(), Util.readBomAsCharset(this.source, this.charset));
            this.delegate = inputStreamReader;
        }
        return inputStreamReader.read(cArr, i, i2);
    }
}
