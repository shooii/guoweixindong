package defpackage;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.util.Pair;
import android.util.Size;
import androidx.lifecycle.l;
import com.amap.api.services.core.AMapException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class s00 implements w40 {
    public final String a;
    public final r30 b;
    public final q00 c;
    public mz e;
    public final j44 j;
    public final xz3 l;
    public final g81 m;
    public final d50 n;
    public final pn4 o;
    public final Object d = new Object();
    public j44 f = null;
    public j44 g = null;
    public j44 h = null;
    public j44 i = null;
    public List k = null;

    public s00(String str, d50 d50Var, pn4 pn4Var) {
        String str2 = (String) hw3.g(str);
        this.a = str2;
        this.n = d50Var;
        r30 r30VarC = d50Var.c(str2);
        this.b = r30VarC;
        this.c = new q00(this);
        xz3 xz3VarA = v50.a(str, r30VarC);
        this.l = xz3VarA;
        this.m = new j20(str, xz3VarA);
        this.j = new j44(d60.a(d60$c.CLOSED));
        this.o = pn4Var;
    }

    public int A() {
        Integer num = (Integer) this.b.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        hw3.g(num);
        return num.intValue();
    }

    public boolean B() {
        return op2.b(this.b);
    }

    public void C(mz mzVar) {
        synchronized (this.d) {
            try {
                this.e = mzVar;
                j44 j44Var = this.i;
                if (j44Var != null) {
                    j44Var.t(mzVar.Y().h());
                }
                j44 j44Var2 = this.f;
                if (j44Var2 != null) {
                    j44Var2.t(this.e.W().g());
                }
                j44 j44Var3 = this.g;
                if (j44Var3 != null) {
                    j44Var3.t(this.e.W().h());
                }
                j44 j44Var4 = this.h;
                if (j44Var4 != null) {
                    j44Var4.t(this.e.L().c());
                }
                List<Pair> list = this.k;
                if (list != null) {
                    for (Pair pair : list) {
                        this.e.C((Executor) pair.second, (u20) pair.first);
                    }
                    this.k = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        D();
    }

    public final void D() {
        E();
    }

    public final void E() {
        String str;
        int iA = A();
        if (iA == 0) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_LIMITED";
        } else if (iA == 1) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_FULL";
        } else if (iA == 2) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_LEGACY";
        } else if (iA == 3) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_3";
        } else if (iA != 4) {
            str = "Unknown value: " + iA;
        } else {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_EXTERNAL";
        }
        wn2.e("Camera2CameraInfo", "Device Level: ".concat(str));
    }

    public void F(l lVar) {
        this.j.t(lVar);
    }

    public q00 a() {
        return this.c;
    }

    @Override // defpackage.v40
    public l c() {
        return this.j;
    }

    @Override // defpackage.w40
    public Set d() {
        return r51.a(this.b).c();
    }

    @Override // defpackage.w40
    public Set e() {
        int[] iArrD = this.b.e().d();
        if (iArrD == null) {
            return new HashSet();
        }
        HashSet hashSet = new HashSet();
        for (int i : iArrD) {
            hashSet.add(Integer.valueOf(i));
        }
        return hashSet;
    }

    @Override // defpackage.v40
    public int f() {
        return u(0);
    }

    @Override // defpackage.w40
    public String g() {
        return this.a;
    }

    @Override // defpackage.w40
    public Rect h() {
        Rect rect = (Rect) this.b.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        return ("robolectric".equals(Build.FINGERPRINT) && rect == null) ? new Rect(0, 0, AMapException.CODE_AMAP_SHARE_LICENSE_IS_EXPIRED, AMapException.CODE_AMAP_ROUTE_OUT_OF_SERVICE) : (Rect) hw3.g(rect);
    }

    @Override // defpackage.v40
    public int i() {
        Integer num = (Integer) this.b.a(CameraCharacteristics.LENS_FACING);
        hw3.b(num != null, "Unable to get the lens facing of the camera.");
        return ak2.a(num.intValue());
    }

    @Override // defpackage.w40
    public void j(Executor executor, u20 u20Var) {
        synchronized (this.d) {
            try {
                mz mzVar = this.e;
                if (mzVar != null) {
                    mzVar.C(executor, u20Var);
                    return;
                }
                List arrayList = this.k;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.k = arrayList;
                }
                arrayList.add(new Pair(u20Var, executor));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w40
    public List k(int i) {
        Size[] sizeArrA = this.b.e().a(i);
        return sizeArrA != null ? Arrays.asList(sizeArrA) : Collections.EMPTY_LIST;
    }

    @Override // defpackage.w40
    public Object l() {
        return this.b.j();
    }

    @Override // defpackage.v40
    public boolean m() {
        r30 r30Var = this.b;
        Objects.requireNonNull(r30Var);
        return oq1.a(new r00(r30Var));
    }

    @Override // defpackage.w40
    public xz3 o() {
        return this.l;
    }

    @Override // defpackage.w40
    public List p(int i) {
        Size[] sizeArrF = this.b.e().f(i);
        return sizeArrF != null ? Arrays.asList(sizeArrF) : Collections.EMPTY_LIST;
    }

    @Override // defpackage.w40
    public Set q() {
        HashSet hashSet = new HashSet();
        int[] iArr = (int[]) this.b.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        if (iArr != null) {
            for (int i : iArr) {
                hashSet.add(Integer.valueOf(i));
            }
        }
        return hashSet;
    }

    @Override // defpackage.w40
    public void r(u20 u20Var) {
        synchronized (this.d) {
            try {
                mz mzVar = this.e;
                if (mzVar != null) {
                    mzVar.j0(u20Var);
                    return;
                }
                List list = this.k;
                if (list == null) {
                    return;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((Pair) it.next()).first == u20Var) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.v40
    public fd1 s() {
        synchronized (this.d) {
            try {
                mz mzVar = this.e;
                if (mzVar == null) {
                    return ed1.e(this.b);
                }
                return mzVar.I().f();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.v40
    public String t() {
        return A() == 2 ? "androidx.camera.camera2.legacy" : "androidx.camera.camera2";
    }

    @Override // defpackage.v40
    public int u(int i) {
        return l50.a(l50.b(i), z(), 1 == i());
    }

    @Override // defpackage.v40
    public l v() {
        synchronized (this.d) {
            try {
                mz mzVar = this.e;
                j44 j44Var = this.i;
                if (mzVar == null) {
                    if (j44Var == null) {
                        j44Var = new j44(mi5.f(this.b));
                        this.i = j44Var;
                    }
                    return j44Var;
                }
                if (j44Var != null) {
                    return j44Var;
                }
                return mzVar.Y().h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.v40
    public boolean w(xq1 xq1Var) {
        synchronized (this.d) {
            try {
                mz mzVar = this.e;
                if (mzVar == null) {
                    return false;
                }
                return mzVar.K().K(xq1Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public r30 y() {
        return this.b;
    }

    public int z() {
        Integer num = (Integer) this.b.a(CameraCharacteristics.SENSOR_ORIENTATION);
        hw3.g(num);
        return num.intValue();
    }
}
