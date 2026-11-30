package cn.jiguang.y;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.av.t;
import cn.jiguang.av.v;
import cn.jiguang.av.x;
import cn.jiguang.net.HttpRequest;
import cn.jiguang.net.HttpResponse;
import cn.jiguang.net.HttpUtils;
import cn.jiguang.net.JGTrustManager;
import cn.jpush.android.service.WakedResultReceiver;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.Set;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c {
    public static JGTrustManager a;

    public static h a(String str, String str2, Context context, boolean z, int i, int i2) {
        try {
            try {
                byte[] bytes = str2.getBytes("UTF-8");
                if (z) {
                    try {
                        bytes = x.a(bytes);
                    } catch (IOException e) {
                        return new h(-2, "zip err:" + e.getMessage());
                    }
                }
                HttpRequest httpRequest = new HttpRequest(str);
                a(httpRequest, context, bytes, i2);
                while (i > 0) {
                    i--;
                    HttpResponse httpResponseHttpPost = HttpUtils.httpPost(context, httpRequest);
                    int responseCode = httpResponseHttpPost.getResponseCode();
                    cn.jiguang.w.f.d("HttpHelper", "status code:" + responseCode + " retry left:" + i);
                    if (responseCode == 200) {
                        return new h(0, httpResponseHttpPost.getResponseBody());
                    }
                    if (responseCode == 401) {
                        return new h(-3, httpResponseHttpPost.getResponseBody());
                    }
                    if (responseCode == 404 || responseCode == 410 || responseCode == 429) {
                        return new h(-1, httpResponseHttpPost.getResponseBody());
                    }
                    if (responseCode == 503) {
                        return new h(-2, httpResponseHttpPost.getResponseBody());
                    }
                    if (responseCode != 3005) {
                        if (responseCode != 3006) {
                            return responseCode >= 500 ? new h(-1, httpResponseHttpPost.getResponseBody()) : new h(-2, httpResponseHttpPost.getResponseBody());
                        }
                        return new h(3006, httpResponseHttpPost.getResponseBody());
                    }
                }
                return new h(-2, "Failed - retry enough");
            } catch (UnsupportedEncodingException e2) {
                return new h(-2, "Exception - " + e2.getMessage());
            }
        } catch (AssertionError e3) {
            return new h(-2, "Catch AssertionError to avoid http close crash - " + e3.getMessage());
        } catch (Exception e4) {
            return new h(-2, "Exception - " + e4.getMessage());
        } catch (Throwable th) {
            return new h(-2, "Exception - " + th.getMessage());
        }
    }

    public static h a(Context context, String str, g$a g_a, int i, Set<String> set) {
        try {
            HttpRequest httpRequest = new HttpRequest(str);
            httpRequest.setType(set.toString());
            a(httpRequest, context, g_a);
            while (i > 0) {
                i--;
                HttpResponse httpResponseHttpPost = HttpUtils.httpPost(context, httpRequest);
                int responseCode = httpResponseHttpPost.getResponseCode();
                cn.jiguang.w.f.d("HttpHelper", "status code:" + responseCode + " retry left:" + i);
                if (responseCode == 200) {
                    return new h(0, httpResponseHttpPost.getResponseBody());
                }
                if (responseCode == 401) {
                    return new h(-3, httpResponseHttpPost.getResponseBody());
                }
                if (responseCode == 404 || responseCode == 410 || responseCode == 429) {
                    return new h(-1, httpResponseHttpPost.getResponseBody());
                }
                if (responseCode == 503) {
                    return new h(-2, httpResponseHttpPost.getResponseBody());
                }
                if (responseCode != 3005) {
                    return responseCode >= 500 ? new h(-1, httpResponseHttpPost.getResponseBody()) : new h(-2, httpResponseHttpPost.getResponseBody());
                }
            }
            return new h(-2, "Failed - retry enough");
        } catch (AssertionError e) {
            return new h(-2, "Catch AssertionError to avoid http close crash - " + e.getMessage());
        } catch (Exception e2) {
            return new h(-2, "Exception - " + e2.getMessage());
        } catch (Throwable th) {
            return new h(-2, "Exception - " + th.getMessage());
        }
    }

    private static void a(HttpRequest httpRequest, Context context, g$a g_a) {
        httpRequest.setConnectTimeout(30000);
        httpRequest.setReadTimeout(30000);
        httpRequest.setDoOutPut(true);
        httpRequest.setDoInPut(true);
        httpRequest.setUseCaches(false);
        byte[] bArrB = g_a.b();
        httpRequest.setBody(bArrB);
        httpRequest.setRequestProperty("Content-Length", String.valueOf(bArrB.length));
        httpRequest.setNeedRetryIfHttpsFailed(true);
        if (a == null) {
            try {
                if (!TextUtils.isEmpty("")) {
                    a = new JGTrustManager("");
                }
            } catch (Throwable unused) {
            }
        }
        JGTrustManager jGTrustManager = a;
        if (jGTrustManager != null) {
            httpRequest.setSslTrustManager(jGTrustManager);
        }
        httpRequest.setRequestProperty("Accept", "application/jason");
        httpRequest.setRequestProperty("Accept-Encoding", "gzip");
        httpRequest.setRequestProperty("X-App-Key", cn.jiguang.d.a.e(context));
        httpRequest.setRequestProperty("Charset", "UTF-8");
        String url = httpRequest.getUrl();
        String host = url.contains("ipv6") ? g.f : g.e;
        if (JCoreManager.isTestEnv()) {
            host = Uri.parse(url).getHost();
        }
        httpRequest.setRequestProperty("Host", host);
        httpRequest.setHaveRspData(true);
        httpRequest.setRspDatazip(false);
        httpRequest.setNeedErrorInput(true);
        b bVar = new b(context, g_a);
        bVar.a();
        httpRequest.setRequestProperty("Authorization", bVar.b());
        httpRequest.setRequestProperty("x-jg-version", bVar.f());
        httpRequest.setRequestProperty("x-jg-sign", bVar.d());
        httpRequest.setRequestProperty("x-jg-timestamp", bVar.e());
        httpRequest.setRequestProperty("x-jg-token", bVar.c());
    }

    private static void a(HttpRequest httpRequest, Context context, byte[] bArr, int i) {
        String strB;
        httpRequest.setConnectTimeout(30000);
        httpRequest.setReadTimeout(30000);
        httpRequest.setDoOutPut(true);
        httpRequest.setDoInPut(true);
        httpRequest.setUseCaches(false);
        String strA = t.a(t.a());
        byte[] bArrA = t.a(bArr, strA, (i == 2 || i == 3) ? g.a : g.b, true);
        httpRequest.setBody(bArrA);
        httpRequest.setRequestProperty("Content-Length", String.valueOf(bArrA.length));
        httpRequest.setNeedRetryIfHttpsFailed(true);
        if (a == null) {
            try {
                if (!TextUtils.isEmpty("")) {
                    a = new JGTrustManager("");
                }
            } catch (Throwable unused) {
            }
        }
        X509TrustManager x509TrustManager = a;
        if (x509TrustManager != null) {
            httpRequest.setSslTrustManager(x509TrustManager);
        }
        httpRequest.setRequestProperty("Accept", "application/jason");
        httpRequest.setRequestProperty("Accept-Encoding", "gzip");
        httpRequest.setRequestProperty("X-App-Key", cn.jiguang.d.a.e(context));
        if (i == 2 || i == 3) {
            httpRequest.setHaveRspData(true);
            httpRequest.setRspDatazip(true);
            httpRequest.setNeedErrorInput(true);
            httpRequest.setRequestProperty("FillType", WakedResultReceiver.CONTEXT_KEY);
            if (i == 3) {
                httpRequest.setRequestProperty("X-Real-IP", "jcore");
                strB = g.c(strA);
            } else {
                strB = g.b(strA);
            }
        } else {
            boolean z = i == 4;
            httpRequest.setHaveRspData(z);
            httpRequest.setRspDatazip(z);
            strB = "Basic " + g.a(context, v.c(bArrA), strA, z);
        }
        httpRequest.setRequestProperty("Authorization", strB);
        httpRequest.setRequestProperty("Charset", "UTF-8");
    }
}
