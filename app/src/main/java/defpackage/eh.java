package defpackage;

import android.media.AudioDeviceInfo;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface eh {
    void A();

    void B(boolean z);

    boolean a(zr1 zr1Var);

    zt3 b();

    void c(zt3 zt3Var);

    boolean d();

    void e(int i, int i2);

    void f(float f);

    void flush();

    void g(dv3 dv3Var);

    void h(jc0 jc0Var);

    boolean i();

    void j(int i);

    long k();

    int l(zr1 zr1Var);

    void m(int i);

    void n();

    void o(gf gfVar);

    void p(eh$d eh_d);

    void pause();

    void play();

    void q(vk vkVar);

    void r(int i);

    void release();

    void reset();

    void s(zr1 zr1Var, int i, int[] iArr);

    void setPreferredDevice(AudioDeviceInfo audioDeviceInfo);

    boolean t(ByteBuffer byteBuffer, long j, int i);

    void u();

    void v(lg lgVar);

    jg w(zr1 zr1Var);

    long x(boolean z);

    void z();

    default void y(long j) {
    }
}
