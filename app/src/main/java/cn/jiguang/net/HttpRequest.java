package cn.jiguang.net;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class HttpRequest {
    private String a;
    private String b;
    private Map<String, String> e;
    private Object g;
    private boolean h;
    private boolean i;
    private boolean j;
    private X509TrustManager n;
    private boolean o;
    private HostnameVerifier p;
    private boolean k = true;
    private boolean l = false;
    private boolean m = false;
    private int c = -1;
    private int d = -1;
    private Map<String, String> f = new HashMap();

    public HttpRequest(String str, Map<String, String> map) {
        this.a = str;
        this.e = map;
    }

    public Object getBody() {
        return this.g;
    }

    public int getConnectTimeout() {
        return this.c;
    }

    public HostnameVerifier getHostnameVerifier() {
        return this.p;
    }

    public byte[] getParas() {
        Object obj = this.g;
        if (obj != null) {
            if (obj instanceof String) {
                if (!TextUtils.isEmpty((CharSequence) obj)) {
                    return ((String) this.g).getBytes();
                }
            } else if (obj instanceof byte[]) {
                return (byte[]) obj;
            }
        }
        String strJoinParasWithEncodedValue = HttpUtils.joinParasWithEncodedValue(this.e);
        if (TextUtils.isEmpty(strJoinParasWithEncodedValue)) {
            return null;
        }
        return strJoinParasWithEncodedValue.getBytes();
    }

    public Map<String, String> getParasMap() {
        return this.e;
    }

    public int getReadTimeout() {
        return this.d;
    }

    public Map<String, String> getRequestProperties() {
        return this.f;
    }

    public String getRequestProperty(String str) {
        return this.f.get(str);
    }

    public X509TrustManager getSslTrustManager() {
        return this.n;
    }

    public String getType() {
        return this.b;
    }

    public String getUrl() {
        return this.a;
    }

    public boolean isDoInPut() {
        return this.i;
    }

    public boolean isDoOutPut() {
        return this.h;
    }

    public boolean isHaveRspData() {
        return this.k;
    }

    public boolean isNeedErrorInput() {
        return this.m;
    }

    public boolean isNeedRetryIfHttpsFailed() {
        return this.o;
    }

    public boolean isRspDatazip() {
        return this.l;
    }

    public boolean isUseCaches() {
        return this.j;
    }

    public void setBody(Object obj) {
        this.g = obj;
    }

    public void setConnectTimeout(int i) {
        if (i >= 0) {
            this.c = i;
        } else {
            xm5.a("timeout can not be negative");
        }
    }

    public void setDoInPut(boolean z) {
        this.i = z;
    }

    public void setDoOutPut(boolean z) {
        this.h = z;
    }

    public void setHaveRspData(boolean z) {
        this.k = z;
    }

    public void setHostnameVerifier(HostnameVerifier hostnameVerifier) {
        this.p = hostnameVerifier;
    }

    public void setNeedErrorInput(boolean z) {
        this.m = z;
    }

    public void setNeedRetryIfHttpsFailed(boolean z) {
        this.o = z;
    }

    public void setParasMap(Map<String, String> map) {
        this.e = map;
    }

    public void setReadTimeout(int i) {
        if (i >= 0) {
            this.d = i;
        } else {
            xm5.a("timeout can not be negative");
        }
    }

    public void setRequestProperties(Map<String, String> map) {
        this.f = map;
    }

    public void setRequestProperty(String str, String str2) {
        this.f.put(str, str2);
    }

    public void setRspDatazip(boolean z) {
        this.l = z;
    }

    public void setSslTrustManager(X509TrustManager x509TrustManager) {
        this.n = x509TrustManager;
    }

    public void setType(String str) {
        this.b = str;
    }

    public void setUrl(String str) {
        this.a = str;
    }

    public void setUseCaches(boolean z) {
        this.j = z;
    }

    public void setUserAgent(String str) {
        this.f.put("User-Agent", str);
    }

    public HttpRequest(String str) {
        this.a = str;
    }
}
