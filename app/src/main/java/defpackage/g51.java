package defpackage;

import android.graphics.Bitmap;
import android.graphics.Bitmap$Config;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint$Style;
import android.graphics.PorterDuff$Mode;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import com.amap.api.location.AMapLocation;
import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.utils.BluetoothUtils;
import com.google.common.collect.p;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class g51 implements eq4 {
    public static final byte[] h = {0, 7, 8, 15};
    public static final byte[] i = {0, 119, -120, -1};
    public static final byte[] j = {0, 17, 34, Command.COMMAND_MULTIPOINT, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    public final Paint a;
    public final Paint b;
    public final Canvas c;
    public final g51$b d;
    public final g51$a e;
    public final g51$h f;
    public Bitmap g;

    public g51(List list) {
        op3 op3Var = new op3((byte[]) list.get(0));
        int iY = op3Var.Y();
        int iY2 = op3Var.Y();
        Paint paint = new Paint();
        this.a = paint;
        paint.setStyle(Paint$Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff$Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setStyle(Paint$Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff$Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.c = new Canvas();
        this.d = new g51$b(719, 575, 0, 719, 0, 575);
        this.e = new g51$a(0, d(), e(), f());
        this.f = new g51$h(iY, iY2);
    }

    public static byte[] c(int i2, int i3, np3 np3Var) {
        byte[] bArr = new byte[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            bArr[i4] = (byte) np3Var.h(i3);
        }
        return bArr;
    }

    public static int[] d() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    public static int[] e() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i2 = 1; i2 < 16; i2++) {
            if (i2 < 8) {
                iArr[i2] = g(BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA, (i2 & 1) != 0 ? 255 : 0, (i2 & 2) != 0 ? 255 : 0, (i2 & 4) != 0 ? 255 : 0);
            } else {
                iArr[i2] = g(BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA, (i2 & 1) != 0 ? 127 : 0, (i2 & 2) != 0 ? 127 : 0, (i2 & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    public static int[] f() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            int i3 = BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA;
            if (i2 < 8) {
                int i4 = (i2 & 1) != 0 ? 255 : 0;
                int i5 = (i2 & 2) != 0 ? 255 : 0;
                if ((i2 & 4) == 0) {
                    i3 = 0;
                }
                iArr[i2] = g(63, i4, i5, i3);
            } else {
                int i6 = i2 & 136;
                if (i6 == 0) {
                    iArr[i2] = g(BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA, ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0), ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0), ((i2 & 4) == 0 ? 0 : 85) + ((i2 & 64) == 0 ? 0 : 170));
                } else if (i6 == 8) {
                    iArr[i2] = g(127, ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0), ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0), ((i2 & 4) == 0 ? 0 : 85) + ((i2 & 64) == 0 ? 0 : 170));
                } else if (i6 == 128) {
                    iArr[i2] = g(BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA, ((i2 & 1) != 0 ? 43 : 0) + 127 + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + 127 + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + 127 + ((i2 & 64) == 0 ? 0 : 85));
                } else if (i6 == 136) {
                    iArr[i2] = g(BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA, ((i2 & 1) != 0 ? 43 : 0) + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + ((i2 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    public static int g(int i2, int i3, int i4, int i5) {
        return (i2 << 24) | (i3 << 16) | (i4 << 8) | i5;
    }

    public static int h(np3 np3Var, int[] iArr, byte[] bArr, int i2, int i3, Paint paint, Canvas canvas) {
        int i4;
        int iH;
        int iH2;
        boolean z = false;
        while (true) {
            int iH3 = np3Var.h(2);
            if (iH3 != 0) {
                z = z;
                i4 = 1;
            } else {
                if (np3Var.g()) {
                    iH = np3Var.h(3) + 3;
                    iH2 = np3Var.h(2);
                } else {
                    if (np3Var.g()) {
                        i4 = 1;
                    } else {
                        int iH4 = np3Var.h(2);
                        if (iH4 == 0) {
                            z = true;
                        } else if (iH4 == 1) {
                            i4 = 2;
                        } else if (iH4 == 2) {
                            iH = np3Var.h(4) + 12;
                            iH2 = np3Var.h(2);
                        } else if (iH4 != 3) {
                            z = z;
                        } else {
                            iH = np3Var.h(8) + 29;
                            iH2 = np3Var.h(2);
                        }
                        iH3 = 0;
                        i4 = 0;
                    }
                    iH3 = 0;
                }
                z = z;
                i4 = iH;
                iH3 = iH2;
            }
            if (i4 != 0 && paint != null) {
                if (bArr != null) {
                    iH3 = bArr[iH3];
                }
                paint.setColor(iArr[iH3]);
                canvas.drawRect(i2, i3, i2 + i4, 1 + i3, paint);
            }
            i2 += i4;
            if (z) {
                return i2;
            }
            z = z;
        }
    }

    public static int i(np3 np3Var, int[] iArr, byte[] bArr, int i2, int i3, Paint paint, Canvas canvas) {
        int i4;
        int iH;
        int iH2;
        boolean z = false;
        while (true) {
            int iH3 = np3Var.h(4);
            if (iH3 != 0) {
                z = z;
                i4 = 1;
            } else if (np3Var.g()) {
                if (np3Var.g()) {
                    int iH4 = np3Var.h(2);
                    if (iH4 == 0) {
                        i4 = 1;
                        iH3 = 0;
                    } else if (iH4 == 1) {
                        iH3 = 0;
                        i4 = 2;
                        z = z;
                    } else if (iH4 == 2) {
                        iH = np3Var.h(4) + 9;
                        iH2 = np3Var.h(4);
                    } else if (iH4 != 3) {
                        z = z;
                        iH3 = 0;
                        i4 = 0;
                    } else {
                        iH = np3Var.h(8) + 25;
                        iH2 = np3Var.h(4);
                    }
                } else {
                    iH = np3Var.h(2) + 4;
                    iH2 = np3Var.h(4);
                }
                z = z;
                i4 = iH;
                iH3 = iH2;
            } else {
                int iH5 = np3Var.h(3);
                if (iH5 != 0) {
                    i4 = iH5 + 2;
                    iH3 = 0;
                } else {
                    z = true;
                    iH3 = 0;
                    i4 = 0;
                }
            }
            if (i4 != 0 && paint != null) {
                if (bArr != null) {
                    iH3 = bArr[iH3];
                }
                paint.setColor(iArr[iH3]);
                canvas.drawRect(i2, i3, i2 + i4, 1 + i3, paint);
            }
            i2 += i4;
            if (z) {
                return i2;
            }
            z = z;
        }
    }

    public static int j(np3 np3Var, int[] iArr, byte[] bArr, int i2, int i3, Paint paint, Canvas canvas) {
        boolean z;
        int iH;
        boolean z2 = false;
        while (true) {
            int iH2 = np3Var.h(8);
            if (iH2 != 0) {
                z = z2;
                iH = 1;
            } else if (np3Var.g()) {
                z = z2;
                iH = np3Var.h(7);
                iH2 = np3Var.h(8);
            } else {
                int iH3 = np3Var.h(7);
                if (iH3 != 0) {
                    z = z2;
                    iH = iH3;
                    iH2 = 0;
                } else {
                    z = true;
                    iH2 = 0;
                    iH = 0;
                }
            }
            if (iH != 0 && paint != null) {
                if (bArr != null) {
                    iH2 = bArr[iH2];
                }
                paint.setColor(iArr[iH2]);
                canvas.drawRect(i2, i3, i2 + iH, 1 + i3, paint);
            }
            i2 += iH;
            if (z) {
                return i2;
            }
            z2 = z;
        }
    }

    public static void k(byte[] bArr, int[] iArr, int i2, int i3, int i4, Paint paint, Canvas canvas) {
        int[] iArr2;
        Paint paint2;
        Canvas canvas2;
        byte[] bArr2;
        byte[] bArr3;
        np3 np3Var = new np3(bArr);
        byte[] bArrC = null;
        byte[] bArrC2 = null;
        int iH = i3;
        int i5 = i4;
        byte[] bArrC3 = null;
        while (np3Var.b() != 0) {
            int iH2 = np3Var.h(8);
            if (iH2 != 240) {
                switch (iH2) {
                    case 16:
                        iArr2 = iArr;
                        paint2 = paint;
                        canvas2 = canvas;
                        if (i2 != 3) {
                            if (i2 == 2) {
                                bArr3 = bArrC2 == null ? h : bArrC2;
                            } else {
                                bArr2 = null;
                            }
                            iH = h(np3Var, iArr2, bArr2, iH, i5, paint2, canvas2);
                            np3Var.c();
                        } else {
                            bArr3 = bArrC3 == null ? i : bArrC3;
                        }
                        bArr2 = bArr3;
                        iH = h(np3Var, iArr2, bArr2, iH, i5, paint2, canvas2);
                        np3Var.c();
                        break;
                    case 17:
                        iArr2 = iArr;
                        Paint paint3 = paint;
                        canvas2 = canvas;
                        paint2 = paint3;
                        iH = i(np3Var, iArr2, i2 == 3 ? bArrC == null ? j : bArrC : null, iH, i5, paint2, canvas2);
                        np3Var.c();
                        break;
                    case 18:
                        iArr2 = iArr;
                        paint2 = paint;
                        canvas2 = canvas;
                        iH = j(np3Var, iArr2, null, iH, i5, paint2, canvas2);
                        break;
                    default:
                        switch (iH2) {
                            case 32:
                                bArrC2 = c(4, 4, np3Var);
                                break;
                            case AMapLocation.ERROR_CODE_NO_COMPENSATION_CACHE /* 33 */:
                                bArrC3 = c(4, 8, np3Var);
                                break;
                            case 34:
                                bArrC = c(16, 8, np3Var);
                                break;
                        }
                        iArr2 = iArr;
                        paint2 = paint;
                        canvas2 = canvas;
                        break;
                }
            } else {
                iArr2 = iArr;
                paint2 = paint;
                canvas2 = canvas;
                i5 += 2;
                iH = i3;
            }
            iArr = iArr2;
            paint = paint2;
            canvas = canvas2;
        }
    }

    public static void l(g51$c g51_c, g51$a g51_a, int i2, int i3, int i4, Paint paint, Canvas canvas) {
        int[] iArr;
        if (i2 == 3) {
            iArr = g51_a.d;
        } else {
            iArr = i2 == 2 ? g51_a.c : g51_a.b;
        }
        int[] iArr2 = iArr;
        k(g51_c.c, iArr2, i2, i3, i4, paint, canvas);
        k(g51_c.d, iArr2, i2, i3, i4 + 1, paint, canvas);
    }

    public static g51$a n(np3 np3Var, int i2) {
        int[] iArr;
        int iH;
        int i3;
        int iH2;
        int iH3;
        int iH4;
        int i4 = 8;
        int iH5 = np3Var.h(8);
        np3Var.r(8);
        int i5 = 2;
        int i6 = i2 - 2;
        int[] iArrD = d();
        int[] iArrE = e();
        int[] iArrF = f();
        while (i6 > 0) {
            int iH6 = np3Var.h(i4);
            int iH7 = np3Var.h(i4);
            if ((iH7 & 128) != 0) {
                iArr = iArrD;
            } else {
                iArr = (iH7 & 64) != 0 ? iArrE : iArrF;
            }
            if ((iH7 & 1) != 0) {
                iH3 = np3Var.h(i4);
                iH4 = np3Var.h(i4);
                iH = np3Var.h(i4);
                iH2 = np3Var.h(i4);
                i3 = i6 - 6;
            } else {
                int iH8 = np3Var.h(6) << i5;
                int iH9 = np3Var.h(4) << 4;
                iH = np3Var.h(4) << 4;
                i3 = i6 - 4;
                iH2 = np3Var.h(i5) << 6;
                iH3 = iH8;
                iH4 = iH9;
            }
            if (iH3 == 0) {
                iH2 = 255;
                iH4 = 0;
                iH = 0;
            }
            double d = iH3;
            double d2 = iH4 - 128;
            double d3 = iH - 128;
            iArr[iH6] = g((byte) (255 - (iH2 & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA)), f85.n((int) (d + (1.402d * d2)), 0, BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA), f85.n((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA), f85.n((int) (d + (d3 * 1.772d)), 0, BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA));
            i6 = i3;
            iH5 = iH5;
            i4 = 8;
            i5 = 2;
        }
        return new g51$a(iH5, iArrD, iArrE, iArrF);
    }

    public static g51$b o(np3 np3Var) {
        int i2;
        int i3;
        int i4;
        int iH;
        np3Var.r(4);
        boolean zG = np3Var.g();
        np3Var.r(3);
        int iH2 = np3Var.h(16);
        int iH3 = np3Var.h(16);
        if (zG) {
            int iH4 = np3Var.h(16);
            int iH5 = np3Var.h(16);
            int iH6 = np3Var.h(16);
            iH = np3Var.h(16);
            i4 = iH5;
            i3 = iH6;
            i2 = iH4;
        } else {
            i2 = 0;
            i3 = 0;
            i4 = iH2;
            iH = iH3;
        }
        return new g51$b(iH2, iH3, i2, i4, i3, iH);
    }

    public static g51$c p(np3 np3Var) {
        byte[] bArr;
        int iH = np3Var.h(16);
        np3Var.r(4);
        int iH2 = np3Var.h(2);
        boolean zG = np3Var.g();
        np3Var.r(1);
        byte[] bArr2 = f85.f;
        if (iH2 != 1) {
            if (iH2 == 0) {
                int iH3 = np3Var.h(16);
                int iH4 = np3Var.h(16);
                if (iH3 > 0) {
                    bArr2 = new byte[iH3];
                    np3Var.k(bArr2, 0, iH3);
                }
                if (iH4 > 0) {
                    bArr = new byte[iH4];
                    np3Var.k(bArr, 0, iH4);
                }
            }
            return new g51$c(iH, zG, bArr2, bArr);
        }
        np3Var.r(np3Var.h(8) * 16);
        bArr = bArr2;
        return new g51$c(iH, zG, bArr2, bArr);
    }

    public static g51$d q(np3 np3Var, int i2) {
        int iH = np3Var.h(8);
        int iH2 = np3Var.h(4);
        int iH3 = np3Var.h(2);
        np3Var.r(2);
        int i3 = i2 - 2;
        SparseArray sparseArray = new SparseArray();
        while (i3 > 0) {
            int iH4 = np3Var.h(8);
            np3Var.r(8);
            i3 -= 6;
            sparseArray.put(iH4, new g51$e(np3Var.h(16), np3Var.h(16)));
        }
        return new g51$d(iH, iH2, iH3, sparseArray);
    }

    public static g51$f r(np3 np3Var, int i2) {
        int i3;
        int iH;
        int iH2;
        char c;
        int iH3 = np3Var.h(8);
        int i4 = 4;
        np3Var.r(4);
        boolean zG = np3Var.g();
        np3Var.r(3);
        int i5 = 16;
        int iH4 = np3Var.h(16);
        int iH5 = np3Var.h(16);
        int iH6 = np3Var.h(3);
        int iH7 = np3Var.h(3);
        int i6 = 2;
        np3Var.r(2);
        int iH8 = np3Var.h(8);
        int iH9 = np3Var.h(8);
        int iH10 = np3Var.h(4);
        int iH11 = np3Var.h(2);
        np3Var.r(2);
        int i7 = i2 - 10;
        SparseArray sparseArray = new SparseArray();
        while (i7 > 0) {
            int iH12 = np3Var.h(i5);
            int iH13 = np3Var.h(i6);
            int iH14 = np3Var.h(i6);
            int iH15 = np3Var.h(12);
            np3Var.r(i4);
            int iH16 = np3Var.h(12);
            int i8 = i7 - 6;
            if (iH13 != 1) {
                i3 = 2;
                if (iH13 != 2) {
                    iH2 = 0;
                    iH = 0;
                    i7 = i8;
                    c = '\b';
                }
                sparseArray.put(iH12, new g51$g(iH13, iH14, iH15, iH16, iH2, iH));
                i5 = 16;
                i6 = i3;
                i4 = 4;
            } else {
                i3 = 2;
            }
            c = '\b';
            i7 -= 8;
            iH2 = np3Var.h(8);
            iH = np3Var.h(8);
            sparseArray.put(iH12, new g51$g(iH13, iH14, iH15, iH16, iH2, iH));
            i5 = 16;
            i6 = i3;
            i4 = 4;
        }
        return new g51$f(iH3, zG, iH4, iH5, iH6, iH7, iH8, iH9, iH10, iH11, sparseArray);
    }

    public static void s(np3 np3Var, g51$h g51_h) {
        g51$f g51_f;
        int iH = np3Var.h(8);
        int iH2 = np3Var.h(16);
        int iH3 = np3Var.h(16);
        int iD = np3Var.d() + iH3;
        if (iH3 * 8 > np3Var.b()) {
            nn2.h("DvbParser", "Data field length exceeds limit");
            np3Var.r(np3Var.b());
            return;
        }
        switch (iH) {
            case 16:
                if (iH2 == g51_h.a) {
                    g51$d g51_d = g51_h.i;
                    g51$d g51_dQ = q(np3Var, iH3);
                    if (g51_dQ.c != 0) {
                        g51_h.i = g51_dQ;
                        g51_h.c.clear();
                        g51_h.d.clear();
                        g51_h.e.clear();
                    } else if (g51_d != null && g51_d.b != g51_dQ.b) {
                        g51_h.i = g51_dQ;
                    }
                }
                break;
            case 17:
                g51$d g51_d2 = g51_h.i;
                if (iH2 == g51_h.a && g51_d2 != null) {
                    g51$f g51_fR = r(np3Var, iH3);
                    if (g51_d2.c == 0 && (g51_f = (g51$f) g51_h.c.get(g51_fR.a)) != null) {
                        g51_fR.a(g51_f);
                    }
                    g51_h.c.put(g51_fR.a, g51_fR);
                }
                break;
            case 18:
                if (iH2 == g51_h.a) {
                    g51$a g51_aN = n(np3Var, iH3);
                    g51_h.d.put(g51_aN.a, g51_aN);
                } else if (iH2 == g51_h.b) {
                    g51$a g51_aN2 = n(np3Var, iH3);
                    g51_h.f.put(g51_aN2.a, g51_aN2);
                }
                break;
            case 19:
                if (iH2 == g51_h.a) {
                    g51$c g51_cP = p(np3Var);
                    g51_h.e.put(g51_cP.a, g51_cP);
                } else if (iH2 == g51_h.b) {
                    g51$c g51_cP2 = p(np3Var);
                    g51_h.g.put(g51_cP2.a, g51_cP2);
                }
                break;
            case 20:
                if (iH2 == g51_h.a) {
                    g51_h.h = o(np3Var);
                }
                break;
        }
        np3Var.s(iD - np3Var.d());
    }

    @Override // defpackage.eq4
    public void a(byte[] bArr, int i2, int i3, eq4$b eq4_b, wj0 wj0Var) {
        np3 np3Var = new np3(bArr, i3 + i2);
        np3Var.p(i2);
        wj0Var.accept(m(np3Var));
    }

    public final dm0 m(np3 np3Var) {
        int i2;
        while (np3Var.b() >= 48 && np3Var.h(8) == 15) {
            s(np3Var, this.f);
        }
        g51$h g51_h = this.f;
        g51$d g51_d = g51_h.i;
        if (g51_d == null) {
            return new dm0(p.of(), -9223372036854775807L, -9223372036854775807L);
        }
        g51$b g51_b = g51_h.h;
        if (g51_b == null) {
            g51_b = this.d;
        }
        Bitmap bitmap = this.g;
        if (bitmap == null || g51_b.a + 1 != bitmap.getWidth() || g51_b.b + 1 != this.g.getHeight()) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(g51_b.a + 1, g51_b.b + 1, Bitmap$Config.ARGB_8888);
            this.g = bitmapCreateBitmap;
            this.c.setBitmap(bitmapCreateBitmap);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray sparseArray = g51_d.d;
        int i3 = 0;
        while (i3 < sparseArray.size()) {
            this.c.save();
            g51$e g51_e = (g51$e) sparseArray.valueAt(i3);
            g51$f g51_f = (g51$f) this.f.c.get(sparseArray.keyAt(i3));
            int i4 = g51_e.a + g51_b.c;
            int i5 = g51_e.b + g51_b.e;
            this.c.clipRect(i4, i5, Math.min(g51_f.c + i4, g51_b.d), Math.min(g51_f.d + i5, g51_b.f));
            g51$a g51_a = (g51$a) this.f.d.get(g51_f.g);
            if (g51_a == null && (g51_a = (g51$a) this.f.f.get(g51_f.g)) == null) {
                g51_a = this.e;
            }
            g51$a g51_a2 = g51_a;
            SparseArray sparseArray2 = g51_f.k;
            int i6 = 0;
            while (i6 < sparseArray2.size()) {
                int iKeyAt = sparseArray2.keyAt(i6);
                g51$g g51_g = (g51$g) sparseArray2.valueAt(i6);
                g51$c g51_c = (g51$c) this.f.e.get(iKeyAt);
                if (g51_c == null) {
                    g51_c = (g51$c) this.f.g.get(iKeyAt);
                }
                if (g51_c != null) {
                    l(g51_c, g51_a2, g51_f.f, g51_g.c + i4, g51_g.d + i5, g51_c.b ? null : this.a, this.c);
                }
                i6++;
                sparseArray = sparseArray;
            }
            SparseArray sparseArray3 = sparseArray;
            if (g51_f.b) {
                int i7 = g51_f.f;
                if (i7 == 3) {
                    i2 = g51_a2.d[g51_f.h];
                } else {
                    i2 = i7 == 2 ? g51_a2.c[g51_f.i] : g51_a2.b[g51_f.j];
                }
                this.b.setColor(i2);
                this.c.drawRect(i4, i5, g51_f.c + i4, g51_f.d + i5, this.b);
            }
            arrayList.add(new vl0$b().f(Bitmap.createBitmap(this.g, i4, i5, g51_f.c, g51_f.d)).k(i4 / g51_b.a).l(0).h(i5 / g51_b.b, 0).i(0).n(g51_f.c / g51_b.a).g(g51_f.d / g51_b.b).a());
            this.c.drawColor(0, PorterDuff$Mode.CLEAR);
            this.c.restore();
            i3++;
            sparseArray = sparseArray3;
        }
        return new dm0(arrayList, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // defpackage.eq4
    public void reset() {
        this.f.a();
    }
}
