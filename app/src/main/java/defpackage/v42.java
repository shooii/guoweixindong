package defpackage;

import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class v42 implements hn0 {
    public static final v42$b g = new v42$a();
    public final dy1 a;
    public final int b;
    public final v42$b c;
    public HttpURLConnection d;
    public InputStream e;
    public volatile boolean f;

    public v42(dy1 dy1Var, int i, v42$b v42_b) {
        this.a = dy1Var;
        this.b = i;
        this.c = v42_b;
    }

    public static int f(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException unused) {
            Log.isLoggable("HttpUrlFetcher", 3);
            return -1;
        }
    }

    public static boolean h(int i) {
        return i / 100 == 2;
    }

    public static boolean i(int i) {
        return i / 100 == 3;
    }

    @Override // defpackage.hn0
    public Class a() {
        return InputStream.class;
    }

    @Override // defpackage.hn0
    public void b() {
        InputStream inputStream = this.e;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.d;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.d = null;
    }

    public final HttpURLConnection c(URL url, Map map) throws k42 {
        try {
            HttpURLConnection httpURLConnectionA = this.c.a(url);
            for (Map$Entry map$Entry : map.entrySet()) {
                httpURLConnectionA.addRequestProperty((String) map$Entry.getKey(), (String) map$Entry.getValue());
            }
            httpURLConnectionA.setConnectTimeout(this.b);
            httpURLConnectionA.setReadTimeout(this.b);
            httpURLConnectionA.setUseCaches(false);
            httpURLConnectionA.setDoInput(true);
            httpURLConnectionA.setInstanceFollowRedirects(false);
            return httpURLConnectionA;
        } catch (IOException e) {
            throw new k42("URL.openConnection threw", 0, e);
        }
    }

    @Override // defpackage.hn0
    public void cancel() {
        this.f = true;
    }

    @Override // defpackage.hn0
    public void d(mx3 mx3Var, hn0$a hn0_a) {
        long jB = sn2.b();
        try {
            hn0_a.f(j(this.a.h(), 0, null, this.a.e()));
        } catch (IOException e) {
            Log.isLoggable("HttpUrlFetcher", 3);
            hn0_a.c(e);
        } finally {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + sn2.a(jB));
            }
        }
    }

    @Override // defpackage.hn0
    public qn0 e() {
        return qn0.REMOTE;
    }

    public final InputStream g(HttpURLConnection httpURLConnection) throws k42 {
        try {
            if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                InputStream inputStreamB = hk0.b(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
                this.e = inputStreamB;
                return inputStreamB;
            }
            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                httpURLConnection.getContentEncoding();
            }
            InputStream inputStream = httpURLConnection.getInputStream();
            this.e = inputStream;
            return inputStream;
        } catch (IOException e) {
            throw new k42("Failed to obtain InputStream", f(httpURLConnection), e);
        }
    }

    public final InputStream j(URL url, int i, URL url2, Map map) throws k42 {
        if (i >= 5) {
            throw new k42("Too many (> 5) redirects!", -1);
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new k42("In re-direct loop", -1);
                }
            } catch (URISyntaxException unused) {
            }
        }
        HttpURLConnection httpURLConnectionC = c(url, map);
        this.d = httpURLConnectionC;
        try {
            httpURLConnectionC.connect();
            this.e = this.d.getInputStream();
            if (this.f) {
                return null;
            }
            int iF = f(this.d);
            if (h(iF)) {
                return g(this.d);
            }
            if (!i(iF)) {
                if (iF == -1) {
                    throw new k42(iF);
                }
                try {
                    throw new k42(this.d.getResponseMessage(), iF);
                } catch (IOException e) {
                    throw new k42("Failed to get a response message", iF, e);
                }
            }
            String headerField = this.d.getHeaderField("Location");
            if (TextUtils.isEmpty(headerField)) {
                throw new k42("Received empty or null redirect url", iF);
            }
            try {
                URL url3 = new URL(url, headerField);
                b();
                return j(url3, i + 1, url, map);
            } catch (MalformedURLException e2) {
                throw new k42("Bad redirect url: " + headerField, iF, e2);
            }
        } catch (IOException e3) {
            throw new k42("Failed to connect or obtain data", f(this.d), e3);
        }
    }

    public v42(dy1 dy1Var, int i) {
        this(dy1Var, i, g);
    }
}
