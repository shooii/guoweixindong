package com.amap.api.mapcore2d;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.NetworkInfo$State;
import android.os.Environment;
import android.util.Log;
import com.amap.api.maps2d.MapsInitializer;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.amap.api.maps2d.model.LatLng;
import java.io.File;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class cm {
    public static double[] a = {7453.642d, 3742.9905d, 1873.333d, 936.89026d, 468.472d, 234.239d, 117.12d, 58.56d, 29.28d, 14.64d, 7.32d, 3.66d, 1.829d, 0.915d, 0.4575d, 0.228d, 0.1144d};

    /* JADX WARN: Code duplicated, block: B:21:0x00a0  */
    public static boolean a(LatLng latLng, List<LatLng> list) {
        boolean z;
        double d = latLng.longitude;
        double d2 = latLng.latitude;
        boolean z2 = false;
        if (list.size() < 3) {
            return false;
        }
        if (!list.get(0).equals(list.get(list.size() - 1))) {
            list.add(list.get(0));
        }
        int i = 0;
        int i2 = 0;
        while (i < list.size() - 1) {
            double d3 = list.get(i).longitude;
            double d4 = list.get(i).latitude;
            i++;
            double d5 = list.get(i).longitude;
            double d6 = list.get(i).latitude;
            double d7 = d;
            double d8 = d2;
            d = d7;
            d2 = d8;
            if (b(d7, d8, d3, d4, d5, d6)) {
                return true;
            }
            if (Math.abs(d6 - d4) < 1.0E-9d) {
                z = z2;
            } else if (b(d3, d4, d, d2, 180.0d, d2)) {
                if (d4 > d6) {
                    i2++;
                }
                z = z2;
            } else if (b(d5, d6, d, d2, 180.0d, d2)) {
                if (d6 > d4) {
                    i2++;
                }
                z = z2;
            } else {
                z = z2;
                boolean zA = a(d3, d4, d5, d6, d, d2, 180.0d, d2);
                d = d;
                d2 = d2;
                if (zA) {
                    i2++;
                }
            }
            z2 = z;
        }
        boolean z3 = z2;
        if (i2 % 2 != 0) {
            return true;
        }
        return z3;
    }

    public static String b(Context context) {
        if (!Environment.getExternalStorageState().equals("mounted")) {
            return context.getFilesDir().getPath();
        }
        String str = MapsInitializer.sdcardDir;
        if (str == null || str.equals("")) {
            File file = new File(Environment.getExternalStorageDirectory(), "AMap");
            if (!file.exists()) {
                file.mkdir();
            }
            return file.toString() + "/";
        }
        File file2 = new File(MapsInitializer.sdcardDir);
        if (!file2.exists()) {
            file2.mkdirs();
        }
        File file3 = new File(file2, "Amap");
        if (!file3.exists()) {
            file3.mkdir();
        }
        return file3.toString() + "/";
    }

    public static boolean b(double d, double d2, double d3, double d4, double d5, double d6) {
        return Math.abs(a(d, d2, d3, d4, d5, d6)) < 1.0E-9d && (d - d3) * (d - d5) <= 0.0d && (d2 - d4) * (d2 - d6) <= 0.0d;
    }

    public static float b(float f) {
        int i = q.c;
        if (f > i) {
            return i;
        }
        int i2 = q.d;
        return f < ((float) i2) ? i2 : f;
    }

    public static float a(float f) {
        if (f < BitmapDescriptorFactory.HUE_RED) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        if (f > 45.0f) {
            return 45.0f;
        }
        return f;
    }

    public static boolean a(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8) {
        double d9 = d3 - d;
        double d10 = d8 - d6;
        double d11 = d4 - d2;
        double d12 = d7 - d5;
        double d13 = (d9 * d10) - (d11 * d12);
        if (d13 == 0.0d) {
            return false;
        }
        double d14 = d2 - d6;
        double d15 = d - d5;
        double d16 = ((d12 * d14) - (d10 * d15)) / d13;
        double d17 = ((d14 * d9) - (d15 * d11)) / d13;
        return d16 >= 0.0d && d16 <= 1.0d && d17 >= 0.0d && d17 <= 1.0d;
    }

    public static Bitmap a(String str) {
        try {
            if (ar.a == null) {
                InputStream resourceAsStream = BitmapDescriptorFactory.class.getResourceAsStream("/assets/" + str);
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(resourceAsStream);
                resourceAsStream.close();
                return bitmapDecodeStream;
            }
            InputStream inputStreamOpen = ar.a.getAssets().open(str);
            Bitmap bitmapDecodeStream2 = BitmapFactory.decodeStream(inputStreamOpen);
            inputStreamOpen.close();
            return bitmapDecodeStream2;
        } catch (Throwable th) {
            a(th, "Util", "fromAsset");
            return null;
        }
    }

    public static String a(String str, Object obj) {
        return str + "=" + String.valueOf(obj);
    }

    public static String a(String... strArr) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (String str : strArr) {
            sb.append(str);
            if (i != strArr.length - 1) {
                sb.append(",");
            }
            i++;
        }
        return sb.toString();
    }

    public static int a(Object[] objArr) {
        return Arrays.hashCode(objArr);
    }

    public static Bitmap a(Bitmap bitmap, float f) {
        if (bitmap == null) {
            return null;
        }
        try {
            return Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * f), (int) (bitmap.getHeight() * f), true);
        } catch (Throwable th) {
            a(th, "Util", "zoomBitmap");
            return null;
        }
    }

    public static double a(LatLng latLng, LatLng latLng2) {
        double d = latLng.longitude;
        double d2 = d * 0.01745329251994329d;
        double d3 = latLng.latitude * 0.01745329251994329d;
        double d4 = latLng2.longitude * 0.01745329251994329d;
        double d5 = latLng2.latitude * 0.01745329251994329d;
        double dSin = Math.sin(d2);
        double dSin2 = Math.sin(d3);
        double dCos = Math.cos(d2);
        double dCos2 = Math.cos(d3);
        double dSin3 = Math.sin(d4);
        double dSin4 = Math.sin(d5);
        double dCos3 = Math.cos(d4);
        double dCos4 = Math.cos(d5);
        double[] dArr = {dCos * dCos2, dCos2 * dSin, dSin2};
        double[] dArr2 = {dCos3 * dCos4, dCos4 * dSin3, dSin4};
        double d6 = dArr[0];
        double d7 = dArr2[0];
        double d8 = (d6 - d7) * (d6 - d7);
        double d9 = dArr[1];
        double d10 = dArr2[1];
        double d11 = d8 + ((d9 - d10) * (d9 - d10));
        double d12 = dArr[2];
        double d13 = dArr2[2];
        return Math.asin(Math.sqrt(d11 + ((d12 - d13) * (d12 - d13))) / 2.0d) * 1.27420015798544E7d;
    }

    public static String a(int i) {
        if (i < 1000) {
            return i + "m";
        }
        return (i / 1000) + "km";
    }

    public static w a(LatLng latLng) {
        if (latLng == null) {
            return null;
        }
        return new w((int) (latLng.latitude * 1000000.0d), (int) (latLng.longitude * 1000000.0d));
    }

    public static double a(double d, double d2, double d3, double d4, double d5, double d6) {
        return ((d3 - d) * (d6 - d2)) - ((d5 - d) * (d4 - d2));
    }

    public static synchronized boolean a(Context context) {
        if (context == null) {
            return false;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return false;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                return false;
            }
            NetworkInfo$State state = activeNetworkInfo.getState();
            if (state == null || state == NetworkInfo$State.DISCONNECTED || state == NetworkInfo$State.DISCONNECTING) {
                return false;
            }
        } catch (Throwable unused) {
        }
        return true;
    }

    public static void a(Throwable th, String str, String str2) {
        try {
            Cdo cdoE = Cdo.e();
            if (cdoE != null) {
                cdoE.b(th, str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean a(File file) throws Exception {
        if (file == null || !file.exists()) {
            return false;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return true;
        }
        for (int i = 0; i < fileArrListFiles.length; i++) {
            if (fileArrListFiles[i].isFile()) {
                if (!fileArrListFiles[i].delete()) {
                    return false;
                }
            } else {
                if (!a(fileArrListFiles[i])) {
                    return false;
                }
                fileArrListFiles[i].delete();
            }
        }
        return true;
    }

    public static da a() {
        try {
            if (q.p == null) {
                return new da$a("2dmap", "6.0.0", "AMAP_SDK_Android_2DMap_6.0.0").a(new String[]{"com.amap.api.maps2d", "com.amap.api.mapcore2d"}).a("6.0.0").a();
            }
            return q.p;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean a(int i, int i2) {
        if (i > 0 && i2 > 0) {
            return true;
        }
        Log.w("2dmap", "the map must have a size");
        return false;
    }
}
