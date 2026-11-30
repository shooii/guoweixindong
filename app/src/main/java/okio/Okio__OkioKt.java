package okio;

import defpackage.ea1;
import defpackage.f92;
import java.io.Closeable;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
final /* synthetic */ class Okio__OkioKt {
    public static final Sink blackhole() {
        return new BlackholeSink();
    }

    public static final BufferedSource buffer(Source source) {
        source.getClass();
        return new RealBufferedSource(source);
    }

    public static final <T extends Closeable, R> R use(T t, Function1 function1) throws Throwable {
        R r;
        function1.getClass();
        Throwable th = null;
        try {
            r = (R) function1.invoke(t);
            f92.b(1);
            if (t != null) {
                try {
                    t.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            f92.a(1);
        } catch (Throwable th3) {
            f92.b(1);
            if (t != null) {
                try {
                    t.close();
                } catch (Throwable th4) {
                    ea1.a(th3, th4);
                }
            }
            f92.a(1);
            th = th3;
            r = null;
        }
        if (th != null) {
            throw th;
        }
        r.getClass();
        return r;
    }

    public static final BufferedSink buffer(Sink sink) {
        sink.getClass();
        return new RealBufferedSink(sink);
    }
}
