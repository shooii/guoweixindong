package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCaptureSession$CaptureCallback;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build$VERSION;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.CaptureNoResponseQuirk;
import androidx.camera.core.impl.utils.SurfaceUtil;
import androidx.camera.core.impl.utils.SurfaceUtil$a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class p80 implements q80 {
    public final Object a;
    public final List b;
    public final p80$d c;
    public lu4$a d;
    public lu4 e;
    public mf4 f;
    public final Map g;
    public List h;
    public p80$c i;
    public p80$c j;
    public yl2 k;
    public iy$a l;
    public Map m;
    public final tm4 n;
    public final e15 o;
    public final e64 p;
    public final r51 q;
    public final zw4 r;
    public final boolean s;

    public p80(r51 r51Var, xz3 xz3Var, boolean z, d20 d20Var) {
        this.a = new Object();
        this.b = new ArrayList();
        this.g = new HashMap();
        this.h = Collections.EMPTY_LIST;
        p80$c p80_c = p80$c.UNINITIALIZED;
        this.i = p80_c;
        this.j = p80_c;
        this.m = new HashMap();
        this.n = new tm4();
        this.o = new e15();
        A(p80$c.INITIALIZED);
        this.q = r51Var;
        this.c = new p80$d(this);
        this.p = new e64(xz3Var.a(CaptureNoResponseQuirk.class));
        this.r = new zw4(xz3Var);
        this.s = z;
    }

    public static /* synthetic */ void j(p80 p80Var) {
        synchronized (p80Var.a) {
            if (p80Var.b.isEmpty()) {
                return;
            }
            try {
                p80Var.w(p80Var.b);
                p80Var.b.clear();
            } catch (Throwable th) {
                p80Var.b.clear();
                throw th;
            }
        }
    }

    public static /* synthetic */ Object k(p80 p80Var, iy$a iy_a) {
        String str;
        synchronized (p80Var.a) {
            hw3.j(p80Var.l == null, "Release completer expected to be null");
            p80Var.l = iy_a;
            str = "Release[session=" + p80Var + "]";
        }
        return str;
    }

    public static /* synthetic */ yl2 l(p80 p80Var, mf4 mf4Var, CameraDevice cameraDevice, List list) {
        return p80Var.z(list, mf4Var, cameraDevice);
    }

    public static /* synthetic */ void m(p80 p80Var, CameraCaptureSession cameraCaptureSession, int i, boolean z) {
        synchronized (p80Var.a) {
            try {
                if (p80Var.j == p80$c.OPENED) {
                    p80Var.y(p80Var.f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ e15 n(p80 p80Var) {
        return p80Var.o;
    }

    public static /* synthetic */ void o(p80 p80Var, p80$c p80_c) {
        p80Var.A(p80_c);
    }

    public static Map r(Map map, Map map2) {
        HashMap map3 = new HashMap();
        for (Integer num : map.keySet()) {
            num.intValue();
            ArrayList arrayList = new ArrayList();
            int i = 0;
            for (mf4$f mf4_f : (List) map.get(num)) {
                SurfaceUtil$a surfaceUtil$aA = SurfaceUtil.a((Surface) map2.get(mf4_f.f()));
                if (i == 0) {
                    i = surfaceUtil$aA.a;
                }
                k80.a();
                int i2 = surfaceUtil$aA.b;
                int i3 = surfaceUtil$aA.c;
                String strD = mf4_f.d();
                Objects.requireNonNull(strD);
                arrayList.add(j80.a(i2, i3, strD));
            }
            if (i == 0 || arrayList.isEmpty()) {
                wn2.c("CaptureSession", "Skips to create instances for multi-resolution output. imageFormat: " + i + ", streamInfos size: " + arrayList.size());
            } else {
                List listCreateInstancesForMultiResolutionOutput = OutputConfiguration.createInstancesForMultiResolutionOutput(arrayList, i);
                if (listCreateInstancesForMultiResolutionOutput != null) {
                    for (mf4$f mf4_f2 : (List) map.get(num)) {
                        OutputConfiguration outputConfiguration = (OutputConfiguration) listCreateInstancesForMultiResolutionOutput.remove(0);
                        outputConfiguration.addSurface((Surface) map2.get(mf4_f2.f()));
                        map3.put(mf4_f2, new fo3(outputConfiguration));
                    }
                }
            }
        }
        return map3;
    }

    public static Map v(Collection collection) {
        HashMap map = new HashMap();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            mf4$f mf4_f = (mf4$f) it.next();
            if (mf4_f.g() > 0 && mf4_f.e().isEmpty()) {
                List arrayList = (List) map.get(Integer.valueOf(mf4_f.g()));
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(Integer.valueOf(mf4_f.g()), arrayList);
                }
                arrayList.add(mf4_f);
            }
        }
        HashMap map2 = new HashMap();
        for (Integer num : map.keySet()) {
            num.intValue();
            if (((List) map.get(num)).size() >= 2) {
                map2.put(num, (List) map.get(num));
            }
        }
        return map2;
    }

    public final void A(p80$c p80_c) {
        if (p80_c.ordinal() > this.i.ordinal()) {
            this.i = p80_c;
        }
        this.j = p80_c;
        if (!v15.c() || this.i.ordinal() < p80$c.GET_SURFACE.ordinal()) {
            return;
        }
        v15.d("CX:C2State[" + String.format("CaptureSession@%x", Integer.valueOf(hashCode())) + "]", p80_c.ordinal());
    }

    @Override // defpackage.q80
    public void a(List list) {
        synchronized (this.a) {
            try {
                switch (this.j) {
                    case UNINITIALIZED:
                        throw new IllegalStateException("issueCaptureRequests() should not be possible in state: " + this.j);
                    case RELEASED:
                    case RELEASING:
                    case CLOSED:
                        throw new IllegalStateException("Cannot issue capture request on a closed/released session.");
                    case INITIALIZED:
                    case GET_SURFACE:
                    case OPENING:
                        this.b.addAll(list);
                        break;
                    case OPENED:
                        this.b.addAll(list);
                        x();
                        break;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.q80
    public boolean b() {
        boolean z;
        synchronized (this.a) {
            try {
                p80$c p80_c = this.j;
                z = p80_c == p80$c.OPENED || p80_c == p80$c.OPENING;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.q80
    public void c() {
        ArrayList arrayList;
        synchronized (this.a) {
            try {
                if (this.b.isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(this.b);
                    this.b.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                o70 o70Var = (o70) obj;
                Iterator it = o70Var.c().iterator();
                while (it.hasNext()) {
                    ((u20) it.next()).a(o70Var.f());
                }
            }
        }
    }

    @Override // defpackage.q80
    public void close() {
        synchronized (this.a) {
            try {
                int iOrdinal = this.j.ordinal();
                if (iOrdinal == 0) {
                    throw new IllegalStateException("close() should not be possible in state: " + this.j);
                }
                if (iOrdinal == 2) {
                    A(p80$c.RELEASED);
                } else if (iOrdinal == 3) {
                    hw3.h(this.d, "The Opener shouldn't null in state:" + this.j);
                    this.d.stop();
                    A(p80$c.RELEASED);
                } else if (iOrdinal == 6 || iOrdinal == 7) {
                    hw3.h(this.d, "The Opener shouldn't null in state:" + this.j);
                    this.d.stop();
                    A(p80$c.CLOSED);
                    this.p.g();
                    this.f = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.q80
    public yl2 d(mf4 mf4Var, CameraDevice cameraDevice, lu4$a lu4_a) {
        synchronized (this.a) {
            try {
                if (this.j.ordinal() != 2) {
                    wn2.c("CaptureSession", "Open not allowed in state: " + this.j);
                    return vw1.n(new IllegalStateException("open() should not allow the state: " + this.j));
                }
                A(p80$c.GET_SURFACE);
                ArrayList arrayList = new ArrayList(mf4Var.o());
                this.h = arrayList;
                this.d = lu4_a;
                lw1 lw1VarF = lw1.b(lu4_a.h(arrayList, 5000L)).f(new m80(this, mf4Var, cameraDevice), this.d.l());
                vw1.j(lw1VarF, new p80$a(this), this.d.l());
                return vw1.s(lw1VarF);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x0054 A[Catch: all -> 0x001f, TryCatch #1 {, blocks: (B:4:0x0009, B:6:0x0011, B:28:0x0086, B:8:0x0015, B:11:0x001b, B:17:0x002a, B:16:0x0023, B:18:0x002f, B:20:0x0054, B:21:0x0058, B:23:0x005c, B:24:0x0067, B:26:0x0069, B:27:0x0081, B:31:0x008d, B:32:0x00a0), top: B:37:0x0009, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x005c A[Catch: all -> 0x001f, TryCatch #1 {, blocks: (B:4:0x0009, B:6:0x0011, B:28:0x0086, B:8:0x0015, B:11:0x001b, B:17:0x002a, B:16:0x0023, B:18:0x002f, B:20:0x0054, B:21:0x0058, B:23:0x005c, B:24:0x0067, B:26:0x0069, B:27:0x0081, B:31:0x008d, B:32:0x00a0), top: B:37:0x0009, inners: #0 }] */
    @Override // defpackage.q80
    public yl2 e(boolean z) {
        yl2 yl2VarA;
        synchronized (this.a) {
            int iOrdinal = this.j.ordinal();
            if (iOrdinal == 0) {
                throw new IllegalStateException("release() should not be possible in state: " + this.j);
            }
            switch (iOrdinal) {
                case 2:
                    A(p80$c.RELEASED);
                    return vw1.p(null);
                case 3:
                    hw3.h(this.d, "The Opener shouldn't null in state:" + this.j);
                    this.d.stop();
                    A(p80$c.RELEASED);
                    return vw1.p(null);
                case 4:
                    yl2VarA = this.k;
                    if (yl2VarA == null) {
                        yl2VarA = iy.a(new l80(this));
                        this.k = yl2VarA;
                    }
                    return yl2VarA;
                case 5:
                case 7:
                    lu4 lu4Var = this.e;
                    if (lu4Var != null) {
                        if (z) {
                            try {
                                lu4Var.d();
                            } catch (CameraAccessException e) {
                                wn2.d("CaptureSession", "Unable to abort captures.", e);
                            }
                        }
                        this.e.close();
                        break;
                    }
                    A(p80$c.RELEASING);
                    this.p.g();
                    hw3.h(this.d, "The Opener shouldn't null in state:" + this.j);
                    if (this.d.stop()) {
                        s();
                        return vw1.p(null);
                    }
                    yl2VarA = this.k;
                    if (yl2VarA == null) {
                        yl2VarA = iy.a(new l80(this));
                        this.k = yl2VarA;
                    }
                    return yl2VarA;
                case 6:
                    A(p80$c.RELEASING);
                    this.p.g();
                    hw3.h(this.d, "The Opener shouldn't null in state:" + this.j);
                    if (this.d.stop()) {
                        s();
                        return vw1.p(null);
                    }
                    yl2VarA = this.k;
                    if (yl2VarA == null) {
                        yl2VarA = iy.a(new l80(this));
                        this.k = yl2VarA;
                    }
                    return yl2VarA;
                default:
                    return vw1.p(null);
            }
        }
    }

    @Override // defpackage.q80
    public List f() {
        List listUnmodifiableList;
        synchronized (this.a) {
            listUnmodifiableList = Collections.unmodifiableList(this.b);
        }
        return listUnmodifiableList;
    }

    @Override // defpackage.q80
    public mf4 g() {
        mf4 mf4Var;
        synchronized (this.a) {
            mf4Var = this.f;
        }
        return mf4Var;
    }

    @Override // defpackage.q80
    public void h(mf4 mf4Var) {
        synchronized (this.a) {
            try {
                switch (this.j) {
                    case UNINITIALIZED:
                        throw new IllegalStateException("setSessionConfig() should not be possible in state: " + this.j);
                    case RELEASED:
                    case RELEASING:
                    case CLOSED:
                        throw new IllegalStateException("Session configuration cannot be set on a closed/released session.");
                    case INITIALIZED:
                    case GET_SURFACE:
                    case OPENING:
                        this.f = mf4Var;
                        break;
                    case OPENED:
                        this.f = mf4Var;
                        if (mf4Var == null) {
                            return;
                        }
                        if (!this.g.keySet().containsAll(mf4Var.o())) {
                            wn2.c("CaptureSession", "Does not have the proper configured lists");
                            return;
                        } else {
                            wn2.a("CaptureSession", "Attempting to submit CaptureRequest after setting");
                            y(this.f);
                        }
                        break;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.q80
    public void i(Map map) {
        synchronized (this.a) {
            this.m = map;
        }
    }

    public final int p(List list, t20 t20Var) {
        t20 t20Var2 = new t20();
        Iterator it = list.iterator();
        int iJ = -1;
        while (it.hasNext()) {
            CaptureRequest captureRequest = (CaptureRequest) it.next();
            lu4 lu4Var = this.e;
            Objects.requireNonNull(lu4Var);
            List listG = lu4Var.g(captureRequest);
            Iterator it2 = listG.iterator();
            while (it2.hasNext()) {
                t20Var2.a((CaptureRequest) it2.next(), Collections.singletonList(new u54(captureRequest, t20Var)));
            }
            iJ = this.e.j(listG, t20Var2);
        }
        return iJ;
    }

    public final CameraCaptureSession$CaptureCallback q(List list, CameraCaptureSession$CaptureCallback... cameraCaptureSession$CaptureCallbackArr) {
        ArrayList arrayList = new ArrayList(list.size() + cameraCaptureSession$CaptureCallbackArr.length);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(n70.a((u20) it.next()));
        }
        Collections.addAll(arrayList, cameraCaptureSession$CaptureCallbackArr);
        return t00.a(arrayList);
    }

    public void s() {
        p80$c p80_c = this.j;
        p80$c p80_c2 = p80$c.RELEASED;
        if (p80_c == p80_c2) {
            wn2.a("CaptureSession", "Skipping finishClose due to being state RELEASED.");
            return;
        }
        A(p80_c2);
        this.e = null;
        iy$a iy_a = this.l;
        if (iy_a != null) {
            iy_a.c(null);
            this.l = null;
        }
    }

    public final fo3 t(mf4$f mf4_f, Map map, String str) {
        long jLongValue;
        DynamicRangeProfiles dynamicRangeProfilesD;
        Surface surface = (Surface) map.get(mf4_f.f());
        hw3.h(surface, "Surface in OutputConfig not found in configuredSurfaceMap.");
        fo3 fo3Var = new fo3(mf4_f.g(), surface);
        if (str != null) {
            fo3Var.f(str);
        } else {
            fo3Var.f(mf4_f.d());
        }
        if (mf4_f.c() == 0) {
            fo3Var.e(1);
        } else if (mf4_f.c() == 1) {
            fo3Var.e(2);
        }
        if (!mf4_f.e().isEmpty()) {
            fo3Var.b();
            Iterator it = mf4_f.e().iterator();
            while (it.hasNext()) {
                Surface surface2 = (Surface) map.get((zw0) it.next());
                hw3.h(surface2, "Surface in OutputConfig not found in configuredSurfaceMap.");
                fo3Var.a(surface2);
            }
        }
        if (Build$VERSION.SDK_INT < 33 || (dynamicRangeProfilesD = this.q.d()) == null) {
            jLongValue = 1;
        } else {
            l51 l51VarB = mf4_f.b();
            Long lA = m51.a(l51VarB, dynamicRangeProfilesD);
            if (lA == null) {
                wn2.c("CaptureSession", "Requested dynamic range is not supported. Defaulting to STANDARD dynamic range profile.\nRequested dynamic range:\n  " + l51VarB);
                jLongValue = 1;
            } else {
                jLongValue = lA.longValue();
            }
        }
        fo3Var.d(jLongValue);
        return fo3Var;
    }

    public final List u(List list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            fo3 fo3Var = (fo3) it.next();
            if (!arrayList.contains(fo3Var.c())) {
                arrayList.add(fo3Var.c());
                arrayList2.add(fo3Var);
            }
        }
        return arrayList2;
    }

    public int w(List list) {
        synchronized (this.a) {
            try {
                if (this.j != p80$c.OPENED) {
                    wn2.a("CaptureSession", "Skipping issueBurstCaptureRequest due to session closed");
                    return -1;
                }
                if (list.isEmpty()) {
                    return -1;
                }
                try {
                    t20 t20Var = new t20();
                    ArrayList arrayList = new ArrayList();
                    wn2.a("CaptureSession", "Issuing capture request.");
                    Iterator it = list.iterator();
                    boolean z = false;
                    while (it.hasNext()) {
                        o70 o70Var = (o70) it.next();
                        if (!o70Var.i().isEmpty()) {
                            Iterator it2 = o70Var.i().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    if (o70Var.k() == 2) {
                                        z = true;
                                    }
                                    o70$a o70_aJ = o70$a.j(o70Var);
                                    if (o70Var.k() == 5 && o70Var.d() != null) {
                                        o70_aJ.n(o70Var.d());
                                    }
                                    mf4 mf4Var = this.f;
                                    if (mf4Var != null) {
                                        o70_aJ.e(mf4Var.k().g());
                                    }
                                    o70_aJ.e(o70Var.g());
                                    CaptureRequest captureRequestE = c20.e(o70_aJ.h(), this.e.e(), this.g, false, this.r);
                                    if (captureRequestE != null) {
                                        ArrayList arrayList2 = new ArrayList();
                                        Iterator it3 = o70Var.c().iterator();
                                        while (it3.hasNext()) {
                                            n70.b((u20) it3.next(), arrayList2);
                                        }
                                        t20Var.a(captureRequestE, arrayList2);
                                        arrayList.add(captureRequestE);
                                        break;
                                    }
                                    wn2.a("CaptureSession", "Skipping issuing request without surface.");
                                    return -1;
                                }
                                zw0 zw0Var = (zw0) it2.next();
                                if (!this.g.containsKey(zw0Var)) {
                                    wn2.a("CaptureSession", "Skipping capture request with invalid surface: " + zw0Var);
                                    break;
                                }
                            }
                        } else {
                            wn2.a("CaptureSession", "Skipping issuing empty capture request.");
                        }
                    }
                    if (arrayList.isEmpty()) {
                        wn2.a("CaptureSession", "Skipping issuing burst request due to no valid request elements");
                        return -1;
                    }
                    if (this.n.a(arrayList, z)) {
                        this.e.o();
                        t20Var.c(new o80(this));
                    }
                    if (this.o.b(arrayList, z)) {
                        t20Var.a((CaptureRequest) arrayList.get(arrayList.size() - 1), Collections.singletonList(new p80$b(this)));
                    }
                    mf4 mf4Var2 = this.f;
                    if (mf4Var2 == null || mf4Var2.m() != 1) {
                        return this.e.j(arrayList, t20Var);
                    }
                    return p(arrayList, t20Var);
                } catch (CameraAccessException e) {
                    wn2.c("CaptureSession", "Unable to access camera: " + e.getMessage());
                    Thread.dumpStack();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void x() {
        this.p.e().a(new n80(this), b70.a());
    }

    public int y(mf4 mf4Var) {
        synchronized (this.a) {
            try {
                if (mf4Var == null) {
                    wn2.a("CaptureSession", "Skipping issueRepeatingCaptureRequests for no configuration case.");
                    return -1;
                }
                if (this.j != p80$c.OPENED) {
                    wn2.a("CaptureSession", "Skipping issueRepeatingCaptureRequests due to session closed");
                    return -1;
                }
                o70 o70VarK = mf4Var.k();
                if (o70VarK.i().isEmpty()) {
                    wn2.a("CaptureSession", "Skipping issueRepeatingCaptureRequests for no surface.");
                    try {
                        this.e.o();
                    } catch (CameraAccessException e) {
                        wn2.c("CaptureSession", "Unable to access camera: " + e.getMessage());
                        Thread.dumpStack();
                    }
                    return -1;
                }
                try {
                    wn2.a("CaptureSession", "Issuing request for session.");
                    CaptureRequest captureRequestE = c20.e(o70VarK, this.e.e(), this.g, true, this.r);
                    if (captureRequestE == null) {
                        wn2.a("CaptureSession", "Skipping issuing empty request for session.");
                        return -1;
                    }
                    CameraCaptureSession$CaptureCallback cameraCaptureSession$CaptureCallbackD = this.p.d(q(o70VarK.c(), new CameraCaptureSession$CaptureCallback[0]));
                    int iM = mf4Var.m();
                    lu4 lu4Var = this.e;
                    if (iM != 1) {
                        return lu4Var.f(captureRequestE, cameraCaptureSession$CaptureCallbackD);
                    }
                    return this.e.i(lu4Var.g(captureRequestE), cameraCaptureSession$CaptureCallbackD);
                } catch (CameraAccessException e2) {
                    wn2.c("CaptureSession", "Unable to access camera: " + e2.getMessage());
                    Thread.dumpStack();
                    return -1;
                }
                throw th;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final yl2 z(List list, mf4 mf4Var, CameraDevice cameraDevice) {
        synchronized (this.a) {
            try {
                int iOrdinal = this.j.ordinal();
                if (iOrdinal == 0 || iOrdinal == 7 || iOrdinal == 2) {
                    return vw1.n(new IllegalStateException("openCaptureSession() should not be possible in state: " + this.j));
                }
                if (iOrdinal != 3) {
                    return vw1.n(new CancellationException("openCaptureSession() not execute in state: " + this.j));
                }
                this.g.clear();
                for (int i = 0; i < list.size(); i++) {
                    this.g.put((zw0) this.h.get(i), (Surface) list.get(i));
                }
                A(p80$c.OPENING);
                wn2.a("CaptureSession", "Opening capture session.");
                lu4$c lu4_cY = wu4.y(this.c, new wu4$a(mf4Var.l()));
                k20 k20Var = new k20(mf4Var.g());
                o70$a o70_aJ = o70$a.j(mf4Var.k());
                Map map = new HashMap();
                if (this.s && Build$VERSION.SDK_INT >= 35) {
                    map = r(v(mf4Var.i()), this.g);
                }
                ArrayList arrayList = new ArrayList();
                String strI0 = k20Var.i0(null);
                for (mf4$f mf4_f : mf4Var.i()) {
                    fo3 fo3VarT = (!this.s || Build$VERSION.SDK_INT < 35) ? null : (fo3) map.get(mf4_f);
                    if (fo3VarT == null) {
                        fo3VarT = t(mf4_f, this.g, strI0);
                        if (this.m.containsKey(mf4_f.f())) {
                            fo3VarT.g(((Long) this.m.get(mf4_f.f())).longValue());
                        }
                    }
                    arrayList.add(fo3VarT);
                }
                nf4 nf4VarB = this.d.b(mf4Var.m(), u(arrayList), lu4_cY);
                if (mf4Var.p() == 5 && mf4Var.h() != null) {
                    nf4VarB.a(l92.b(mf4Var.h()));
                }
                try {
                    CaptureRequest captureRequestF = c20.f(o70_aJ.h(), cameraDevice, this.r);
                    if (captureRequestF != null) {
                        nf4VarB.b(captureRequestF);
                    }
                    return this.d.m(cameraDevice, nf4VarB, this.h);
                } catch (CameraAccessException e) {
                    return vw1.n(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public p80(r51 r51Var, boolean z) {
        this(r51Var, new xz3(Collections.EMPTY_LIST), z, null);
    }

    public p80(r51 r51Var, xz3 xz3Var, d20 d20Var) {
        this(r51Var, xz3Var, false, d20Var);
    }

    public p80(r51 r51Var) {
        this(r51Var, false);
    }
}
