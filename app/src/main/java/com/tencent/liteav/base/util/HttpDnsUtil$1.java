package com.tencent.liteav.base.util;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HttpDnsUtil$1 implements InvocationHandler {
    final /* synthetic */ String a;

    public HttpDnsUtil$1(String str) {
        this.a = str;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        if (!method.getName().equals("verify")) {
            return method.invoke(HttpsURLConnection.getDefaultHostnameVerifier(), objArr);
        }
        return Boolean.valueOf(HttpsURLConnection.getDefaultHostnameVerifier().verify(this.a, (SSLSession) objArr[1]));
    }
}
