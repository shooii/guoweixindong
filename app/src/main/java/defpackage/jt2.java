package defpackage;

import android.media.MediaCodec$BufferInfo;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface jt2 {
    void a(int i, int i2, ul0 ul0Var, long j, int i3);

    void b(int i, int i2, int i3, long j, int i4);

    void c(Bundle bundle);

    void d(List list);

    MediaFormat e();

    void f();

    void flush();

    void g(List list);

    void h(int i);

    ByteBuffer i(int i);

    void j(Surface surface);

    default boolean k(jt2$c jt2_c) {
        return false;
    }

    boolean l();

    default void m(Runnable runnable) {
        runnable.run();
    }

    void n(int i, long j);

    int o();

    int p(MediaCodec$BufferInfo mediaCodec$BufferInfo);

    void q(int i, boolean z);

    ByteBuffer r(int i);

    void release();

    void s(jt2$d jt2_d, Handler handler);
}
