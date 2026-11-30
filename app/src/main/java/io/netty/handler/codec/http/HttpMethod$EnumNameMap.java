package io.netty.handler.codec.http;

import io.netty.util.internal.MathUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class HttpMethod$EnumNameMap<T> {
    private final HttpMethod$EnumNameMap$Node<T>[] values;
    private final int valuesMask;

    public HttpMethod$EnumNameMap(HttpMethod$EnumNameMap$Node<T>... httpMethod$EnumNameMap$NodeArr) {
        HttpMethod$EnumNameMap$Node<T>[] httpMethod$EnumNameMap$NodeArr2 = new HttpMethod$EnumNameMap$Node[MathUtil.findNextPositivePowerOfTwo(httpMethod$EnumNameMap$NodeArr.length)];
        this.values = httpMethod$EnumNameMap$NodeArr2;
        this.valuesMask = httpMethod$EnumNameMap$NodeArr2.length - 1;
        for (HttpMethod$EnumNameMap$Node<T> httpMethod$EnumNameMap$Node : httpMethod$EnumNameMap$NodeArr) {
            int iHashCode = hashCode(httpMethod$EnumNameMap$Node.key) & this.valuesMask;
            HttpMethod$EnumNameMap$Node<T>[] httpMethod$EnumNameMap$NodeArr3 = this.values;
            if (httpMethod$EnumNameMap$NodeArr3[iHashCode] != null) {
                throw new IllegalArgumentException("index " + iHashCode + " collision between values: [" + this.values[iHashCode].key + ", " + httpMethod$EnumNameMap$Node.key + ']');
            }
            httpMethod$EnumNameMap$NodeArr3[iHashCode] = httpMethod$EnumNameMap$Node;
        }
    }

    private static int hashCode(String str) {
        return str.hashCode() >>> 6;
    }

    public T get(String str) {
        HttpMethod$EnumNameMap$Node<T> httpMethod$EnumNameMap$Node = this.values[this.valuesMask & hashCode(str)];
        if (httpMethod$EnumNameMap$Node == null || !httpMethod$EnumNameMap$Node.key.equals(str)) {
            return null;
        }
        return httpMethod$EnumNameMap$Node.value;
    }
}
