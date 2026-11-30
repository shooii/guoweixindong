package io.netty.handler.codec.http2;

import io.netty.util.internal.EmptyArrays;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultHttp2Connection$DefaultStream$PropertyMap {
    final /* synthetic */ DefaultHttp2Connection$DefaultStream this$1;
    Object[] values;

    private DefaultHttp2Connection$DefaultStream$PropertyMap(DefaultHttp2Connection$DefaultStream defaultHttp2Connection$DefaultStream) {
        this.this$1 = defaultHttp2Connection$DefaultStream;
        this.values = EmptyArrays.EMPTY_OBJECTS;
    }

    public <V> V add(DefaultHttp2Connection$DefaultPropertyKey defaultHttp2Connection$DefaultPropertyKey, V v) {
        resizeIfNecessary(defaultHttp2Connection$DefaultPropertyKey.index);
        Object[] objArr = this.values;
        int i = defaultHttp2Connection$DefaultPropertyKey.index;
        V v2 = (V) objArr[i];
        objArr[i] = v;
        return v2;
    }

    public <V> V get(DefaultHttp2Connection$DefaultPropertyKey defaultHttp2Connection$DefaultPropertyKey) {
        int i = defaultHttp2Connection$DefaultPropertyKey.index;
        Object[] objArr = this.values;
        if (i >= objArr.length) {
            return null;
        }
        return (V) objArr[i];
    }

    public <V> V remove(DefaultHttp2Connection$DefaultPropertyKey defaultHttp2Connection$DefaultPropertyKey) {
        int i = defaultHttp2Connection$DefaultPropertyKey.index;
        Object[] objArr = this.values;
        if (i >= objArr.length) {
            return null;
        }
        V v = (V) objArr[i];
        objArr[i] = null;
        return v;
    }

    public void resizeIfNecessary(int i) {
        Object[] objArr = this.values;
        if (i >= objArr.length) {
            this.values = Arrays.copyOf(objArr, this.this$1.this$0.propertyKeyRegistry.size());
        }
    }

    public /* synthetic */ DefaultHttp2Connection$DefaultStream$PropertyMap(DefaultHttp2Connection$DefaultStream defaultHttp2Connection$DefaultStream, DefaultHttp2Connection$1 defaultHttp2Connection$1) {
        this(defaultHttp2Connection$DefaultStream);
    }
}
