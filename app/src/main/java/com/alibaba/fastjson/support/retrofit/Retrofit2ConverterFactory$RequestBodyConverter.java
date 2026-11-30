package com.alibaba.fastjson.support.retrofit;

import com.alibaba.fastjson.JSON;
import java.io.IOException;
import okhttp3.RequestBody;
import retrofit2.Converter;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class Retrofit2ConverterFactory$RequestBodyConverter<T> implements Converter<T, RequestBody> {
    final /* synthetic */ Retrofit2ConverterFactory this$0;

    public Retrofit2ConverterFactory$RequestBodyConverter(Retrofit2ConverterFactory retrofit2ConverterFactory) {
        this.this$0 = retrofit2ConverterFactory;
    }

    /* JADX INFO: renamed from: convert, reason: collision with other method in class */
    public RequestBody m1convert(T t) throws IOException {
        try {
            return RequestBody.create(Retrofit2ConverterFactory.access$100(), JSON.toJSONBytes(t, Retrofit2ConverterFactory.access$000(this.this$0).getSerializeFilters(), Retrofit2ConverterFactory.access$000(this.this$0).getSerializerFeatures()));
        } catch (Exception e) {
            throw new IOException("Could not write JSON: " + e.getMessage(), e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* bridge */ /* synthetic */ Object convert(Object obj) throws IOException {
        return m1convert(obj);
    }
}
