package defpackage;

import android.media.AudioDeviceInfo;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface kg {
    zt3 b();

    void c(zt3 zt3Var);

    void e(int i, int i2);

    void f(float f);

    void g(dv3 dv3Var);

    long h();

    boolean i();

    int j();

    void k(int i);

    void l();

    boolean m(ByteBuffer byteBuffer, int i, long j);

    void n(float f);

    void o(kg$a kg_a);

    boolean p();

    void pause();

    void play();

    long q();

    int r();

    void release();

    void setPreferredDevice(AudioDeviceInfo audioDeviceInfo);

    void stop();
}
