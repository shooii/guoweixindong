package com.alibaba.fastjson.support.retrofit;

import com.alibaba.fastjson.JSON;
import java.io.IOException;
import java.lang.reflect.Type;
import okhttp3.ResponseBody;
import retrofit2.Converter;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class Retrofit2ConverterFactory$ResponseBodyConverter<T> implements Converter<ResponseBody, T> {
    final /* synthetic */ Retrofit2ConverterFactory this$0;
    private final Type type;

    public Retrofit2ConverterFactory$ResponseBodyConverter(Retrofit2ConverterFactory retrofit2ConverterFactory, Type type) {
        this.this$0 = retrofit2ConverterFactory;
        this.type = type;
    }

    public T convert(ResponseBody responseBody) throws IOException {
        try {
            try {
                T t = (T) JSON.parseObject(responseBody.bytes(), this.type, Retrofit2ConverterFactory.access$000(this.this$0).getFeatures());
                responseBody.close();
                return t;
            } catch (Exception e) {
                throw new IOException("JSON parse error: " + e.getMessage(), e);
            }
        } catch (Throwable th) {
            responseBody.close();
            throw th;
        }
    }

    public /* bridge */ /* synthetic */ Object convert(Object obj) throws IOException {
        return convert((ResponseBody) obj);
    }
}
