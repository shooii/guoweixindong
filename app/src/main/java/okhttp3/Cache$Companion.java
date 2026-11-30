package okhttp3;

import defpackage.ao4;
import defpackage.ap4;
import defpackage.cp4;
import defpackage.nc2;
import defpackage.ts0;
import defpackage.uf4;
import io.netty.util.internal.StringUtil;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;
import okhttp3.internal.Util;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Cache$Companion {
    public /* synthetic */ Cache$Companion(ts0 ts0Var) {
        this();
    }

    private final Set<String> varyFields(Headers headers) {
        int size = headers.size();
        TreeSet treeSet = null;
        for (int i = 0; i < size; i++) {
            if (ap4.p("Vary", headers.name(i), true)) {
                String strValue = headers.value(i);
                if (treeSet == null) {
                    treeSet = new TreeSet(ap4.q(ao4.a));
                }
                Iterator it = cp4.k0(strValue, new char[]{StringUtil.COMMA}, false, 0, 6, null).iterator();
                while (it.hasNext()) {
                    treeSet.add(cp4.s0((String) it.next()).toString());
                }
            }
        }
        return treeSet == null ? uf4.d() : treeSet;
    }

    private final Headers varyHeaders(Headers headers, Headers headers2) {
        Set<String> setVaryFields = varyFields(headers2);
        if (setVaryFields.isEmpty()) {
            return Util.EMPTY_HEADERS;
        }
        Headers$Builder headers$Builder = new Headers$Builder();
        int size = headers.size();
        for (int i = 0; i < size; i++) {
            String strName = headers.name(i);
            if (setVaryFields.contains(strName)) {
                headers$Builder.add(strName, headers.value(i));
            }
        }
        return headers$Builder.build();
    }

    public final boolean hasVaryAll(Response response) {
        response.getClass();
        return varyFields(response.headers()).contains("*");
    }

    public final String key(HttpUrl httpUrl) {
        httpUrl.getClass();
        return ByteString.Companion.encodeUtf8(httpUrl.toString()).md5().hex();
    }

    public final int readInt$okhttp(BufferedSource bufferedSource) throws IOException {
        bufferedSource.getClass();
        try {
            long decimalLong = bufferedSource.readDecimalLong();
            String utf8LineStrict = bufferedSource.readUtf8LineStrict();
            if (decimalLong >= 0 && decimalLong <= 2147483647L && utf8LineStrict.length() <= 0) {
                return (int) decimalLong;
            }
            throw new IOException("expected an int but was \"" + decimalLong + utf8LineStrict + StringUtil.DOUBLE_QUOTE);
        } catch (NumberFormatException e) {
            sk5.a(e.getMessage());
            return 0;
        }
    }

    public final boolean varyMatches(Response response, Headers headers, Request request) {
        response.getClass();
        headers.getClass();
        request.getClass();
        Set<String> setVaryFields = varyFields(response.headers());
        if (setVaryFields != null && setVaryFields.isEmpty()) {
            return true;
        }
        for (String str : setVaryFields) {
            if (!nc2.a(headers.values(str), request.headers(str))) {
                return false;
            }
        }
        return true;
    }

    private Cache$Companion() {
    }

    public final Headers varyHeaders(Response response) {
        response.getClass();
        Response responseNetworkResponse = response.networkResponse();
        responseNetworkResponse.getClass();
        return varyHeaders(responseNetworkResponse.request().headers(), response.headers());
    }
}
