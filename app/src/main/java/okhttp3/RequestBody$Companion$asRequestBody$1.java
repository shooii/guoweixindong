package okhttp3;

import defpackage.mc0;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import okio.BufferedSink;
import okio.Okio;
import okio.Source;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class RequestBody$Companion$asRequestBody$1 extends RequestBody {
    final /* synthetic */ MediaType $contentType;
    final /* synthetic */ File $this_asRequestBody;

    public RequestBody$Companion$asRequestBody$1(MediaType mediaType, File file) {
        this.$contentType = mediaType;
        this.$this_asRequestBody = file;
    }

    @Override // okhttp3.RequestBody
    public long contentLength() {
        return this.$this_asRequestBody.length();
    }

    @Override // okhttp3.RequestBody
    public MediaType contentType() {
        return this.$contentType;
    }

    @Override // okhttp3.RequestBody
    public void writeTo(BufferedSink bufferedSink) throws IllegalAccessException, IOException, InvocationTargetException {
        bufferedSink.getClass();
        Source source = Okio.source(this.$this_asRequestBody);
        try {
            bufferedSink.writeAll(source);
            mc0.a(source, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                mc0.a(source, th);
                throw th2;
            }
        }
    }
}
