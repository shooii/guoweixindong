package cn.jiguang.commons.F;

import android.text.TextUtils;
import cn.jiguang.commons.C.a$g;
import cn.jiguang.commons.L.aa;
import cn.jiguang.commons.L.n;
import cn.jiguang.commons.p001c.f;
import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.utils.BluetoothUtils;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class c {
    private static final Runnable a = new c$a();
    private static final Object[] c = new Object[2];
    private static final byte[] d = {102, 120, 94, 71, 57, Command.COMMAND_WORK_MODE, 117, Command.COMMAND_TRANSPARENCY_GAIN, 1, 0, Command.COMMAND_VOICE_RECOGNITION, 127, Command.COMMAND_BASS_ENGINE, 32, Command.INFO_FW_CHECKSUM};
    private static final byte[] e = {83, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 109, Command.COMMAND_NOTIFY, 57, 97, 66, 79, 122, Command.COMMAND_DEVICE_INFO, 120, 116, 68, 15, 120, 122, 102};
    private static final byte[] f = {120, Command.COMMAND_GESTURE_SPECIFIC_SCENE, 0, Command.COMMAND_VOICE_RECOGNITION, Command.COMMAND_RECORD_STATE, Command.COMMAND_BASS_ENGINE, 127, 85, 73, 126, 96, Command.COMMAND_BASS_ENGINE, 98, 88, 79, 110};
    private static final byte[] g;
    private static final byte[] h;
    private static final Set i;

    static {
        byte[] bArr = new byte[30];
        g = bArr;
        Arrays.fill(bArr, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT);
        h = c();
        i = new HashSet(Arrays.asList("REACHABLE", "STALE", "DELAY", "PROBE", "INCOMPLETE", "FAILED", "PERMANENT", "NOARP", "NONE"));
    }

    public static void a(int i2) {
        int i3 = i2 & (-256);
        try {
            DatagramSocket datagramSocket = new DatagramSocket();
            try {
                datagramSocket.setSoTimeout(1000);
                for (int i4 = 0; i4 < 256; i4++) {
                    if (i4 != (i2 & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA)) {
                        InetAddress byAddress = InetAddress.getByAddress(new byte[]{(byte) (i3 >>> 24), (byte) (i3 >>> 16), (byte) (i3 >>> 8), (byte) i4});
                        byte[] bArr = h;
                        try {
                            datagramSocket.send(new DatagramPacket(bArr, bArr.length, byAddress, 137));
                        } catch (IOException unused) {
                        }
                    }
                }
                datagramSocket.close();
            } catch (Throwable th) {
                try {
                    datagramSocket.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused2) {
        }
    }

    private static f c(String str) {
        int i2;
        String[] strArrSplit = str.trim().split("\\s+");
        if (strArrSplit.length < 4) {
            return null;
        }
        f fVar = new f();
        fVar.e = "UNKNOWN";
        fVar.a = strArrSplit[0];
        String str2 = strArrSplit[strArrSplit.length - 1];
        int i3 = 1;
        while (i3 < strArrSplit.length) {
            String str3 = strArrSplit[i3];
            if (!"dev".equals(str3) || (i2 = i3 + 1) >= strArrSplit.length) {
                if (!"lladdr".equals(str3) || (i2 = i3 + 1) >= strArrSplit.length) {
                    String upperCase = str3.toUpperCase(Locale.US);
                    if (i.contains(upperCase)) {
                        fVar.e = upperCase;
                    }
                } else {
                    fVar.c = strArrSplit[i2].toUpperCase(Locale.US);
                }
                i3++;
            } else {
                fVar.d = strArrSplit[i2];
            }
            i3 = i2;
            i3++;
        }
        if ("UNKNOWN".equals(fVar.e)) {
            String upperCase2 = str2.toUpperCase(Locale.US);
            if (i.contains(upperCase2)) {
                fVar.e = upperCase2;
            }
        }
        return fVar;
    }

    private static void d() {
        String str;
        byte[] bArr;
        Object[] objArr = c;
        synchronized (objArr) {
            str = (String) objArr[0];
            bArr = (byte[]) objArr[1];
        }
        try {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, 3);
            for (int i2 = 0; i2 <= 255; i2++) {
                if (i2 != (255 & bArr[3])) {
                    byte[] bArrCopyOf2 = Arrays.copyOf(bArrCopyOf, 4);
                    bArrCopyOf2[3] = (byte) i2;
                    String strA = a(bArrCopyOf2);
                    if (!strA.equals(str)) {
                        aa.a(new String[]{n.c(d) + strA}, 0);
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    public static List e() {
        int i2;
        cn.jiguang.commons.A.a aVarF;
        cn.jiguang.commons.w.a.a("JArpUtils", "getArpFromCat called");
        try {
            List listA = aa.a(new String[]{n.c(e)}, 1);
            StringBuilder sb = new StringBuilder("arp cat lines: ");
            sb.append(listA != null ? listA.size() : 0);
            cn.jiguang.commons.w.a.a("JArpUtils", sb.toString());
            if (listA != null && listA.size() > 1) {
                ArrayList arrayList = new ArrayList();
                int i3 = 0;
                for (int i4 = 1; i4 < listA.size(); i4++) {
                    String str = (String) listA.get(i4);
                    if (!TextUtils.isEmpty(str)) {
                        String[] strArrSplit = str.trim().split("\\s+");
                        if (strArrSplit.length >= 6) {
                            f fVar = new f();
                            fVar.a = strArrSplit[0];
                            fVar.f = strArrSplit[1];
                            fVar.g = strArrSplit[2];
                            fVar.c = strArrSplit[3].toUpperCase(Locale.US);
                            fVar.d = strArrSplit[5];
                            fVar.e = a(strArrSplit[2]);
                            if (a(fVar)) {
                                arrayList.add(fVar);
                                i3++;
                            }
                        }
                    }
                }
                cn.jiguang.commons.w.a.a("JArpUtils", "arp cat parsed, valid: " + i3 + "/" + (listA.size() - 1));
                if (i3 > 0) {
                    aVarF = cn.jiguang.commons.A.a.f();
                    i2 = 3031;
                } else {
                    i2 = 3032;
                    aVarF = cn.jiguang.commons.A.a.f();
                }
                aVarF.e(i2);
                return arrayList;
            }
            cn.jiguang.commons.w.a.a("JArpUtils", "arp cat no data");
            cn.jiguang.commons.A.a.f().e((Object) 3032);
            return Collections.EMPTY_LIST;
        } catch (Exception unused) {
            return Collections.EMPTY_LIST;
        }
    }

    public static List f() {
        int i2;
        cn.jiguang.commons.A.a aVarF;
        f fVarC;
        cn.jiguang.commons.w.a.a("JArpUtils", "getArpFromNeigh called");
        try {
            List<String> listA = aa.a(new String[]{n.c(f)}, 1);
            StringBuilder sb = new StringBuilder("arp neigh lines: ");
            int i3 = 0;
            sb.append(listA != null ? listA.size() : 0);
            cn.jiguang.commons.w.a.a("JArpUtils", sb.toString());
            if (listA != null && !listA.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (String str : listA) {
                    if (!TextUtils.isEmpty(str) && (fVarC = c(str)) != null && a(fVarC)) {
                        arrayList.add(fVarC);
                        i3++;
                    }
                }
                cn.jiguang.commons.w.a.a("JArpUtils", "arp neigh parsed, valid: " + i3 + "/" + listA.size());
                if (i3 > 0) {
                    aVarF = cn.jiguang.commons.A.a.f();
                    i2 = 3033;
                } else {
                    i2 = 3034;
                    aVarF = cn.jiguang.commons.A.a.f();
                }
                aVarF.e(i2);
                return arrayList;
            }
            cn.jiguang.commons.A.a.f().e((Object) 3034);
            return Collections.EMPTY_LIST;
        } catch (Exception unused) {
            return Collections.EMPTY_LIST;
        }
    }

    private static String a(byte[] bArr) {
        return (bArr == null || bArr.length != 4) ? "" : String.format("%d.%d.%d.%d", Integer.valueOf(bArr[0] & Command.INFO_MAX_PACKET_SIZE), Integer.valueOf(bArr[1] & Command.INFO_MAX_PACKET_SIZE), Integer.valueOf(bArr[2] & Command.INFO_MAX_PACKET_SIZE), Integer.valueOf(bArr[3] & Command.INFO_MAX_PACKET_SIZE));
    }

    public static /* synthetic */ void a() {
        d();
    }

    private static String a(String str) {
        if (TextUtils.isEmpty(str) || !str.startsWith("0x")) {
            return "UNKNOWN";
        }
        try {
            return (Integer.parseInt(str.substring(2), 16) & 2) != 0 ? "REACHABLE" : "STALE";
        } catch (NumberFormatException unused) {
            return "UNKNOWN";
        }
    }

    public static void a(String str, byte[] bArr) {
        if (TextUtils.isEmpty(str) || bArr == null || bArr.length != 4) {
            cn.jiguang.commons.w.a.f("JArpUtils", "ping params invalid");
            return;
        }
        Object[] objArr = c;
        synchronized (objArr) {
            objArr[0] = str;
            objArr[1] = Arrays.copyOf(bArr, 4);
        }
        cn.jiguang.commons.C.a.c().a(a, a$g.NETWORK);
    }

    private static boolean a(f fVar) {
        return (TextUtils.isEmpty(fVar.a) || TextUtils.isEmpty(fVar.c) || "00:00:00:00:00:00".equals(fVar.c) || "<incomplete>".equals(fVar.c)) ? false : true;
    }

    public static byte[] a(long j) {
        return new byte[]{(byte) (j & 255), (byte) ((j >> 8) & 255), (byte) ((j >> 16) & 255), (byte) ((j >> 24) & 255)};
    }

    private static byte[] c() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(50);
        byteBufferAllocate.putInt(2116550656);
        byteBufferAllocate.putLong(0L);
        byteBufferAllocate.put(new byte[]{32, 67, 75});
        byteBufferAllocate.put(g);
        byteBufferAllocate.put(new byte[]{0, 0, 33, 0, 1});
        return byteBufferAllocate.array();
    }
}
