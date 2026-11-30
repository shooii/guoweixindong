package defpackage;

import android.content.Context;
import android.content.pm.PackageManager$NameNotFoundException;
import android.content.pm.ServiceInfo;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraDevice$CameraDeviceSetup;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureRequest$Builder;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.media.ImageReader;
import android.media.MediaCodec;
import android.os.Bundle;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Size;
import android.view.SurfaceHolder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ii1 implements vh1 {
    public static final ii1$c k = new ii1$c(null);
    public static final ii1$b l = new ii1$b();
    public final Context c;
    public final String d;
    public final d50 e;
    public final lj2 f;
    public final lj2 g;
    public final lj2 h;
    public final lj2 i;
    public final lj2 j;

    public ii1(Context context, String str, d50 d50Var) {
        context.getClass();
        str.getClass();
        d50Var.getClass();
        this.c = context;
        this.d = str;
        this.e = d50Var;
        this.f = rj2.a(new ei1(this));
        this.g = rj2.a(new fi1(this));
        this.h = rj2.a(new gi1(this));
        this.i = rj2.a(new ci1(this));
        this.j = rj2.a(new di1(this));
    }

    public static boolean c(ii1 ii1Var) {
        return nc2.a(ii1Var.o(), Boolean.FALSE);
    }

    public static DynamicRangeProfiles d(ii1 ii1Var) {
        return r51.a(ii1Var.k()).d();
    }

    public static CameraDevice$CameraDeviceSetup e(ii1 ii1Var) {
        if (ii1Var.e.i().isCameraDeviceSetupSupported(ii1Var.d)) {
            return ii1Var.e.i().getCameraDeviceSetup(ii1Var.d);
        }
        return null;
    }

    public static r30 f(ii1 ii1Var) throws l60 {
        try {
            r30 r30VarC = ii1Var.e.c(ii1Var.d);
            r30VarC.getClass();
            return r30VarC;
        } catch (s20 e) {
            throw m60.a(e);
        }
    }

    public static i40 g(ii1 ii1Var) {
        return new j40(ii1Var.c).a(ii1Var.d);
    }

    @Override // defpackage.vh1
    public boolean b(mf4 mf4Var) throws Exception {
        mf4Var.getClass();
        List listI = i(mf4Var);
        ArrayList arrayList = new ArrayList(if0.u(listI, 10));
        Iterator it = listI.iterator();
        while (it.hasNext()) {
            arrayList.add(((ii1$a) it.next()).a());
        }
        SessionConfiguration sessionConfigurationJ = j(arrayList, mf4Var);
        if (sessionConfigurationJ == null) {
            return false;
        }
        int iA = m().a(sessionConfigurationJ).a();
        wn2.a("FeatureCombinationQueryImpl", "isSupported: supported = " + iA + " for session config with " + s(mf4Var));
        boolean z = iA == 1;
        Iterator it2 = listI.iterator();
        while (it2.hasNext()) {
            ai1.a((AutoCloseable) it2.next());
        }
        return z;
    }

    public final void h(OutputConfiguration outputConfiguration, mf4$f mf4_f) {
        DynamicRangeProfiles dynamicRangeProfilesN = n();
        if (dynamicRangeProfilesN == null) {
            return;
        }
        Long lA = m51.a(mf4_f.b(), dynamicRangeProfilesN);
        if (lA != null) {
            outputConfiguration.setDynamicRangeProfile(lA.longValue());
        } else {
            xm5.a("Required value was null.");
        }
    }

    public final List i(mf4 mf4Var) {
        ii1$a ii1_aQ;
        List listI = mf4Var.i();
        listI.getClass();
        List<mf4$f> list = listI;
        ArrayList arrayList = new ArrayList(if0.u(list, 10));
        for (mf4$f mf4_f : list) {
            if (p()) {
                mf4_f.getClass();
                ii1_aQ = r(mf4_f);
            } else {
                mf4_f.getClass();
                ii1_aQ = q(mf4_f);
            }
            if (mf4_f.f().g() != null) {
                h(ii1_aQ.a(), mf4_f);
            }
            arrayList.add(ii1_aQ);
        }
        return arrayList;
    }

    public final SessionConfiguration j(List list, mf4 mf4Var) {
        SessionConfiguration sessionConfiguration = new SessionConfiguration(0, list, b70.a(), l);
        CameraDevice$CameraDeviceSetup cameraDevice$CameraDeviceSetupL = l();
        if (cameraDevice$CameraDeviceSetupL == null) {
            return null;
        }
        CaptureRequest$Builder captureRequest$BuilderCreateCaptureRequest = cameraDevice$CameraDeviceSetupL.createCaptureRequest(mf4Var.p());
        captureRequest$BuilderCreateCaptureRequest.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, mf4Var.e());
        if (mf4Var.k().h() == 2) {
            captureRequest$BuilderCreateCaptureRequest.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 2);
        }
        sessionConfiguration.setSessionParameters(captureRequest$BuilderCreateCaptureRequest.build());
        return sessionConfiguration;
    }

    public final r30 k() {
        return (r30) this.h.getValue();
    }

    public final CameraDevice$CameraDeviceSetup l() {
        return zh1.a(this.g.getValue());
    }

    public final i40 m() {
        return (i40) this.f.getValue();
    }

    public final DynamicRangeProfiles n() {
        return yh1.a(this.i.getValue());
    }

    public final Boolean o() {
        try {
            ServiceInfo[] serviceInfoArr = this.c.getPackageManager().getPackageInfo(this.c.getPackageName(), 132).services;
            if (serviceInfoArr == null) {
                return Boolean.FALSE;
            }
            Iterator itA = ld.a(serviceInfoArr);
            while (itA.hasNext()) {
                Bundle bundle = ((ServiceInfo) itA.next()).metaData;
                if (bundle != null && bundle.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY") != null) {
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        } catch (PackageManager$NameNotFoundException unused) {
            return null;
        }
    }

    public final boolean p() {
        return ((Boolean) this.j.getValue()).booleanValue();
    }

    public final ii1$a q(mf4$f mf4_f) {
        long j;
        Class clsG = mf4_f.f().g();
        if (nc2.a(clsG, MediaCodec.class)) {
            j = PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
        } else if (nc2.a(clsG, SurfaceHolder.class)) {
            j = PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        } else {
            j = nc2.a(clsG, SurfaceTexture.class) ? 256L : 0L;
        }
        long j2 = j;
        wn2.a("FeatureCombinationQueryImpl", "toConcreteOutputConfiguration: surface containerClass = " + mf4_f.f().g() + ", usageFlag = " + j2);
        ImageReader imageReaderNewInstance = ImageReader.newInstance(mf4_f.f().h().getWidth(), mf4_f.f().h().getHeight(), mf4_f.f().i(), 1, j2);
        imageReaderNewInstance.getClass();
        return new ii1$a(new OutputConfiguration(imageReaderNewInstance.getSurface()), imageReaderNewInstance);
    }

    public final ii1$a r(mf4$f mf4_f) {
        OutputConfiguration outputConfigurationA;
        Class clsG = mf4_f.f().g();
        wn2.a("FeatureCombinationQueryImpl", "toDeferredOutputConfiguration: surface containerClass = " + mf4_f.f().g());
        if (clsG != null) {
            Size sizeH = mf4_f.f().h();
            if (sizeH == null) {
                xm5.a("Required value was null.");
                return null;
            }
            outputConfigurationA = new OutputConfiguration(sizeH, clsG);
        } else {
            xh1.a();
            outputConfigurationA = wh1.a(mf4_f.f().i(), mf4_f.f().h());
        }
        return new ii1$a(outputConfigurationA, null, 2, null);
    }

    public final String s(mf4 mf4Var) {
        StringBuilder sb = new StringBuilder("sessionParameters=[");
        sb.append("fpsRange=" + mf4Var.e());
        sb.append(", previewStabilizationMode=" + mf4Var.k().h());
        sb.append("], outputConfigurations=[");
        List listI = mf4Var.i();
        listI.getClass();
        int i = 0;
        for (Object obj : listI) {
            int i2 = i + 1;
            if (i < 0) {
                hf0.t();
            }
            mf4$f mf4_f = (mf4$f) obj;
            if (i != 0) {
                sb.append(",");
            }
            sb.append("{format=" + mf4_f.f().i() + ", size=" + mf4_f.f().h() + ", dynamicRange=" + mf4_f.b() + ", class=" + mf4_f.f().g() + '}');
            i = i2;
        }
        sb.append("]");
        return sb.toString();
    }
}
