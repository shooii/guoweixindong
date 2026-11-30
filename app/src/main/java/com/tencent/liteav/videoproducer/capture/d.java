package com.tencent.liteav.videoproducer.capture;

import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.Size;
import com.tencent.liteav.base.util.l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class d {
    private static Size a(List<Size> list, Size size) {
        double d;
        double dAspectRatio = size.aspectRatio();
        Size size2 = new Size(640, 640);
        int i = size.width;
        int i2 = size2.width;
        if (i > i2 || size.height > size2.height) {
            int i3 = size.height;
            if (i > i3) {
                size2.height = (i2 * i3) / i;
            } else {
                size2.width = (size2.height * i) / i3;
            }
        } else {
            size2.set(size);
        }
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        long j = Long.MAX_VALUE;
        for (Size size3 : list) {
            sb.append(size3);
            sb.append(", ");
            long jRound = (size3.width < size2.width || size3.height < size2.height) ? Long.MAX_VALUE : Math.round(Math.abs(size3.aspectRatio() - dAspectRatio) * 10.0d);
            if (jRound < j) {
                arrayList.clear();
                arrayList.add(size3);
                j = jRound;
            } else if (jRound == j) {
                arrayList.add(size3);
            }
        }
        LiteavLog.i("CameraSupervisor", "support preview size list: ".concat(String.valueOf(sb)));
        Collections.sort(arrayList, e.a());
        int i4 = 0;
        Size size4 = (Size) arrayList.get(0);
        int area = size.getArea() * 1000;
        int size5 = arrayList.size();
        double dAbs = Double.MAX_VALUE;
        while (i4 < size5) {
            Object obj = arrayList.get(i4);
            i4++;
            Size size6 = (Size) obj;
            LiteavLog.i("CameraSupervisor", "size in same buck ".concat(String.valueOf(size6)));
            if (dAspectRatio > size6.aspectRatio()) {
                int i5 = size6.width;
                d = ((double) ((i5 * i5) * 1000)) / dAspectRatio;
            } else {
                int i6 = size6.height;
                d = ((double) (i6 * i6)) * dAspectRatio * 1000.0d;
            }
            double d2 = area;
            if (d / d2 >= 0.9d) {
                double d3 = d - d2;
                if (Math.abs(d3) < dAbs) {
                    dAbs = Math.abs(d3);
                    size4 = size6;
                }
            }
        }
        LiteavLog.i("CameraSupervisor", "best match preview size ".concat(String.valueOf(size4)));
        return new Size(size4.width, size4.height);
    }

    public static Size a(List<Size> list, l lVar, int i, int i2, int i3) {
        Size size = new Size(i, i2);
        LiteavLog.i("CameraSupervisor", "expectSize=" + size + ", cameraRotation=" + lVar + ", resolutionStrategy=" + i3);
        if (list != null && list.size() != 0) {
            if (lVar == l.ROTATION_90 || lVar == l.ROTATION_270) {
                size.swap();
            }
            if (i3 == 2) {
                return a(list, size, false);
            }
            if (i3 == 3) {
                return a(list, size, true);
            }
            return a(list, size);
        }
        LiteavLog.e("CameraSupervisor", "previewSizeList is empty.");
        return size;
    }

    private static Size a(List<Size> list, Size size, boolean z) {
        double dAbs;
        List<Size> arrayList = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        for (Size size2 : list) {
            sb.append(size2);
            sb.append(", ");
            if (size2.width >= size.width && size2.height >= size.height && (!z || a(size2, size))) {
                arrayList.add(size2);
            }
        }
        LiteavLog.i("CameraSupervisor", "Support preview size list: ".concat(String.valueOf(sb)));
        if (arrayList.size() == 0) {
            arrayList = list;
        }
        Size size3 = arrayList.get(0);
        double d = Double.MAX_VALUE;
        for (Size size4 : arrayList) {
            if (size.getArea() == 0) {
                dAbs = Double.MAX_VALUE;
            } else {
                double d2 = ((double) size4.width) / ((double) size4.height);
                double d3 = ((double) size.width) / ((double) size.height);
                dAbs = (Math.abs(d2 - d3) * 400.0d) + ((double) Math.abs(size4.width - size.width)) + ((double) Math.abs(size4.height - size.height));
                if (Math.abs(d3 - 1.0d) < 0.01d && size4.getWidth() < size4.getHeight()) {
                    dAbs += 20.0d;
                }
            }
            if (dAbs < d) {
                size3 = size4;
                d = dAbs;
            }
        }
        LiteavLog.i("CameraSupervisor", "Best match preview size ".concat(String.valueOf(size3)));
        return size3;
    }

    private static boolean a(Size size, Size size2) {
        double d = ((double) size.width) / ((double) size.height);
        double d2 = ((double) size2.width) / ((double) size2.height);
        double[] dArr = {1.0d, 1.3333333333333333d, 0.75d, 1.7777777777777777d, 0.5625d};
        for (int i = 0; i < 5; i++) {
            if (Math.abs(d - dArr[i]) < 0.01d) {
                return true;
            }
        }
        return Math.abs(d - d2) < 0.01d;
    }

    public static com.tencent.liteav.videoproducer.a.a a(com.tencent.liteav.videoproducer.a.a[] aVarArr, int i, boolean z) {
        if (aVarArr != null && aVarArr.length != 0) {
            int i2 = 0;
            for (com.tencent.liteav.videoproducer.a.a aVar : aVarArr) {
                LiteavLog.i("CameraSupervisor", "supported fps range: ".concat(String.valueOf(aVar)));
            }
            if (!z) {
                Arrays.sort(aVarArr, f.a());
                int length = aVarArr.length;
                while (i2 < length) {
                    com.tencent.liteav.videoproducer.a.a aVar2 = aVarArr[i2];
                    if (aVar2.a >= i) {
                        return aVar2;
                    }
                    i2++;
                }
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (com.tencent.liteav.videoproducer.a.a aVar3 : aVarArr) {
                if (aVar3.a < aVar3.b) {
                    arrayList.add(aVar3);
                }
            }
            com.tencent.liteav.videoproducer.a.a[] aVarArr2 = (com.tencent.liteav.videoproducer.a.a[]) arrayList.toArray(new com.tencent.liteav.videoproducer.a.a[0]);
            Arrays.sort(aVarArr2, g.a());
            int length2 = aVarArr2.length;
            while (i2 < length2) {
                com.tencent.liteav.videoproducer.a.a aVar4 = aVarArr2[i2];
                if (i <= aVar4.b) {
                    return aVar4;
                }
                i2++;
            }
            if (aVarArr2.length > 0) {
                return aVarArr2[aVarArr2.length - 1];
            }
        }
        return null;
    }

    public static int a(float f, int i, int i2) {
        float f2;
        int i3 = 0;
        if (i > i2) {
            LiteavLog.w("CameraSupervisor", "calculateExposureCompensation invalid range [" + i + ", " + i2 + "]");
            return 0;
        }
        float fA = com.tencent.liteav.base.util.g.a(f, -1.0f, 1.0f);
        if (fA != 0.0f) {
            if (fA > 0.0f) {
                f2 = i2;
            } else {
                fA = Math.abs(fA);
                f2 = i;
            }
            i3 = (int) (fA * f2);
        }
        return com.tencent.liteav.base.util.g.a(i3, i, i2);
    }

    public static boolean a(Size size, Size size2, boolean z) {
        boolean z2 = false;
        if (size != null && size2 != null) {
            boolean z3 = size2.width <= size.width && size2.height <= size.height;
            if (a(size2) != a(size)) {
                z3 = false;
            }
            z2 = (!z || Math.abs(size2.aspectRatio() - size.aspectRatio()) <= 0.001d) ? z3 : false;
            LiteavLog.i("CameraSupervisor", "isSizeMatchingExpected:" + z2 + ", size:" + size + ", expectSize:" + size2);
        }
        return z2;
    }

    private static int a(Size size) {
        int i = size.width;
        int i2 = size.height;
        if (i == i2) {
            return 0;
        }
        return i > i2 ? 1 : 2;
    }
}
