package okhttp3;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class OkHttpClient$Builder$addNetworkInterceptor$2 implements Interceptor {
    final /* synthetic */ Function1 $block;

    public OkHttpClient$Builder$addNetworkInterceptor$2(Function1 function1) {
        this.$block = function1;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor$Chain interceptor$Chain) {
        interceptor$Chain.getClass();
        return (Response) this.$block.invoke(interceptor$Chain);
    }
}
