package defpackage;

import android.hardware.camera2.CameraCaptureSession$StateCallback;
import android.hardware.camera2.CameraDevice$StateCallback;
import android.hardware.camera2.params.InputConfiguration;
import android.util.Range;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class mf4$b extends mf4$a {
    public static mf4$b q(j75 j75Var, Size size) {
        mf4$e mf4_eY = j75Var.Y(null);
        if (mf4_eY == null) {
            ik5.a("Implementation is missing option unpacker for ", j75Var.r(j75Var.toString()));
            return null;
        }
        mf4$b mf4_b = new mf4$b();
        mf4_eY.a(size, j75Var, mf4_b);
        return mf4_b;
    }

    public mf4$b A(int i) {
        if (i != 0) {
            this.b.v(i);
        }
        return this;
    }

    public mf4$b a(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            u20 u20Var = (u20) it.next();
            this.b.c(u20Var);
            if (!this.e.contains(u20Var)) {
                this.e.add(u20Var);
            }
        }
        return this;
    }

    public mf4$b b(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            f((CameraDevice$StateCallback) it.next());
        }
        return this;
    }

    public mf4$b c(Collection collection) {
        this.b.a(collection);
        return this;
    }

    public mf4$b d(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            k((CameraCaptureSession$StateCallback) it.next());
        }
        return this;
    }

    public mf4$b e(u20 u20Var) {
        this.b.c(u20Var);
        if (!this.e.contains(u20Var)) {
            this.e.add(u20Var);
        }
        return this;
    }

    public mf4$b f(CameraDevice$StateCallback cameraDevice$StateCallback) {
        if (this.c.contains(cameraDevice$StateCallback)) {
            return this;
        }
        this.c.add(cameraDevice$StateCallback);
        return this;
    }

    public mf4$b g(bi0 bi0Var) {
        this.b.e(bi0Var);
        return this;
    }

    public mf4$b h(zw0 zw0Var) {
        return i(zw0Var, l51.d);
    }

    public mf4$b i(zw0 zw0Var, l51 l51Var) {
        this.a.add(mf4$f.a(zw0Var).b(l51Var).a());
        return this;
    }

    public mf4$b j(u20 u20Var) {
        this.b.c(u20Var);
        return this;
    }

    public mf4$b k(CameraCaptureSession$StateCallback cameraCaptureSession$StateCallback) {
        if (this.d.contains(cameraCaptureSession$StateCallback)) {
            return this;
        }
        this.d.add(cameraCaptureSession$StateCallback);
        return this;
    }

    public mf4$b l(zw0 zw0Var) {
        return m(zw0Var, l51.d);
    }

    public mf4$b m(zw0 zw0Var, l51 l51Var) {
        return n(zw0Var, l51Var, null, -1);
    }

    public mf4$b n(zw0 zw0Var, l51 l51Var, String str, int i) {
        this.a.add(mf4$f.a(zw0Var).d(str).b(l51Var).c(i).a());
        this.b.f(zw0Var);
        return this;
    }

    public mf4$b o(String str, Object obj) {
        this.b.g(str, obj);
        return this;
    }

    public mf4 p() {
        return new mf4(new ArrayList(this.a), new ArrayList(this.c), new ArrayList(this.d), new ArrayList(this.e), this.b.h(), this.f, this.g, this.h, this.i);
    }

    public List r() {
        return Collections.unmodifiableList(this.e);
    }

    public mf4$b s(mf4$d mf4_d) {
        this.f = mf4_d;
        return this;
    }

    public mf4$b t(Range range) {
        this.b.o(range);
        return this;
    }

    public mf4$b u(bi0 bi0Var) {
        this.b.q(bi0Var);
        return this;
    }

    public mf4$b v(InputConfiguration inputConfiguration) {
        this.g = inputConfiguration;
        return this;
    }

    public mf4$b w(zw0 zw0Var) {
        this.i = mf4$f.a(zw0Var).a();
        return this;
    }

    public mf4$b x(int i) {
        if (i != 0) {
            this.b.s(i);
        }
        return this;
    }

    public mf4$b y(int i) {
        this.h = i;
        return this;
    }

    public mf4$b z(int i) {
        this.b.t(i);
        return this;
    }
}
