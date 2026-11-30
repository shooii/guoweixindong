package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import android.media.Image;
import com.google.android.libraries.barhopper.BarhopperV3;
import com.google.android.libraries.barhopper.MultiScaleDecodingOptions;
import com.google.android.libraries.barhopper.MultiScaleDetectionOptions;
import com.google.android.libraries.barhopper.RecognitionOptions;
import com.iflytek.sparkchain.utils.Encrypter;
import com.umeng.analytics.pro.bc;
import io.netty.channel.internal.ChannelUtils;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ov5 extends q26 {
    public static final int[] d = {5, 7, 7, 7, 5, 5};
    public static final double[][] e = {new double[]{0.075d, 1.0d}, new double[]{0.1d, 1.0d}, new double[]{0.125d, 1.0d}, new double[]{0.2d, 2.0d}, new double[]{0.2d, 0.5d}, new double[]{0.15d, 1.0d}, new double[]{0.2d, 1.0d}, new double[]{0.25d, 1.0d}, new double[]{0.35d, 2.0d}, new double[]{0.35d, 0.5d}, new double[]{0.35d, 3.0d}, new double[]{0.35d, 0.3333d}, new double[]{0.3d, 1.0d}, new double[]{0.4d, 1.0d}, new double[]{0.5d, 1.0d}, new double[]{0.5d, 2.0d}, new double[]{0.5d, 0.5d}, new double[]{0.5d, 3.0d}, new double[]{0.5d, 0.3333d}, new double[]{0.6d, 1.0d}, new double[]{0.8d, 1.0d}, new double[]{1.0d, 1.0d}, new double[]{0.65d, 2.0d}, new double[]{0.65d, 0.5d}, new double[]{0.65d, 3.0d}, new double[]{0.65d, 0.3333d}, new double[]{1.0d, 1.0d}, new double[]{0.8d, 2.0d}, new double[]{0.8d, 0.5d}, new double[]{0.8d, 3.0d}, new double[]{0.8d, 0.3333d}, new double[]{1.0d, 1.0d}, new double[]{0.95d, 2.0d}, new double[]{0.95d, 0.5d}, new double[]{0.95d, 3.0d}, new double[]{0.95d, 0.3333d}};
    public final Context a;
    public final i16 b;
    public BarhopperV3 c;

    public ov5(Context context, i16 i16Var) {
        this.a = context;
        this.b = i16Var;
    }

    public static bz5 z(ew6 ew6Var, String str, String str2) {
        if (ew6Var == null || str == null) {
            return null;
        }
        Matcher matcher = Pattern.compile(str2).matcher(str);
        return new bz5(ew6Var.K(), ew6Var.I(), ew6Var.F(), ew6Var.G(), ew6Var.H(), ew6Var.J(), ew6Var.N(), matcher.find() ? matcher.group(1) : null);
    }

    public final in A(ByteBuffer byteBuffer, y46 y46Var, RecognitionOptions recognitionOptions) {
        BarhopperV3 barhopperV3 = (BarhopperV3) ew3.k(this.c);
        if (((ByteBuffer) ew3.k(byteBuffer)).isDirect()) {
            return barhopperV3.b(y46Var.d(), y46Var.a(), byteBuffer, recognitionOptions);
        }
        if (byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            return barhopperV3.e(y46Var.d(), y46Var.a(), byteBuffer.array(), recognitionOptions);
        }
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return barhopperV3.e(y46Var.d(), y46Var.a(), bArr, recognitionOptions);
    }

    public final List B(i52 i52Var, y46 y46Var, RecognitionOptions recognitionOptions) {
        in inVarI;
        qz5 qz5Var;
        b06 b06Var;
        c06 c06Var;
        h06 h06Var;
        g06 g06Var;
        uz5 uz5Var;
        gz5 gz5Var;
        kz5 kz5Var;
        nz5 nz5Var;
        int i;
        int i2;
        Point[] pointArr;
        int i3;
        int i4;
        b06[] b06VarArr;
        qz5[] qz5VarArr;
        wy5[] wy5VarArr;
        int iB = y46Var.b();
        int i5 = -1;
        if (iB == -1) {
            inVarI = ((BarhopperV3) ew3.k(this.c)).i((Bitmap) od3.y(i52Var), recognitionOptions);
        } else if (iB == 17) {
            inVarI = A((ByteBuffer) od3.y(i52Var), y46Var, recognitionOptions);
        } else if (iB != 35) {
            if (iB != 842094169) {
                wk5.a("Unsupported image format: ", y46Var.b());
                return null;
            }
            inVarI = A((ByteBuffer) od3.y(i52Var), y46Var, recognitionOptions);
        } else {
            inVarI = A(((Image) ew3.k((Image) od3.y(i52Var))).getPlanes()[0].getBuffer(), y46Var, recognitionOptions);
        }
        ArrayList arrayList = new ArrayList();
        Matrix matrixD = u72.b().d(y46Var.d(), y46Var.a(), y46Var.c());
        for (h46 h46Var : inVarI.H()) {
            if (h46Var.G() > 0 && matrixD != null) {
                float[] fArr = new float[8];
                List listV = h46Var.V();
                int iG = h46Var.G();
                for (int i6 = 0; i6 < iG; i6++) {
                    int i7 = i6 + i6;
                    fArr[i7] = ((mx5) listV.get(i6)).F();
                    fArr[i7 + 1] = ((mx5) listV.get(i6)).G();
                }
                matrixD.mapPoints(fArr);
                int iC = y46Var.c();
                int i8 = 0;
                while (i8 < iG) {
                    x06 x06Var = (x06) h46Var.k();
                    int i9 = i8 + i8;
                    hx5 hx5VarH = mx5.H();
                    hx5VarH.n((int) fArr[i9]);
                    hx5VarH.o((int) fArr[i9 + 1]);
                    x06Var.n((i8 + iC) % iG, (mx5) hx5VarH.j());
                    h46Var = (h46) x06Var.j();
                    i8++;
                    i5 = i5;
                }
            }
            int i10 = i5;
            if (h46Var.a0()) {
                sc7 sc7VarM = h46Var.M();
                qz5Var = new qz5(sc7VarM.K() - 1, sc7VarM.H(), sc7VarM.J(), sc7VarM.I());
            } else {
                qz5Var = null;
            }
            if (h46Var.c0()) {
                i66 i66VarH = h46Var.H();
                b06Var = new b06(i66VarH.I() - 1, i66VarH.H());
            } else {
                b06Var = null;
            }
            if (h46Var.d0()) {
                xx5 xx5VarO = h46Var.O();
                c06Var = new c06(xx5VarO.H(), xx5VarO.I());
            } else {
                c06Var = null;
            }
            if (h46Var.f0()) {
                iz5 iz5VarQ = h46Var.Q();
                h06Var = new h06(iz5VarQ.I(), iz5VarQ.H(), iz5VarQ.J() - 1);
            } else {
                h06Var = null;
            }
            if (h46Var.e0()) {
                oy5 oy5VarP = h46Var.P();
                g06Var = new g06(oy5VarP.H(), oy5VarP.I());
            } else {
                g06Var = null;
            }
            if (h46Var.b0()) {
                hh7 hh7VarN = h46Var.N();
                uz5Var = new uz5(hh7VarN.F(), hh7VarN.G());
            } else {
                uz5Var = null;
            }
            if (h46Var.X()) {
                x07 x07VarJ = h46Var.J();
                gz5Var = new gz5(x07VarJ.N(), x07VarJ.J(), x07VarJ.K(), x07VarJ.L(), x07VarJ.M(), z(x07VarJ.G(), h46Var.R().zzn() ? h46Var.R().zzt() : null, "DTSTART:([0-9TZ]*)"), z(x07VarJ.F(), h46Var.R().zzn() ? h46Var.R().zzt() : null, "DTEND:([0-9TZ]*)"));
            } else {
                gz5Var = null;
            }
            if (h46Var.Y()) {
                z37 z37VarK = h46Var.K();
                w56 w56VarF = z37VarK.F();
                xz5 xz5Var = w56VarF != null ? new xz5(w56VarF.I(), w56VarF.M(), w56VarF.L(), w56VarF.H(), w56VarF.K(), w56VarF.J(), w56VarF.N()) : null;
                String strI = z37VarK.I();
                String strJ = z37VarK.J();
                List listM = z37VarK.M();
                if (listM.isEmpty()) {
                    b06VarArr = null;
                } else {
                    b06[] b06VarArr2 = new b06[listM.size()];
                    for (int i11 = 0; i11 < listM.size(); i11++) {
                        b06VarArr2[i11] = new b06(((i66) listM.get(i11)).I() - 1, ((i66) listM.get(i11)).H());
                    }
                    b06VarArr = b06VarArr2;
                }
                List listL = z37VarK.L();
                if (listL.isEmpty()) {
                    qz5VarArr = null;
                } else {
                    qz5[] qz5VarArr2 = new qz5[listL.size()];
                    for (int i12 = 0; i12 < listL.size(); i12++) {
                        qz5VarArr2[i12] = new qz5(((sc7) listL.get(i12)).K() - 1, ((sc7) listL.get(i12)).H(), ((sc7) listL.get(i12)).J(), ((sc7) listL.get(i12)).I());
                    }
                    qz5VarArr = qz5VarArr2;
                }
                String[] strArr = (String[]) z37VarK.N().toArray(new String[0]);
                List listK = z37VarK.K();
                if (listK.isEmpty()) {
                    wy5VarArr = null;
                } else {
                    wy5[] wy5VarArr2 = new wy5[listK.size()];
                    for (int i13 = 0; i13 < listK.size(); i13++) {
                        wy5VarArr2[i13] = new wy5(((q56) listK.get(i13)).H() - 1, (String[]) ((q56) listK.get(i13)).G().toArray(new String[0]));
                    }
                    wy5VarArr = wy5VarArr2;
                }
                kz5Var = new kz5(xz5Var, strI, strJ, b06VarArr, qz5VarArr, strArr, wy5VarArr);
            } else {
                kz5Var = null;
            }
            if (h46Var.Z()) {
                s67 s67VarL = h46Var.L();
                nz5Var = new nz5(s67VarL.M(), s67VarL.O(), s67VarL.W(), s67VarL.U(), s67VarL.P(), s67VarL.J(), s67VarL.H(), s67VarL.I(), s67VarL.K(), s67VarL.V(), s67VarL.Q(), s67VarL.N(), s67VarL.L(), s67VarL.R());
            } else {
                nz5Var = null;
            }
            switch (h46Var.g0() - 1) {
                case 0:
                    i = 0;
                    break;
                case 1:
                    i = 1;
                    break;
                case 2:
                    i = 2;
                    break;
                case 3:
                    i = 4;
                    break;
                case 4:
                    i = 8;
                    break;
                case 5:
                    i2 = 16;
                    i = i2;
                    break;
                case 6:
                    i2 = 32;
                    i = i2;
                    break;
                case 7:
                    i2 = 64;
                    i = i2;
                    break;
                case 8:
                    i2 = bc.d;
                    i = i2;
                    break;
                case 9:
                    i2 = bc.e;
                    i = i2;
                    break;
                case 10:
                    i2 = 512;
                    i = i2;
                    break;
                case 11:
                    i2 = Encrypter.BUFFER_SIZE;
                    i = i2;
                    break;
                case 12:
                    i2 = 2048;
                    i = i2;
                    break;
                case 13:
                    i2 = ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD;
                    i = i2;
                    break;
                default:
                    i = i10;
                    break;
            }
            String strU = h46Var.U();
            String strZzt = h46Var.R().zzn() ? h46Var.R().zzt() : null;
            byte[] bArrZzw = h46Var.R().zzw();
            List listV2 = h46Var.V();
            if (listV2.isEmpty()) {
                pointArr = null;
            } else {
                Point[] pointArr2 = new Point[listV2.size()];
                for (int i14 = 0; i14 < listV2.size(); i14++) {
                    pointArr2[i14] = new Point(((mx5) listV2.get(i14)).F(), ((mx5) listV2.get(i14)).G());
                }
                pointArr = pointArr2;
            }
            switch (h46Var.F() - 1) {
                case 1:
                    i3 = 1;
                    continue;
                    arrayList.add(new k06(i, strU, strZzt, bArrZzw, pointArr, i3, qz5Var, b06Var, c06Var, h06Var, g06Var, uz5Var, gz5Var, kz5Var, nz5Var));
                    i5 = i10;
                    break;
                case 2:
                    i3 = 2;
                    continue;
                    arrayList.add(new k06(i, strU, strZzt, bArrZzw, pointArr, i3, qz5Var, b06Var, c06Var, h06Var, g06Var, uz5Var, gz5Var, kz5Var, nz5Var));
                    i5 = i10;
                    break;
                case 3:
                    i4 = 3;
                    break;
                case 4:
                    i3 = 4;
                    continue;
                    arrayList.add(new k06(i, strU, strZzt, bArrZzw, pointArr, i3, qz5Var, b06Var, c06Var, h06Var, g06Var, uz5Var, gz5Var, kz5Var, nz5Var));
                    i5 = i10;
                    break;
                case 5:
                    i4 = 5;
                    break;
                case 6:
                    i4 = 6;
                    break;
                case 7:
                    i4 = 7;
                    break;
                case 8:
                    i3 = 8;
                    continue;
                    arrayList.add(new k06(i, strU, strZzt, bArrZzw, pointArr, i3, qz5Var, b06Var, c06Var, h06Var, g06Var, uz5Var, gz5Var, kz5Var, nz5Var));
                    i5 = i10;
                    break;
                case 9:
                    i4 = 9;
                    break;
                case 10:
                    i4 = 10;
                    break;
                case 11:
                    i4 = 11;
                    break;
                case 12:
                    i4 = 12;
                    break;
                default:
                    i3 = 0;
                    continue;
                    arrayList.add(new k06(i, strU, strZzt, bArrZzw, pointArr, i3, qz5Var, b06Var, c06Var, h06Var, g06Var, uz5Var, gz5Var, kz5Var, nz5Var));
                    i5 = i10;
                    break;
            }
            i3 = i4;
            arrayList.add(new k06(i, strU, strZzt, bArrZzw, pointArr, i3, qz5Var, b06Var, c06Var, h06Var, g06Var, uz5Var, gz5Var, kz5Var, nz5Var));
            i5 = i10;
        }
        return arrayList;
    }

    @Override // defpackage.t26
    public final void o() {
        if (this.c != null) {
            return;
        }
        this.c = new BarhopperV3();
        zj6 zj6VarF = kn6.F();
        bb6 bb6VarF = hd6.F();
        int i = 16;
        int i2 = 0;
        for (int i3 = 0; i3 < 6; i3++) {
            s06 s06VarF = o46.F();
            s06VarF.p(i);
            s06VarF.q(i);
            for (int i4 = 0; i4 < d[i3]; i4++) {
                double[] dArr = e[i2];
                double d2 = dArr[0] * 320.0d;
                float fSqrt = (float) Math.sqrt(dArr[1]);
                float f = (float) d2;
                s06VarF.n(f / fSqrt);
                s06VarF.o(f * fSqrt);
                i2++;
            }
            i += i;
            bb6VarF.n(s06VarF);
        }
        zj6VarF.n(bb6VarF);
        try {
            InputStream inputStreamOpen = this.a.getAssets().open("mlkit_barcode_models/barcode_ssd_mobilenet_v1_dmp25_quant.tflite");
            try {
                InputStream inputStreamOpen2 = this.a.getAssets().open("mlkit_barcode_models/oned_auto_regressor_mobile.tflite");
                try {
                    InputStream inputStreamOpen3 = this.a.getAssets().open("mlkit_barcode_models/oned_feature_extractor_mobile.tflite");
                    try {
                        BarhopperV3 barhopperV3 = (BarhopperV3) ew3.k(this.c);
                        zt6 zt6VarF = jn.F();
                        zj6VarF.o(r86.zzs(inputStreamOpen));
                        zt6VarF.n(zj6VarF);
                        mw5 mw5VarF = tw5.F();
                        mw5VarF.n(r86.zzs(inputStreamOpen2));
                        mw5VarF.o(r86.zzs(inputStreamOpen3));
                        zt6VarF.o(mw5VarF);
                        barhopperV3.a((jn) zt6VarF.j());
                        if (inputStreamOpen3 != null) {
                            inputStreamOpen3.close();
                        }
                        if (inputStreamOpen2 != null) {
                            inputStreamOpen2.close();
                        }
                        if (inputStreamOpen != null) {
                            inputStreamOpen.close();
                        }
                    } catch (Throwable th) {
                        if (inputStreamOpen3 != null) {
                            try {
                                inputStreamOpen3.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    if (inputStreamOpen2 != null) {
                        try {
                            inputStreamOpen2.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                    }
                    throw th3;
                }
            } catch (Throwable th5) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                }
                throw th5;
            }
        } catch (IOException e2) {
            wk0.a("Failed to open Barcode models", e2);
        }
    }

    @Override // defpackage.t26
    public final void p() {
        BarhopperV3 barhopperV3 = this.c;
        if (barhopperV3 != null) {
            barhopperV3.close();
            this.c = null;
        }
    }

    @Override // defpackage.t26
    public final List q(i52 i52Var, y46 y46Var, o16 o16Var) {
        RecognitionOptions recognitionOptionsY = y();
        MultiScaleDecodingOptions multiScaleDecodingOptions = new MultiScaleDecodingOptions();
        multiScaleDecodingOptions.a(o16Var.a().c());
        multiScaleDecodingOptions.b(o16Var.a().a());
        multiScaleDecodingOptions.c(o16Var.a().b());
        recognitionOptionsY.d(multiScaleDecodingOptions);
        MultiScaleDetectionOptions multiScaleDetectionOptions = new MultiScaleDetectionOptions();
        multiScaleDetectionOptions.a(o16Var.a().c());
        recognitionOptionsY.e(multiScaleDetectionOptions);
        recognitionOptionsY.g(o16Var.b());
        return B(i52Var, y46Var, recognitionOptionsY);
    }

    @Override // defpackage.t26
    public final void r(s16 s16Var) {
        o();
    }

    @Override // defpackage.t26
    public final List s(i52 i52Var, y46 y46Var) {
        return B(i52Var, y46Var, y());
    }

    public final RecognitionOptions y() {
        RecognitionOptions recognitionOptions = new RecognitionOptions();
        recognitionOptions.a(this.b.a());
        recognitionOptions.f(this.b.b());
        recognitionOptions.b(true);
        recognitionOptions.c(true);
        return recognitionOptions;
    }
}
