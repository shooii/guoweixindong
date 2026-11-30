package okhttp3;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public interface Interceptor$Chain {
    Call call();

    int connectTimeoutMillis();

    Connection connection();

    Response proceed(Request request) throws IOException;

    int readTimeoutMillis();

    Request request();

    Interceptor$Chain withConnectTimeout(int i, TimeUnit timeUnit);

    Interceptor$Chain withReadTimeout(int i, TimeUnit timeUnit);

    Interceptor$Chain withWriteTimeout(int i, TimeUnit timeUnit);

    int writeTimeoutMillis();
}
