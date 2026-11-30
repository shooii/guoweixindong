package defpackage;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.bluetrum.devicemanager.cmd.Request;
import com.microsoft.cognitiveservices.speech.audio.PushAudioInputStream;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import net.bitdynamic.bitdynamicapp.MyApplication;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class us {
    public static kt a = null;
    public static kr b = null;
    public static boolean c = false;
    public static boolean d = false;
    public static String e = null;
    public static BluetoothDevice f = null;
    public static ug2 g = null;
    public static b04 h = null;
    public static b04 i = null;
    public static b04 j = null;
    public static PushAudioInputStream k = null;
    public static PushAudioInputStream l = null;
    public static int m = 0;
    public static FileOutputStream n = null;
    public static int o = 1;
    public static int p = 20;

    public static /* synthetic */ void a(Handler handler) {
        if (m == 3) {
            m(new us$b((byte) 60, (byte) 0));
            handler.postDelayed(new ss(), 2000L);
        }
    }

    public static /* synthetic */ void b(String str) {
        if (a == null) {
            a = new kt(MyApplication.c);
        }
        BluetoothDevice remoteDevice = BluetoothAdapter.getDefaultAdapter().getRemoteDevice(str);
        remoteDevice.getType();
        a.x(remoteDevice);
    }

    public static /* synthetic */ void c() {
        if (m == 3) {
            m(new us$c((byte) 60, (byte) 0));
        }
    }

    public static /* synthetic */ void d(String str, String str2) {
        try {
            if (a == null) {
                a = new kt(MyApplication.c);
            }
            a.y(str2, BluetoothAdapter.getDefaultAdapter().getRemoteDevice(str));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void e(BluetoothDevice bluetoothDevice) {
        kr krVar = b;
        if (krVar == null) {
            return;
        }
        krVar.l(bluetoothDevice);
    }

    public static void f(String str) {
        new Thread(new rs(str)).start();
    }

    public static void g(String str, String str2) {
        new Thread(new ts(str2, str)).start();
    }

    public static void h() {
        if (a == null) {
            a = new kt(MyApplication.c);
        }
        if (b == null) {
            b = new kr();
        }
    }

    public static boolean i(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return false;
        }
        bluetoothDevice.getType();
        BluetoothClass bluetoothClass = bluetoothDevice.getBluetoothClass();
        if (bluetoothClass != null) {
            int deviceClass = bluetoothClass.getDeviceClass();
            int majorDeviceClass = bluetoothClass.getMajorDeviceClass();
            if (majorDeviceClass != 2304 && majorDeviceClass != 512 && majorDeviceClass != 256 && majorDeviceClass != 1792 && deviceClass != 256 && deviceClass != 260 && deviceClass != 264 && deviceClass != 268 && deviceClass != 272 && deviceClass != 276 && deviceClass != 280 && deviceClass != 512 && deviceClass != 516 && deviceClass != 520 && deviceClass != 524 && deviceClass != 528 && deviceClass != 532) {
                return true;
            }
        }
        return false;
    }

    public static void j() {
        kt ktVar = a;
        if (ktVar == null) {
            ktVar = new kt(MyApplication.c);
            a = ktVar;
        }
        ktVar.O();
    }

    public static void k(String str) {
        kr krVar = b;
        if (krVar == null) {
            return;
        }
        krVar.r(str);
    }

    public static void l(int i2) {
        try {
            m(new us$a((byte) 60, (byte) i2));
            if (i2 != 1) {
                Handler handler = new Handler(Looper.getMainLooper());
                m = 3;
                handler.postDelayed(new qs(handler), 2000L);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void m(Request request) {
        kt ktVar;
        kr krVar;
        if (f != null && (krVar = b) != null) {
            krVar.s(request);
        }
        if (f != null || (ktVar = a) == null) {
            return;
        }
        ktVar.S(request);
    }

    public static void n(String str) {
        o(str, 0);
    }

    public static void o(String str, int i2) {
        try {
            if (fy1.H && b != null && f != null) {
                byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
                ArrayList arrayList = new ArrayList();
                int i3 = 0;
                while (i3 < bytes.length) {
                    int iMin = Math.min(bytes.length - i3, p);
                    byte[] bArr = new byte[iMin];
                    System.arraycopy(bytes, i3, bArr, 0, iMin);
                    i3 += iMin;
                    arrayList.add(bArr);
                }
                int i4 = 0;
                while (i4 < arrayList.size()) {
                    byte[] bArr2 = (byte[]) arrayList.get(i4);
                    byte[] bArr3 = new byte[bArr2.length + 5];
                    bArr3[0] = 20;
                    int i5 = o;
                    o = i5 + 1;
                    bArr3[1] = (byte) i5;
                    bArr3[2] = (byte) i2;
                    bArr3[3] = (byte) arrayList.size();
                    i4++;
                    bArr3[4] = (byte) i4;
                    System.arraycopy(bArr2, 0, bArr3, 5, bArr2.length);
                    b.t(bArr3);
                    SystemClock.sleep(50L);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void p(byte[] bArr) {
        b.x(bArr);
    }
}
