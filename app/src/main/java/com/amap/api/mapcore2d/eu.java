package com.amap.api.mapcore2d;

import android.net.Uri;
import android.os.Build$VERSION;
import android.text.TextUtils;
import com.amap.api.maps2d.AMapException;
import com.iflytek.sparkchain.utils.DataUtil;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.PushbackInputStream;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;
import java.util.UUID;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class eu {
    private int a;
    private int b;
    private boolean c;
    private SSLContext d;
    private Proxy e;
    private volatile boolean f;
    private long g;
    private long h;
    private String i;
    private eu$a j;
    private er$a k;

    public eu(int i, int i2, Proxy proxy, boolean z, er$a er_a) {
        this.f = false;
        this.g = -1L;
        this.h = 0L;
        this.a = i;
        this.b = i2;
        this.e = proxy;
        this.c = cw.a().b(z);
        if (cw.c()) {
            this.c = false;
        }
        this.k = er_a;
        a();
        if (this.c) {
            try {
                SSLContext sSLContext = SSLContext.getInstance("TLS");
                sSLContext.init(null, null, null);
                this.d = sSLContext;
            } catch (Throwable th) {
                dl.a(th, "ht", "ne");
            }
        }
        this.j = new eu$a(null);
    }

    public void a(String str, boolean z, String str2, Map<String, String> map, Map<String, String> map2, byte[] bArr, et$a et_a) {
        HttpURLConnection httpURLConnectionA;
        int i;
        if (et_a == null) {
            return;
        }
        InputStream inputStream = null;
        try {
            String strA = a(map2);
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(str);
            if (strA != null) {
                stringBuffer.append("?");
                stringBuffer.append(strA);
            }
            boolean z2 = true;
            boolean z3 = bArr != null && bArr.length > 0;
            httpURLConnectionA = a(stringBuffer.toString(), z, str2, map, z3);
            try {
                httpURLConnectionA.setRequestProperty("RANGE", "bytes=" + this.h + "-");
                if (z3) {
                    DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnectionA.getOutputStream());
                    dataOutputStream.write(bArr);
                    dataOutputStream.close();
                }
                httpURLConnectionA.connect();
                int responseCode = httpURLConnectionA.getResponseCode();
                boolean z4 = responseCode != 200;
                if (responseCode == 206) {
                    z2 = false;
                }
                if (z4 & z2) {
                    et_a.a(new cp("网络异常原因：" + httpURLConnectionA.getResponseMessage() + " 网络异常状态码：" + responseCode));
                }
                InputStream inputStream2 = httpURLConnectionA.getInputStream();
                byte[] bArr2 = new byte[DataUtil.SIZE_1K];
                while (!Thread.interrupted() && !this.f && (i = inputStream2.read(bArr2, 0, DataUtil.SIZE_1K)) > 0) {
                    long j = this.g;
                    if (j != -1 && this.h >= j) {
                        break;
                    }
                    if (i == 1024) {
                        et_a.a(bArr2, this.h);
                    } else {
                        byte[] bArr3 = new byte[i];
                        System.arraycopy(bArr2, 0, bArr3, 0, i);
                        et_a.a(bArr3, this.h);
                    }
                    this.h += (long) i;
                }
                if (this.f) {
                    et_a.b();
                } else {
                    et_a.c();
                }
                if (inputStream2 != null) {
                    try {
                        inputStream2.close();
                    } catch (IOException e) {
                        dl.a(e, "ht", "mdr");
                    } catch (Throwable th) {
                        dl.a(th, "ht", "mdr");
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    et_a.a(th);
                } finally {
                    if (0 != 0) {
                        try {
                            inputStream.close();
                        } catch (IOException e2) {
                            dl.a(e2, "ht", "mdr");
                        } catch (Throwable th3) {
                            dl.a(th3, "ht", "mdr");
                        }
                    }
                    if (httpURLConnectionA != null) {
                        try {
                            httpURLConnectionA.disconnect();
                        } catch (Throwable th4) {
                            dl.a(th4, "ht", "mdr");
                        }
                    }
                }
            }
        } catch (Throwable th5) {
            th = th5;
            httpURLConnectionA = null;
        }
    }

    public void b(long j) {
        this.g = j;
    }

    public eu(int i, int i2, Proxy proxy, boolean z) {
        this(i, i2, proxy, z, null);
    }

    public void a(long j) {
        this.h = j;
    }

    private void a() {
        try {
            this.i = UUID.randomUUID().toString().replaceAll("-", "").toLowerCase();
        } catch (Throwable th) {
            dl.a(th, "ht", "ic");
        }
    }

    public ey a(String str, boolean z, String str2, Map<String, String> map, Map<String, String> map2, boolean z2) throws cp {
        HttpURLConnection httpURLConnectionA = null;
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                String strA = a(map2);
                                StringBuffer stringBuffer = new StringBuffer();
                                stringBuffer.append(str);
                                if (strA != null) {
                                    stringBuffer.append("?");
                                    stringBuffer.append(strA);
                                }
                                httpURLConnectionA = a(stringBuffer.toString(), z, str2, map, false);
                                ey eyVarA = a(httpURLConnectionA, z2);
                                if (httpURLConnectionA != null) {
                                    try {
                                        httpURLConnectionA.disconnect();
                                        return eyVarA;
                                    } catch (Throwable th) {
                                        dl.a(th, "ht", "mgr");
                                    }
                                }
                                return eyVarA;
                            } catch (Throwable th2) {
                                if (httpURLConnectionA != null) {
                                    try {
                                        httpURLConnectionA.disconnect();
                                        throw th2;
                                    } catch (Throwable th3) {
                                        dl.a(th3, "ht", "mgr");
                                        throw th2;
                                    }
                                }
                                throw th2;
                            }
                        } catch (Throwable th4) {
                            th4.printStackTrace();
                            throw new cp(AMapException.ERROR_UNKNOWN);
                        }
                    } catch (SocketException unused) {
                        throw new cp(AMapException.ERROR_SOCKET);
                    } catch (SocketTimeoutException unused2) {
                        throw new cp("socket 连接超时 - SocketTimeoutException");
                    }
                } catch (InterruptedIOException unused3) {
                    throw new cp(AMapException.ERROR_UNKNOWN);
                } catch (ConnectException unused4) {
                    throw new cp(AMapException.ERROR_CONNECTION);
                }
            } catch (MalformedURLException unused5) {
                throw new cp("url异常 - MalformedURLException");
            } catch (UnknownHostException unused6) {
                throw new cp("未知主机 - UnKnowHostException");
            }
        } catch (cp e) {
            throw e;
        } catch (IOException unused7) {
            throw new cp("IO 操作异常 - IOException");
        }
    }

    public ey a(String str, boolean z, String str2, Map<String, String> map, byte[] bArr, boolean z2) throws cp {
        HttpURLConnection httpURLConnectionA = null;
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                httpURLConnectionA = a(str, z, str2, map, true);
                                if (bArr != null && bArr.length > 0) {
                                    DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnectionA.getOutputStream());
                                    dataOutputStream.write(bArr);
                                    dataOutputStream.close();
                                }
                                ey eyVarA = a(httpURLConnectionA, z2);
                                if (httpURLConnectionA != null) {
                                    try {
                                        httpURLConnectionA.disconnect();
                                        return eyVarA;
                                    } catch (Throwable th) {
                                        dl.a(th, "ht", "mPt");
                                    }
                                }
                                return eyVarA;
                            } catch (Throwable th2) {
                                if (httpURLConnectionA != null) {
                                    try {
                                        httpURLConnectionA.disconnect();
                                        throw th2;
                                    } catch (Throwable th3) {
                                        dl.a(th3, "ht", "mPt");
                                        throw th2;
                                    }
                                }
                                throw th2;
                            }
                        } catch (MalformedURLException e) {
                            e.printStackTrace();
                            throw new cp("url异常 - MalformedURLException");
                        }
                    } catch (cp e2) {
                        dl.a(e2, "ht", "mPt");
                        throw e2;
                    } catch (SocketException e3) {
                        e3.printStackTrace();
                        throw new cp(AMapException.ERROR_SOCKET);
                    }
                } catch (ConnectException e4) {
                    e4.printStackTrace();
                    throw new cp(AMapException.ERROR_CONNECTION);
                } catch (UnknownHostException e5) {
                    e5.printStackTrace();
                    throw new cp("未知主机 - UnKnowHostException");
                }
            } catch (SocketTimeoutException e6) {
                e6.printStackTrace();
                throw new cp("socket 连接超时 - SocketTimeoutException");
            } catch (InterruptedIOException unused) {
                throw new cp(AMapException.ERROR_UNKNOWN);
            }
        } catch (IOException e7) {
            e7.printStackTrace();
            throw new cp("IO 操作异常 - IOException");
        } catch (Throwable th4) {
            dl.a(th4, "ht", "mPt");
            throw new cp(AMapException.ERROR_UNKNOWN);
        }
    }

    private String a(int i, String str, Map<String, String> map) {
        String str2;
        if (i != 1) {
            str2 = "";
        } else {
            str2 = er.b;
        }
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        Uri uri = Uri.parse(str);
        String host = uri.getHost();
        String string = uri.buildUpon().encodedAuthority(str2).build().toString();
        if (map != null) {
            map.put("targetHost", host);
        }
        if (this.c) {
            this.j.b(str2);
        }
        return string;
    }

    public HttpURLConnection a(String str, boolean z, String str2, Map<String, String> map, boolean z2) throws IOException {
        HttpURLConnection httpURLConnection;
        cu.b();
        if (map == null) {
            map = new HashMap<>();
        }
        eu$b eu_bA = this.j.a();
        if (z && !TextUtils.isEmpty(str2)) {
            eu_bA = this.j.a(str2);
        }
        String strA = a(er.a, str, map);
        if (this.c) {
            strA = cw.a(strA);
        }
        URL url = new URL(strA);
        er$a er_a = this.k;
        URLConnection uRLConnectionA = er_a != null ? er_a.a(this.e, url) : null;
        if (uRLConnectionA == null) {
            Proxy proxy = this.e;
            if (proxy != null) {
                uRLConnectionA = url.openConnection(proxy);
            } else {
                uRLConnectionA = url.openConnection();
            }
        }
        if (this.c) {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionA;
            httpsURLConnection.setSSLSocketFactory(this.d.getSocketFactory());
            httpsURLConnection.setHostnameVerifier(eu_bA);
            httpURLConnection = httpsURLConnection;
        } else {
            httpURLConnection = (HttpURLConnection) uRLConnectionA;
        }
        if (Build$VERSION.SDK != null) {
            httpURLConnection.setRequestProperty("Connection", "close");
        }
        a(map, httpURLConnection);
        if (z2) {
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(true);
            return httpURLConnection;
        }
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.setDoInput(true);
        return httpURLConnection;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0117 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x0121 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x012b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x010d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private ey a(HttpURLConnection httpURLConnection, boolean z) throws Throwable {
        InputStream inputStream;
        InputStream inputStream2;
        PushbackInputStream pushbackInputStream;
        InputStream inputStream3;
        PushbackInputStream pushbackInputStream2;
        PushbackInputStream pushbackInputStream3;
        InputStream inputStream4;
        PushbackInputStream pushbackInputStream4;
        PushbackInputStream pushbackInputStream5;
        InputStream inputStream5;
        List<String> list;
        String str = "";
        ByteArrayOutputStream byteArrayOutputStream = null;
        gZIPInputStream = null;
        InputStream gZIPInputStream = null;
        byteArrayOutputStream = null;
        try {
            httpURLConnection.connect();
            Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
            int responseCode = httpURLConnection.getResponseCode();
            if (headerFields != null && (list = headerFields.get("gsid")) != null && list.size() > 0) {
                str = list.get(0);
            }
            if (responseCode == 200) {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    inputStream = httpURLConnection.getInputStream();
                    try {
                        PushbackInputStream pushbackInputStream6 = new PushbackInputStream(inputStream, 2);
                        try {
                            byte[] bArr = new byte[2];
                            pushbackInputStream6.read(bArr);
                            pushbackInputStream6.unread(bArr);
                            gZIPInputStream = (bArr[0] == 31 && bArr[1] == -117 && !z) ? new GZIPInputStream(pushbackInputStream6) : pushbackInputStream6;
                            byte[] bArr2 = new byte[DataUtil.SIZE_1K];
                            while (true) {
                                int i = gZIPInputStream.read(bArr2);
                                if (i == -1) {
                                    break;
                                }
                                byteArrayOutputStream2.write(bArr2, 0, i);
                            }
                            Cdo.c();
                            ey eyVar = new ey();
                            eyVar.a = byteArrayOutputStream2.toByteArray();
                            eyVar.b = headerFields;
                            eyVar.c = this.i;
                            eyVar.d = str;
                            try {
                                byteArrayOutputStream2.close();
                            } catch (Throwable th) {
                                dl.a(th, "ht", "par");
                            }
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (Throwable th2) {
                                    dl.a(th2, "ht", "par");
                                }
                            }
                            try {
                                pushbackInputStream6.close();
                            } catch (Throwable th3) {
                                dl.a(th3, "ht", "par");
                            }
                            try {
                                gZIPInputStream.close();
                            } catch (Throwable th4) {
                                dl.a(th4, "ht", "par");
                            }
                            return eyVar;
                        } catch (IOException unused) {
                            inputStream4 = gZIPInputStream;
                            pushbackInputStream4 = pushbackInputStream6;
                            byteArrayOutputStream = byteArrayOutputStream2;
                            pushbackInputStream2 = pushbackInputStream4;
                            inputStream3 = inputStream4;
                            try {
                                throw new cp("IO 操作异常 - IOException", str);
                            } catch (Throwable th5) {
                                inputStream2 = inputStream3;
                                th = th5;
                                pushbackInputStream = pushbackInputStream2;
                                if (byteArrayOutputStream != null) {
                                    try {
                                        byteArrayOutputStream.close();
                                    } catch (Throwable th6) {
                                        dl.a(th6, "ht", "par");
                                    }
                                }
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Throwable th7) {
                                        dl.a(th7, "ht", "par");
                                    }
                                }
                                if (pushbackInputStream != null) {
                                    try {
                                        pushbackInputStream.close();
                                    } catch (Throwable th8) {
                                        dl.a(th8, "ht", "par");
                                    }
                                }
                                if (inputStream2 != null) {
                                    try {
                                        inputStream2.close();
                                        throw th;
                                    } catch (Throwable th9) {
                                        dl.a(th9, "ht", "par");
                                        throw th;
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            inputStream5 = gZIPInputStream;
                            pushbackInputStream5 = pushbackInputStream6;
                            byteArrayOutputStream = byteArrayOutputStream2;
                            pushbackInputStream = pushbackInputStream5;
                            inputStream2 = inputStream5;
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            if (pushbackInputStream != null) {
                                pushbackInputStream.close();
                            }
                            if (inputStream2 != null) {
                                inputStream2.close();
                                throw th;
                            }
                            throw th;
                        }
                    } catch (IOException unused2) {
                        inputStream4 = null;
                        pushbackInputStream4 = null;
                    } catch (Throwable th11) {
                        th = th11;
                        pushbackInputStream3 = null;
                        pushbackInputStream5 = pushbackInputStream3;
                        inputStream5 = pushbackInputStream3;
                        byteArrayOutputStream = byteArrayOutputStream2;
                        pushbackInputStream = pushbackInputStream5;
                        inputStream2 = inputStream5;
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (pushbackInputStream != null) {
                            pushbackInputStream.close();
                        }
                        if (inputStream2 != null) {
                            inputStream2.close();
                            throw th;
                        }
                        throw th;
                    }
                } catch (IOException unused3) {
                    inputStream4 = null;
                    inputStream = null;
                    pushbackInputStream4 = null;
                } catch (Throwable th12) {
                    th = th12;
                    inputStream = null;
                    pushbackInputStream3 = null;
                }
            } else {
                cp cpVar = new cp("网络异常原因：" + httpURLConnection.getResponseMessage() + " 网络异常状态码：" + responseCode + "  " + str + " " + this.i, str);
                cpVar.a(responseCode);
                throw cpVar;
            }
        } catch (IOException unused4) {
            inputStream3 = null;
            inputStream = null;
            pushbackInputStream2 = null;
        } catch (Throwable th13) {
            th = th13;
            inputStream = null;
            inputStream2 = null;
            pushbackInputStream = null;
        }
    }

    private void a(Map<String, String> map, HttpURLConnection httpURLConnection) {
        if (map != null) {
            for (String str : map.keySet()) {
                httpURLConnection.addRequestProperty(str, map.get(str));
            }
        }
        try {
            httpURLConnection.addRequestProperty("csid", this.i);
        } catch (Throwable th) {
            dl.a(th, "ht", "adh");
        }
        httpURLConnection.setConnectTimeout(this.a);
        httpURLConnection.setReadTimeout(this.b);
    }

    public static String a(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (Map$Entry<String, String> map$Entry : map.entrySet()) {
            String key = map$Entry.getKey();
            String value = map$Entry.getValue();
            if (value == null) {
                value = "";
            }
            if (sb.length() > 0) {
                sb.append("&");
            }
            sb.append(URLEncoder.encode(key));
            sb.append("=");
            sb.append(URLEncoder.encode(value));
        }
        return sb.toString();
    }
}
