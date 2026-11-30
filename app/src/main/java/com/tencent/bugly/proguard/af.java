package com.tencent.bugly.proguard;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import com.iflytek.sparkchain.utils.Encrypter;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Proxy$Type;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class af {
    static af a;
    protected Context b;
    public Map<String, String> c = null;

    public af(Context context) {
        this.b = context;
    }

    private static byte[] b(HttpURLConnection httpURLConnection) {
        BufferedInputStream bufferedInputStream;
        if (httpURLConnection == null) {
            return null;
        }
        try {
            bufferedInputStream = new BufferedInputStream(httpURLConnection.getInputStream());
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[Encrypter.BUFFER_SIZE];
                while (true) {
                    int i = bufferedInputStream.read(bArr);
                    if (i <= 0) {
                        byteArrayOutputStream.flush();
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        try {
                            bufferedInputStream.close();
                            return byteArray;
                        } catch (Throwable th) {
                            th.printStackTrace();
                            return byteArray;
                        }
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    if (!al.a(th)) {
                        th.printStackTrace();
                    }
                    return null;
                } finally {
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (Throwable th3) {
                            th3.printStackTrace();
                        }
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedInputStream = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0099 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x00f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x007d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x0183 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x008e  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b2 A[Catch: all -> 0x00d8, IOException -> 0x00df, TryCatch #4 {all -> 0x00d8, blocks: (B:25:0x0099, B:27:0x009f, B:29:0x00b2, B:34:0x00c6, B:86:0x015f, B:88:0x0165, B:32:0x00c2, B:71:0x0133, B:74:0x013d, B:56:0x00f6, B:58:0x00fe, B:69:0x0122), top: B:114:0x0099 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00be  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c2 A[Catch: all -> 0x00d8, IOException -> 0x00df, TRY_LEAVE, TryCatch #4 {all -> 0x00d8, blocks: (B:25:0x0099, B:27:0x009f, B:29:0x00b2, B:34:0x00c6, B:86:0x015f, B:88:0x0165, B:32:0x00c2, B:71:0x0133, B:74:0x013d, B:56:0x00f6, B:58:0x00fe, B:69:0x0122), top: B:114:0x0099 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00fe A[Catch: all -> 0x00d8, IOException -> 0x011d, TRY_LEAVE, TryCatch #4 {all -> 0x00d8, blocks: (B:25:0x0099, B:27:0x009f, B:29:0x00b2, B:34:0x00c6, B:86:0x015f, B:88:0x0165, B:32:0x00c2, B:71:0x0133, B:74:0x013d, B:56:0x00f6, B:58:0x00fe, B:69:0x0122), top: B:114:0x0099 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0120  */
    /* JADX WARN: Code duplicated, block: B:73:0x013c  */
    /* JADX WARN: Code duplicated, block: B:80:0x014b A[PHI: r0 r10 r11 r12 r17 r18
  0x014b: PHI (r0v15 'th' java.lang.Throwable) = (r0v18 'th' java.lang.Throwable), (r0v30 'th' java.lang.Throwable) binds: [B:93:0x0171, B:79:0x0149] A[DONT_GENERATE, DONT_INLINE]
  0x014b: PHI (r10v5 java.lang.String) = (r10v7 java.lang.String), (r10v10 java.lang.String) binds: [B:93:0x0171, B:79:0x0149] A[DONT_GENERATE, DONT_INLINE]
  0x014b: PHI (r11v6 int) = (r11v8 int), (r11v10 int) binds: [B:93:0x0171, B:79:0x0149] A[DONT_GENERATE, DONT_INLINE]
  0x014b: PHI (r12v6 int) = (r12v8 int), (r12v12 int) binds: [B:93:0x0171, B:79:0x0149] A[DONT_GENERATE, DONT_INLINE]
  0x014b: PHI (r17v7 byte[]) = (r17v9 byte[]), (r17v10 byte[]) binds: [B:93:0x0171, B:79:0x0149] A[DONT_GENERATE, DONT_INLINE]
  0x014b: PHI (r18v4 int) = (r18v6 int), (r18v10 int) binds: [B:93:0x0171, B:79:0x0149] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:88:0x0165 A[Catch: all -> 0x00d8, TRY_LEAVE, TryCatch #4 {all -> 0x00d8, blocks: (B:25:0x0099, B:27:0x009f, B:29:0x00b2, B:34:0x00c6, B:86:0x015f, B:88:0x0165, B:32:0x00c2, B:71:0x0133, B:74:0x013d, B:56:0x00f6, B:58:0x00fe, B:69:0x0122), top: B:114:0x0099 }] */
    public final byte[] a(String str, byte[] bArr, aj ajVar, Map<String, String> map) {
        long j;
        int i;
        String strC;
        int i2;
        HttpURLConnection httpURLConnectionA;
        byte[] bArr2;
        Throwable th;
        int responseCode;
        String headerField;
        long contentLength;
        byte[] bArrB;
        long length;
        byte[] bArr3 = null;
        int i3 = 0;
        if (str == null) {
            al.e("Failed for no URL.", new Object[0]);
            return null;
        }
        long length2 = bArr == null ? 0L : bArr.length;
        al.c("request: %s, send: %d (pid=%d | tid=%d)", str, Long.valueOf(length2), Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
        String str2 = str;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i4 <= 0 && i5 <= 0) {
            if (i6 != 0) {
                i6 = i3;
            } else {
                i4++;
                if (i4 > 1) {
                    al.c("try time: ".concat(String.valueOf(i4)), new Object[i3]);
                    j = 0;
                    SystemClock.sleep(((long) new Random(System.currentTimeMillis()).nextInt(10000)) + 10000);
                }
                i = i4;
                strC = ab.c(this.b);
                if (strC == null) {
                    al.d("Failed to request for network not avail", new Object[i3]);
                    i2 = i3;
                } else {
                    ajVar.a(length2);
                    httpURLConnectionA = a(str2, bArr, strC, map);
                    if (httpURLConnectionA != null) {
                        try {
                            try {
                                try {
                                    responseCode = httpURLConnectionA.getResponseCode();
                                    bArr2 = bArr3;
                                    try {
                                        al.c("response code ".concat(String.valueOf(responseCode)), new Object[i3]);
                                        if (responseCode == 200) {
                                            this.c = a(httpURLConnectionA);
                                            bArrB = b(httpURLConnectionA);
                                            if (bArrB == null) {
                                                length = j;
                                            } else {
                                                length = bArrB.length;
                                            }
                                            ajVar.b(length);
                                            return bArrB;
                                        }
                                        i = i;
                                        if (responseCode != 301 || responseCode == 302 || responseCode == 303 || responseCode == 307) {
                                            try {
                                                headerField = httpURLConnectionA.getHeaderField("Location");
                                                if (headerField == null) {
                                                    al.e("Failed to redirect: %d".concat(String.valueOf(responseCode)), new Object[0]);
                                                    try {
                                                        httpURLConnectionA.disconnect();
                                                    } catch (Throwable th2) {
                                                        if (!al.a(th2)) {
                                                            th2.printStackTrace();
                                                        }
                                                    }
                                                    return bArr2;
                                                }
                                                i5++;
                                                try {
                                                    al.c("redirect code: %d ,to:%s", Integer.valueOf(responseCode), headerField);
                                                    str2 = headerField;
                                                    i6 = 1;
                                                    i = 0;
                                                } catch (IOException e) {
                                                    e = e;
                                                    str2 = headerField;
                                                    i6 = 1;
                                                    i = 0;
                                                    if (!al.a(e)) {
                                                        e.printStackTrace();
                                                    }
                                                    httpURLConnectionA.disconnect();
                                                }
                                            } catch (IOException e2) {
                                                e = e2;
                                                i6 = 1;
                                            }
                                        }
                                        try {
                                            contentLength = httpURLConnectionA.getContentLength();
                                            if (contentLength < j) {
                                                contentLength = j;
                                            }
                                            ajVar.b(contentLength);
                                            try {
                                                httpURLConnectionA.disconnect();
                                            } catch (Throwable th3) {
                                                th = th3;
                                                if (!al.a(th)) {
                                                    th.printStackTrace();
                                                }
                                            }
                                        } catch (IOException e3) {
                                            e = e3;
                                            if (!al.a(e)) {
                                                e.printStackTrace();
                                            }
                                            httpURLConnectionA.disconnect();
                                        }
                                        bArr3 = bArr2;
                                        i4 = i;
                                        i3 = 0;
                                        e = e3;
                                    } catch (IOException e4) {
                                        e = e4;
                                        i = i;
                                    }
                                } finally {
                                    try {
                                        httpURLConnectionA.disconnect();
                                    } catch (Throwable th4) {
                                        if (!al.a(th4)) {
                                            th4.printStackTrace();
                                        }
                                    }
                                }
                            } catch (IOException e5) {
                                e = e5;
                                bArr2 = bArr3;
                            }
                            httpURLConnectionA.disconnect();
                        } catch (Throwable th5) {
                            th = th5;
                            if (!al.a(th)) {
                                th.printStackTrace();
                            }
                        }
                        if (!al.a(e)) {
                            e.printStackTrace();
                        }
                        bArr3 = bArr2;
                        i4 = i;
                        i3 = 0;
                    } else {
                        i2 = 0;
                        al.c("Failed to execute post.", new Object[0]);
                        ajVar.b(j);
                    }
                }
                i3 = i2;
                bArr3 = bArr3;
                i4 = i;
            }
            j = 0;
            i = i4;
            strC = ab.c(this.b);
            if (strC == null) {
                al.d("Failed to request for network not avail", new Object[i3]);
                i2 = i3;
            } else {
                ajVar.a(length2);
                httpURLConnectionA = a(str2, bArr, strC, map);
                if (httpURLConnectionA != null) {
                    responseCode = httpURLConnectionA.getResponseCode();
                    bArr2 = bArr3;
                    al.c("response code ".concat(String.valueOf(responseCode)), new Object[i3]);
                    if (responseCode == 200) {
                        this.c = a(httpURLConnectionA);
                        bArrB = b(httpURLConnectionA);
                        if (bArrB == null) {
                            length = j;
                        } else {
                            length = bArrB.length;
                        }
                        ajVar.b(length);
                        return bArrB;
                    }
                    i = i;
                    if (responseCode != 301) {
                        headerField = httpURLConnectionA.getHeaderField("Location");
                        if (headerField == null) {
                            al.e("Failed to redirect: %d".concat(String.valueOf(responseCode)), new Object[0]);
                            httpURLConnectionA.disconnect();
                            return bArr2;
                        }
                        i5++;
                        al.c("redirect code: %d ,to:%s", Integer.valueOf(responseCode), headerField);
                        str2 = headerField;
                        i6 = 1;
                        i = 0;
                        contentLength = httpURLConnectionA.getContentLength();
                        if (contentLength < j) {
                            contentLength = j;
                        }
                        ajVar.b(contentLength);
                        httpURLConnectionA.disconnect();
                        bArr3 = bArr2;
                        i4 = i;
                        i3 = 0;
                    } else {
                        headerField = httpURLConnectionA.getHeaderField("Location");
                        if (headerField == null) {
                            al.e("Failed to redirect: %d".concat(String.valueOf(responseCode)), new Object[0]);
                            httpURLConnectionA.disconnect();
                            return bArr2;
                        }
                        i5++;
                        al.c("redirect code: %d ,to:%s", Integer.valueOf(responseCode), headerField);
                        str2 = headerField;
                        i6 = 1;
                        i = 0;
                        contentLength = httpURLConnectionA.getContentLength();
                        if (contentLength < j) {
                            contentLength = j;
                        }
                        ajVar.b(contentLength);
                        httpURLConnectionA.disconnect();
                        bArr3 = bArr2;
                        i4 = i;
                        i3 = 0;
                    }
                    e = e3;
                    if (!al.a(e)) {
                        e.printStackTrace();
                    }
                    httpURLConnectionA.disconnect();
                    bArr3 = bArr2;
                    i4 = i;
                    i3 = 0;
                } else {
                    i2 = 0;
                    al.c("Failed to execute post.", new Object[0]);
                    ajVar.b(j);
                }
            }
            i3 = i2;
            bArr3 = bArr3;
            i4 = i;
        }
        return bArr3;
    }

    private static Map<String, String> a(HttpURLConnection httpURLConnection) {
        HashMap map = new HashMap();
        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
        if (headerFields == null || headerFields.size() == 0) {
            return null;
        }
        for (String str : headerFields.keySet()) {
            List<String> list = headerFields.get(str);
            if (list.size() > 0) {
                map.put(str, list.get(0));
            }
        }
        return map;
    }

    private static HttpURLConnection a(String str, byte[] bArr, String str2, Map<String, String> map) {
        if (str == null) {
            al.e("destUrl is null.", new Object[0]);
            return null;
        }
        HttpURLConnection httpURLConnectionA = a(str2, str);
        if (httpURLConnectionA == null) {
            al.e("Failed to get HttpURLConnection object.", new Object[0]);
            return null;
        }
        try {
            httpURLConnectionA.setRequestProperty("wup_version", "3.0");
            if (map != null && map.size() > 0) {
                for (Map$Entry<String, String> map$Entry : map.entrySet()) {
                    httpURLConnectionA.setRequestProperty(map$Entry.getKey(), URLEncoder.encode(map$Entry.getValue(), "utf-8"));
                }
            }
            httpURLConnectionA.setRequestProperty("A37", URLEncoder.encode(str2, "utf-8"));
            httpURLConnectionA.setRequestProperty("A38", URLEncoder.encode(str2, "utf-8"));
            OutputStream outputStream = httpURLConnectionA.getOutputStream();
            if (bArr == null) {
                outputStream.write(0);
                return httpURLConnectionA;
            }
            outputStream.write(bArr);
            return httpURLConnectionA;
        } catch (Throwable th) {
            if (!al.a(th)) {
                th.printStackTrace();
            }
            al.e("Failed to upload, please check your network.", new Object[0]);
            return null;
        }
    }

    private static HttpURLConnection a(String str, String str2) {
        HttpURLConnection httpURLConnection;
        try {
            URL url = new URL(str2);
            Proxy proxy = an.a;
            if (proxy != null) {
                httpURLConnection = (HttpURLConnection) url.openConnection(proxy);
            } else if (str != null && str.toLowerCase(Locale.US).contains("wap")) {
                httpURLConnection = (HttpURLConnection) url.openConnection(new Proxy(Proxy$Type.HTTP, new InetSocketAddress(System.getProperty("http.proxyHost"), Integer.parseInt(System.getProperty("http.proxyPort")))));
            } else {
                httpURLConnection = (HttpURLConnection) url.openConnection();
            }
            httpURLConnection.setConnectTimeout(30000);
            httpURLConnection.setReadTimeout(10000);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setInstanceFollowRedirects(false);
            return httpURLConnection;
        } catch (Throwable th) {
            if (al.a(th)) {
                return null;
            }
            th.printStackTrace();
            return null;
        }
    }
}
