package defpackage;

import android.net.TrafficStats;
import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import com.google.common.collect.r;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;
import java.util.zip.GZIPInputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class qt0 extends nn implements pn0 {
    public final boolean e;
    public final boolean f;
    public final int g;
    public final int h;
    public final String i;
    public final i42 j;
    public final i42 k;
    public final jw3 l;
    public final boolean m;
    public un0 n;
    public HttpURLConnection o;
    public InputStream p;
    public boolean q;
    public int r;
    public long s;
    public long t;

    public qt0(String str, int i, int i2, boolean z, boolean z2, i42 i42Var, jw3 jw3Var, boolean z3) {
        super(true);
        this.i = str;
        this.g = i;
        this.h = i2;
        this.e = z;
        this.f = z2;
        if (z && z2) {
            xm5.a("crossProtocolRedirectsForceOriginal should not be set if allowCrossProtocolRedirects is true");
            throw null;
        }
        this.j = i42Var;
        this.l = jw3Var;
        this.k = new i42();
        this.m = z3;
    }

    public static long u() {
        return Thread.currentThread().getId();
    }

    public static boolean w(HttpURLConnection httpURLConnection) {
        return "gzip".equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }

    public final int A(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.s;
        if (j != -1) {
            long j2 = j - this.t;
            if (j2 == 0) {
                return -1;
            }
            i2 = (int) Math.min(i2, j2);
        }
        int i3 = ((InputStream) f85.h(this.p)).read(bArr, i, i2);
        if (i3 == -1) {
            return -1;
        }
        this.t += (long) i3;
        p(i3);
        return i3;
    }

    public final void B(long j, un0 un0Var) throws IOException {
        if (j == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j > 0) {
            int i = ((InputStream) f85.h(this.p)).read(bArr, 0, (int) Math.min(j, PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM));
            if (Thread.currentThread().isInterrupted()) {
                throw new f42(new InterruptedIOException(), un0Var, 2000, 1);
            }
            if (i == -1) {
                throw new f42(un0Var, 2008, 1);
            }
            j -= (long) i;
            p(i);
        }
    }

    @Override // defpackage.pn0
    public long a(un0 un0Var) throws f42 {
        byte[] bArrB;
        this.n = un0Var;
        long j = 0;
        this.t = 0L;
        this.s = 0L;
        r(un0Var);
        try {
            TrafficStats.setThreadStatsTag((int) u());
            HttpURLConnection httpURLConnectionX = x(un0Var);
            this.o = httpURLConnectionX;
            this.r = httpURLConnectionX.getResponseCode();
            String responseMessage = httpURLConnectionX.getResponseMessage();
            int i = this.r;
            if (i < 200 || i > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionX.getHeaderFields();
                if (this.r == 416) {
                    if (un0Var.g == w42.c(httpURLConnectionX.getHeaderField("Content-Range"))) {
                        this.q = true;
                        s(un0Var);
                        long j2 = un0Var.h;
                        if (j2 != -1) {
                            return j2;
                        }
                        return 0L;
                    }
                }
                InputStream errorStream = httpURLConnectionX.getErrorStream();
                try {
                    bArrB = errorStream != null ? yu.b(errorStream) : f85.f;
                } catch (IOException unused) {
                    bArrB = f85.f;
                }
                byte[] bArr = bArrB;
                t();
                throw new h42(this.r, responseMessage, this.r == 416 ? new rn0(2008) : null, headerFields, un0Var, bArr);
            }
            String contentType = httpURLConnectionX.getContentType();
            jw3 jw3Var = this.l;
            if (jw3Var != null && !jw3Var.apply(contentType)) {
                t();
                throw new g42(contentType, un0Var);
            }
            if (this.r == 200) {
                long j3 = un0Var.g;
                if (j3 != 0) {
                    j = j3;
                }
            }
            boolean zW = w(httpURLConnectionX);
            if (zW) {
                this.s = un0Var.h;
            } else {
                long j4 = un0Var.h;
                if (j4 != -1) {
                    this.s = j4;
                } else {
                    long jB = w42.b(httpURLConnectionX.getHeaderField("Content-Length"), httpURLConnectionX.getHeaderField("Content-Range"));
                    this.s = jB != -1 ? jB - j : -1L;
                }
            }
            try {
                this.p = httpURLConnectionX.getInputStream();
                if (zW) {
                    this.p = new GZIPInputStream(this.p);
                }
                this.q = true;
                s(un0Var);
                try {
                    B(j, un0Var);
                    return this.s;
                } catch (IOException e) {
                    t();
                    if (e instanceof f42) {
                        throw ((f42) e);
                    }
                    throw new f42(e, un0Var, 2000, 1);
                }
            } catch (IOException e2) {
                t();
                throw new f42(e2, un0Var, 2000, 1);
            }
        } catch (IOException e3) {
            t();
            throw f42.createForIOException(e3, un0Var, 1);
        }
    }

    @Override // defpackage.pn0
    public void close() {
        try {
            InputStream inputStream = this.p;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    throw new f42(e, (un0) f85.h(this.n), 2000, 3);
                }
            }
            this.p = null;
            t();
            if (this.q) {
                this.q = false;
                q();
            }
            this.o = null;
            this.n = null;
            TrafficStats.clearThreadStatsTag();
        } catch (Throwable th) {
            this.p = null;
            t();
            if (this.q) {
                this.q = false;
                q();
            }
            this.o = null;
            this.n = null;
            TrafficStats.clearThreadStatsTag();
            throw th;
        }
    }

    @Override // defpackage.pn0
    public Map f() {
        HttpURLConnection httpURLConnection = this.o;
        return httpURLConnection == null ? r.of() : new qt0$c(httpURLConnection.getHeaderFields());
    }

    @Override // defpackage.pn0
    public Uri getUri() {
        HttpURLConnection httpURLConnection = this.o;
        if (httpURLConnection != null) {
            return Uri.parse(httpURLConnection.getURL().toString());
        }
        un0 un0Var = this.n;
        if (un0Var != null) {
            return un0Var.a;
        }
        return null;
    }

    @Override // defpackage.ln0
    public int read(byte[] bArr, int i, int i2) throws f42 {
        try {
            return A(bArr, i, i2);
        } catch (IOException e) {
            throw f42.createForIOException(e, (un0) f85.h(this.n), 2);
        }
    }

    public final void t() {
        HttpURLConnection httpURLConnection = this.o;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                nn2.d("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
        }
    }

    public final URL v(URL url, String str, un0 un0Var) throws f42 {
        if (str == null) {
            throw new f42("Null location redirect", un0Var, 2001, 1);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !"http".equals(protocol)) {
                throw new f42("Unsupported protocol redirect: " + protocol, un0Var, 2001, 1);
            }
            if (this.e || protocol.equals(url.getProtocol())) {
                return url2;
            }
            if (this.f) {
                try {
                    return new URL(url2.toString().replaceFirst(protocol, url.getProtocol()));
                } catch (MalformedURLException e) {
                    throw new f42(e, un0Var, 2001, 1);
                }
            }
            throw new f42("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", un0Var, 2001, 1);
        } catch (MalformedURLException e2) {
            throw new f42(e2, un0Var, 2001, 1);
        }
    }

    public final HttpURLConnection x(un0 un0Var) throws IOException {
        URL url = new URL(un0Var.a.toString());
        int i = un0Var.c;
        byte[] bArr = un0Var.d;
        long j = un0Var.g;
        long j2 = un0Var.h;
        int i2 = 1;
        boolean zD = un0Var.d(1);
        if (!this.e && !this.f && !this.m) {
            return y(url, i, bArr, j, j2, zD, true, un0Var.e);
        }
        int i3 = 0;
        while (true) {
            int i4 = i3 + 1;
            if (i3 > 20) {
                throw new f42(new NoRouteToHostException("Too many redirects: " + i4), un0Var, 2001, 1);
            }
            HttpURLConnection httpURLConnectionY = y(url, i, bArr, j, j2, zD, false, un0Var.e);
            int responseCode = httpURLConnectionY.getResponseCode();
            String headerField = httpURLConnectionY.getHeaderField("Location");
            if ((i == i2 || i == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                httpURLConnectionY.disconnect();
                url = v(url, headerField, un0Var);
            } else {
                if (i != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    return httpURLConnectionY;
                }
                httpURLConnectionY.disconnect();
                if (!this.m || responseCode != 302) {
                    bArr = null;
                    i = 1;
                }
                url = v(url, headerField, un0Var);
            }
            i3 = i4;
            i2 = 1;
        }
    }

    public final HttpURLConnection y(URL url, int i, byte[] bArr, long j, long j2, boolean z, boolean z2, Map map) throws IOException {
        HttpURLConnection httpURLConnectionZ = z(url);
        httpURLConnectionZ.setConnectTimeout(this.g);
        httpURLConnectionZ.setReadTimeout(this.h);
        HashMap map2 = new HashMap();
        i42 i42Var = this.j;
        if (i42Var != null) {
            map2.putAll(i42Var.a());
        }
        map2.putAll(this.k.a());
        map2.putAll(map);
        for (Map$Entry map$Entry : map2.entrySet()) {
            httpURLConnectionZ.setRequestProperty((String) map$Entry.getKey(), (String) map$Entry.getValue());
        }
        String strA = w42.a(j, j2);
        if (strA != null) {
            httpURLConnectionZ.setRequestProperty("Range", strA);
        }
        String str = this.i;
        if (str != null) {
            httpURLConnectionZ.setRequestProperty("User-Agent", str);
        }
        httpURLConnectionZ.setRequestProperty("Accept-Encoding", z ? "gzip" : "identity");
        httpURLConnectionZ.setInstanceFollowRedirects(z2);
        httpURLConnectionZ.setDoOutput(bArr != null);
        httpURLConnectionZ.setRequestMethod(un0.c(i));
        if (bArr == null) {
            httpURLConnectionZ.connect();
            return httpURLConnectionZ;
        }
        httpURLConnectionZ.setFixedLengthStreamingMode(bArr.length);
        httpURLConnectionZ.connect();
        OutputStream outputStream = httpURLConnectionZ.getOutputStream();
        outputStream.write(bArr);
        outputStream.close();
        return httpURLConnectionZ;
    }

    public HttpURLConnection z(URL url) {
        return (HttpURLConnection) url.openConnection();
    }

    public /* synthetic */ qt0(String str, int i, int i2, boolean z, boolean z2, i42 i42Var, jw3 jw3Var, boolean z3, qt0$a qt0_a) {
        this(str, i, i2, z, z2, i42Var, jw3Var, z3);
    }
}
