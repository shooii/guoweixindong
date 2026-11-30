package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.ZslDisablerQuirk;
import androidx.camera.core.c;
import androidx.camera.core.d;
import androidx.camera.core.e;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class vi5 implements ri5 {
    public final r30 a;
    public final Executor b;
    public final xi5 c;
    public boolean d = false;
    public boolean e = false;
    public boolean f;
    public boolean g;
    public e h;
    public zw0 i;
    public vi5$b j;

    public vi5(r30 r30Var, Executor executor) {
        this.f = false;
        this.g = false;
        this.a = r30Var;
        this.b = executor;
        this.f = yi5.a(r30Var, 4);
        this.g = c11.b(ZslDisablerQuirk.class) != null;
        this.c = new xi5(3, new si5());
    }

    public static /* synthetic */ void i(vi5 vi5Var, n72 n72Var) {
        vi5Var.getClass();
        try {
            c cVarB = n72Var.b();
            if (cVarB != null) {
                vi5Var.c.d(cVarB);
            }
        } catch (IllegalStateException e) {
            wn2.c("ZslControlImpl", "Failed to acquire latest image IllegalStateException = " + e.getMessage());
        }
    }

    public static /* synthetic */ void j(e eVar, vi5$b vi5_b) {
        eVar.j();
        vi5_b.e();
    }

    @Override // defpackage.ri5
    public void a(mf4$b mf4_b) {
        k();
        if (this.d) {
            mf4_b.z(1);
            return;
        }
        if (this.g) {
            mf4_b.z(1);
            return;
        }
        Map mapM = m(this.a);
        if (!this.f || mapM.isEmpty() || !mapM.containsKey(34) || !n(this.a, 34)) {
            mf4_b.z(1);
            return;
        }
        Size size = (Size) mapM.get(34);
        d dVar = new d(size.getWidth(), size.getHeight(), 34, 9);
        e eVar = new e(dVar);
        Surface surface = eVar.getSurface();
        Objects.requireNonNull(surface);
        d82 d82Var = new d82(surface, new Size(eVar.getWidth(), eVar.getHeight()), 34);
        vi5$b vi5_b = new vi5$b(this.b);
        this.h = eVar;
        this.i = d82Var;
        this.j = vi5_b;
        eVar.f(new ti5(this), b70.b());
        d82Var.k().a(new ui5(eVar, vi5_b), this.b);
        mf4_b.l(d82Var);
        mf4_b.e(dVar.m());
        mf4_b.k(new vi5$a(this, vi5_b));
        mf4_b.v(new InputConfiguration(eVar.getWidth(), eVar.getHeight(), eVar.c()));
    }

    @Override // defpackage.ri5
    public boolean b() {
        return this.d;
    }

    @Override // defpackage.ri5
    public void c() {
        k();
    }

    @Override // defpackage.ri5
    public void d(boolean z) {
        this.e = z;
    }

    @Override // defpackage.ri5
    public void e(boolean z) {
        if (this.d != z && z) {
            l();
        }
        this.d = z;
    }

    @Override // defpackage.ri5
    public c f() {
        try {
            return (c) this.c.a();
        } catch (NoSuchElementException unused) {
            wn2.c("ZslControlImpl", "dequeueImageFromBuffer no such element");
            return null;
        }
    }

    @Override // defpackage.ri5
    public boolean g(c cVar) {
        vi5$b vi5_b = this.j;
        if (vi5_b != null) {
            return vi5_b.c(cVar);
        }
        return false;
    }

    @Override // defpackage.ri5
    public boolean h() {
        return this.e;
    }

    public final void k() {
        e eVar = this.h;
        if (eVar != null) {
            eVar.d();
            this.h = null;
        }
        vi5$b vi5_b = this.j;
        if (vi5_b != null) {
            vi5_b.b();
            this.j = null;
        }
        l();
        zw0 zw0Var = this.i;
        if (zw0Var != null) {
            zw0Var.d();
            this.i = null;
        }
    }

    public final void l() {
        xi5 xi5Var = this.c;
        while (!xi5Var.c()) {
            ((c) xi5Var.a()).close();
        }
    }

    public final Map m(r30 r30Var) {
        StreamConfigurationMap streamConfigurationMap;
        try {
            streamConfigurationMap = (StreamConfigurationMap) r30Var.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        } catch (AssertionError e) {
            wn2.c("ZslControlImpl", "Failed to retrieve StreamConfigurationMap, error = " + e.getMessage());
            streamConfigurationMap = null;
        }
        if (streamConfigurationMap == null || streamConfigurationMap.getInputFormats() == null) {
            return new HashMap();
        }
        HashMap map = new HashMap();
        for (int i : streamConfigurationMap.getInputFormats()) {
            Size[] inputSizes = streamConfigurationMap.getInputSizes(i);
            if (inputSizes != null) {
                Arrays.sort(inputSizes, new ig0(true));
                map.put(Integer.valueOf(i), inputSizes[0]);
            }
        }
        return map;
    }

    public final boolean n(r30 r30Var, int i) {
        int[] validOutputFormatsForInput;
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) r30Var.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null || (validOutputFormatsForInput = streamConfigurationMap.getValidOutputFormatsForInput(i)) == null) {
            return false;
        }
        for (int i2 : validOutputFormatsForInput) {
            if (i2 == 256) {
                return true;
            }
        }
        return false;
    }
}
