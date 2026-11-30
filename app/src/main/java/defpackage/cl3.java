package defpackage;

import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Map$Entry;
import java.util.concurrent.ExecutionException;
import okhttp3.CacheControl;
import okhttp3.Call;
import okhttp3.Call$Factory;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Request$Builder;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class cl3 extends nn implements pn0 {
    public final Call$Factory e;
    public final i42 f;
    public final String g;
    public final CacheControl h;
    public final i42 i;
    public final jw3 j;
    public un0 k;
    public Response l;
    public InputStream m;
    public boolean n;
    public long o;
    public long p;

    static {
        fu2.a("media3.datasource.okhttp");
    }

    public cl3(Call$Factory call$Factory, String str, CacheControl cacheControl, i42 i42Var, jw3 jw3Var) {
        super(true);
        this.e = (Call$Factory) fw3.n(call$Factory);
        this.g = str;
        this.h = cacheControl;
        this.i = i42Var;
        this.j = jw3Var;
        this.f = new i42();
    }

    private void t() {
        Response response = this.l;
        if (response != null) {
            ((ResponseBody) fw3.n(response.body())).close();
        }
        this.m = null;
    }

    private int w(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.o;
        if (j != -1) {
            long j2 = j - this.p;
            if (j2 == 0) {
                return -1;
            }
            i2 = (int) Math.min(i2, j2);
        }
        int i3 = ((InputStream) f85.h(this.m)).read(bArr, i, i2);
        if (i3 == -1) {
            return -1;
        }
        this.p += (long) i3;
        p(i3);
        return i3;
    }

    private void x(long j, un0 un0Var) throws f42 {
        if (j == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j > 0) {
            try {
                int i = ((InputStream) f85.h(this.m)).read(bArr, 0, (int) Math.min(j, PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM));
                if (Thread.currentThread().isInterrupted()) {
                    throw new InterruptedIOException();
                }
                if (i == -1) {
                    throw new f42(un0Var, 2008, 1);
                }
                j -= (long) i;
                p(i);
            } catch (IOException e) {
                if (!(e instanceof f42)) {
                    throw new f42(un0Var, 2000, 1);
                }
                throw ((f42) e);
            }
        }
    }

    @Override // defpackage.pn0
    public long a(un0 un0Var) throws f42 {
        byte[] bArrB;
        this.k = un0Var;
        long j = 0;
        this.p = 0L;
        this.o = 0L;
        r(un0Var);
        try {
            Response responseU = u(this.e.newCall(v(un0Var)));
            this.l = responseU;
            ResponseBody responseBody = (ResponseBody) fw3.n(responseU.body());
            this.m = responseBody.byteStream();
            int iCode = responseU.code();
            if (!responseU.isSuccessful()) {
                if (iCode == 416) {
                    if (un0Var.g == w42.c(responseU.headers().get("Content-Range"))) {
                        this.n = true;
                        s(un0Var);
                        long j2 = un0Var.h;
                        if (j2 != -1) {
                            return j2;
                        }
                        return 0L;
                    }
                }
                try {
                    bArrB = yu.b((InputStream) fw3.n(this.m));
                } catch (IOException unused) {
                    bArrB = f85.f;
                }
                byte[] bArr = bArrB;
                Map multimap = responseU.headers().toMultimap();
                t();
                throw new h42(iCode, responseU.message(), iCode == 416 ? new rn0(2008) : null, multimap, un0Var, bArr);
            }
            MediaType mediaTypeContentType = responseBody.contentType();
            String string = mediaTypeContentType != null ? mediaTypeContentType.toString() : "";
            jw3 jw3Var = this.j;
            if (jw3Var != null && !jw3Var.apply(string)) {
                t();
                throw new g42(string, un0Var);
            }
            if (iCode == 200) {
                long j3 = un0Var.g;
                if (j3 != 0) {
                    j = j3;
                }
            }
            long j4 = un0Var.h;
            if (j4 != -1) {
                this.o = j4;
            } else {
                long jContentLength = responseBody.contentLength();
                this.o = jContentLength != -1 ? jContentLength - j : -1L;
            }
            this.n = true;
            s(un0Var);
            try {
                x(j, un0Var);
                return this.o;
            } catch (f42 e) {
                t();
                throw e;
            }
        } catch (IOException e2) {
            throw f42.createForIOException(e2, un0Var, 1);
        }
    }

    @Override // defpackage.pn0
    public void close() {
        if (this.n) {
            this.n = false;
            q();
            t();
        }
        this.l = null;
        this.k = null;
    }

    @Override // defpackage.pn0
    public Map f() {
        Response response = this.l;
        return response == null ? Collections.EMPTY_MAP : response.headers().toMultimap();
    }

    @Override // defpackage.pn0
    public Uri getUri() {
        Response response = this.l;
        if (response != null) {
            return Uri.parse(response.request().url().toString());
        }
        un0 un0Var = this.k;
        if (un0Var != null) {
            return un0Var.a;
        }
        return null;
    }

    @Override // defpackage.ln0
    public int read(byte[] bArr, int i, int i2) throws f42 {
        try {
            return w(bArr, i, i2);
        } catch (IOException e) {
            throw f42.createForIOException(e, (un0) f85.h(this.k), 2);
        }
    }

    public final Response u(Call call) throws IOException {
        wf4 wf4VarZ = wf4.z();
        call.enqueue(new cl3$a(this, wf4VarZ));
        try {
            return (Response) wf4VarZ.get();
        } catch (InterruptedException unused) {
            call.cancel();
            throw new InterruptedIOException();
        } catch (ExecutionException e) {
            throw new IOException(e);
        }
    }

    public final Request v(un0 un0Var) throws f42 {
        long j = un0Var.g;
        long j2 = un0Var.h;
        HttpUrl httpUrl = HttpUrl.parse(un0Var.a.toString());
        if (httpUrl == null) {
            throw new f42("Malformed URL", un0Var, 1004, 1);
        }
        Request$Builder request$BuilderUrl = new Request$Builder().url(httpUrl);
        CacheControl cacheControl = this.h;
        if (cacheControl != null) {
            request$BuilderUrl.cacheControl(cacheControl);
        }
        HashMap map = new HashMap();
        i42 i42Var = this.i;
        if (i42Var != null) {
            map.putAll(i42Var.a());
        }
        map.putAll(this.f.a());
        map.putAll(un0Var.e);
        for (Map$Entry map$Entry : map.entrySet()) {
            request$BuilderUrl.header((String) map$Entry.getKey(), (String) map$Entry.getValue());
        }
        String strA = w42.a(j, j2);
        if (strA != null) {
            request$BuilderUrl.addHeader("Range", strA);
        }
        String str = this.g;
        if (str != null) {
            request$BuilderUrl.addHeader("User-Agent", str);
        }
        if (!un0Var.d(1)) {
            request$BuilderUrl.addHeader("Accept-Encoding", "identity");
        }
        byte[] bArr = un0Var.d;
        request$BuilderUrl.method(un0Var.b(), bArr != null ? RequestBody.create(bArr) : un0Var.c == 2 ? RequestBody.create(f85.f) : null);
        return request$BuilderUrl.build();
    }

    public /* synthetic */ cl3(Call$Factory call$Factory, String str, CacheControl cacheControl, i42 i42Var, jw3 jw3Var, cl3$a cl3_a) {
        this(call$Factory, str, cacheControl, i42Var, jw3Var);
    }
}
