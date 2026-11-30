package defpackage;

import android.graphics.Rect;
import android.hardware.Camera$Area;
import android.hardware.Camera$Parameters;
import com.huawei.agconnect.exception.AGCServerException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class y30 {
    public static final Pattern a = Pattern.compile(";");

    public static List a(int i) {
        int i2 = -i;
        return Collections.singletonList(new Camera$Area(new Rect(i2, i2, i, i), 1));
    }

    public static String b(String str, Collection collection, String... strArr) {
        Arrays.toString(strArr);
        Objects.toString(collection);
        if (collection == null) {
            return null;
        }
        for (String str2 : strArr) {
            if (collection.contains(str2)) {
                return str2;
            }
        }
        return null;
    }

    public static void c(Camera$Parameters camera$Parameters) {
        String strB;
        if ("barcode".equals(camera$Parameters.getSceneMode()) || (strB = b("scene mode", camera$Parameters.getSupportedSceneModes(), "barcode")) == null) {
            return;
        }
        camera$Parameters.setSceneMode(strB);
    }

    public static void d(Camera$Parameters camera$Parameters, boolean z) {
        int minExposureCompensation = camera$Parameters.getMinExposureCompensation();
        int maxExposureCompensation = camera$Parameters.getMaxExposureCompensation();
        float exposureCompensationStep = camera$Parameters.getExposureCompensationStep();
        if (minExposureCompensation == 0 && maxExposureCompensation == 0) {
            return;
        }
        if (exposureCompensationStep > 0.0f) {
            int iMax = Math.max(Math.min(Math.round((z ? 0.0f : 1.5f) / exposureCompensationStep), maxExposureCompensation), minExposureCompensation);
            if (camera$Parameters.getExposureCompensation() == iMax) {
                return;
            }
            camera$Parameters.setExposureCompensation(iMax);
        }
    }

    public static void e(Camera$Parameters camera$Parameters) {
        f(camera$Parameters, 10, 20);
    }

    public static void f(Camera$Parameters camera$Parameters, int i, int i2) {
        int[] next;
        List<int[]> supportedPreviewFpsRange = camera$Parameters.getSupportedPreviewFpsRange();
        n(supportedPreviewFpsRange);
        if (supportedPreviewFpsRange == null || supportedPreviewFpsRange.isEmpty()) {
            return;
        }
        Iterator<int[]> it = supportedPreviewFpsRange.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            int i3 = next[0];
            int i4 = next[1];
            if (i3 >= i * 1000 && i4 <= i2 * 1000) {
                break;
            }
        }
        if (next == null) {
            return;
        }
        int[] iArr = new int[2];
        camera$Parameters.getPreviewFpsRange(iArr);
        if (Arrays.equals(iArr, next)) {
            Arrays.toString(next);
        } else {
            Arrays.toString(next);
            camera$Parameters.setPreviewFpsRange(next[0], next[1]);
        }
    }

    public static void g(Camera$Parameters camera$Parameters, c60$a c60_a, boolean z) {
        String strB;
        List<String> supportedFocusModes = camera$Parameters.getSupportedFocusModes();
        if (z || c60_a == c60$a.AUTO) {
            strB = b("focus mode", supportedFocusModes, "auto");
        } else if (c60_a == c60$a.CONTINUOUS) {
            strB = b("focus mode", supportedFocusModes, "continuous-picture", "continuous-video", "auto");
        } else if (c60_a == c60$a.INFINITY) {
            strB = b("focus mode", supportedFocusModes, "infinity");
        } else {
            strB = c60_a == c60$a.MACRO ? b("focus mode", supportedFocusModes, "macro") : null;
        }
        if (!z && strB == null) {
            strB = b("focus mode", supportedFocusModes, "macro", "edof");
        }
        if (strB == null || strB.equals(camera$Parameters.getFocusMode())) {
            return;
        }
        camera$Parameters.setFocusMode(strB);
    }

    public static void h(Camera$Parameters camera$Parameters) {
        if (camera$Parameters.getMaxNumFocusAreas() > 0) {
            m(camera$Parameters.getFocusAreas());
            List<Camera$Area> listA = a(AGCServerException.AUTHENTICATION_INVALID);
            m(listA);
            camera$Parameters.setFocusAreas(listA);
        }
    }

    public static void i(Camera$Parameters camera$Parameters) {
        String strB;
        if ("negative".equals(camera$Parameters.getColorEffect()) || (strB = b("color effect", camera$Parameters.getSupportedColorEffects(), "negative")) == null) {
            return;
        }
        camera$Parameters.setColorEffect(strB);
    }

    public static void j(Camera$Parameters camera$Parameters) {
        if (camera$Parameters.getMaxNumMeteringAreas() > 0) {
            Objects.toString(camera$Parameters.getMeteringAreas());
            List<Camera$Area> listA = a(AGCServerException.AUTHENTICATION_INVALID);
            m(listA);
            camera$Parameters.setMeteringAreas(listA);
        }
    }

    public static void k(Camera$Parameters camera$Parameters, boolean z) {
        List<String> supportedFlashModes = camera$Parameters.getSupportedFlashModes();
        String strB = z ? b("flash mode", supportedFlashModes, "torch", "on") : b("flash mode", supportedFlashModes, "off");
        if (strB == null || strB.equals(camera$Parameters.getFlashMode())) {
            return;
        }
        camera$Parameters.setFlashMode(strB);
    }

    public static void l(Camera$Parameters camera$Parameters) {
        if (!camera$Parameters.isVideoStabilizationSupported() || camera$Parameters.getVideoStabilization()) {
            return;
        }
        camera$Parameters.setVideoStabilization(true);
    }

    public static String m(Iterable iterable) {
        if (iterable == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Camera$Area camera$Area = (Camera$Area) it.next();
            sb.append(camera$Area.rect);
            sb.append(':');
            sb.append(camera$Area.weight);
            sb.append(' ');
        }
        return sb.toString();
    }

    public static String n(Collection collection) {
        if (collection == null || collection.isEmpty()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder("[");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            sb.append(Arrays.toString((int[]) it.next()));
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(']');
        return sb.toString();
    }
}
