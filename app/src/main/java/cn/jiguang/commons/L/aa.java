package cn.jiguang.commons.L;

import android.text.TextUtils;
import com.bluetrum.devicemanager.cmd.Command;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class aa {
    private static final byte[] a = {90, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 111, 105, Command.COMMAND_LE_AUDIO_BIS_SELECT, 125, 81, 78, 126, Command.COMMAND_IN_EAR_DETECT, 68, 100, 94, 84, 112, 101, 115};
    private static final byte[] c = {118, 85, 84, 75, 125, 120, 101, 89, 77, 124};
    private static final byte[] d = {116, 72, 69, 122};
    private static final byte[] e = {Command.COMMAND_DEVICE_INFO, 101, 104, 67, 84, 124, 101, 57, 115, 89, 78, Command.COMMAND_BASS_ENGINE, 123, 126};
    private static final byte[] f = {102, 124, Command.INFO_FW_CHECKSUM, 76, 112, 123, 98, Command.COMMAND_TRANSPARENCY_GAIN, Command.COMMAND_GESTURE_SPECIFIC_SCENE, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 122, 99, 119, 118, 85};

    /* JADX WARN: Code restructure failed: missing block: B:29:0x005f, code lost:
    
        if (r2 != null) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List a(String[] strArr, int i) {
        Process processA = null;
        ArrayList arrayList = i != 0 ? new ArrayList() : null;
        try {
            try {
                try {
                    processA = a(strArr);
                } catch (Throwable unused) {
                    String[] strArr2 = new String[strArr.length + 2];
                    System.arraycopy(new String[]{n.c(e), "-c"}, 0, strArr2, 0, 2);
                    System.arraycopy(strArr, 0, strArr2, 2, strArr.length);
                    processA = a(strArr2);
                }
                if (i != 0 && processA != null) {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processA.getInputStream()));
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            arrayList.add(line);
                            if (processA != null) {
                                try {
                                    processA.exitValue();
                                } catch (IllegalThreadStateException unused2) {
                                    processA.destroy();
                                }
                            }
                            return arrayList;
                        } catch (Throwable th) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                        cn.jiguang.commons.w.a.f("JCommonShellHelper", "executeCommand " + Arrays.toString(strArr) + " exception: " + e.getMessage());
                    }
                    bufferedReader.close();
                }
            } catch (Throwable th3) {
                if (processA != null) {
                    try {
                        processA.exitValue();
                    } catch (IllegalThreadStateException unused3) {
                        processA.destroy();
                    }
                }
                throw th3;
            }
        } catch (IOException e2) {
            cn.jiguang.commons.w.a.f("JCommonShellHelper", "executeCommand " + Arrays.toString(strArr) + " exception: " + e2.getMessage());
            if (processA != null) {
            }
            return arrayList;
        } catch (Throwable th4) {
            cn.jiguang.commons.w.a.f("JCommonShellHelper", "executeCommand " + Arrays.toString(strArr) + " throwable: " + th4.getMessage());
            if (processA != null) {
            }
            return arrayList;
        }
    }

    public static List a() {
        List listA = a(new String[]{n.c(f)}, 1);
        if (listA == null || listA.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < listA.size(); i++) {
            String str = (String) listA.get(i);
            if (!TextUtils.isEmpty(str) && str.startsWith("package:")) {
                String strSubstring = str.substring(8);
                if (!TextUtils.isEmpty(strSubstring)) {
                    arrayList.add(strSubstring);
                }
            }
        }
        return arrayList;
    }

    public static Process a(Object[] objArr) {
        try {
            Class<?> cls = Class.forName(n.c(a));
            Method declaredMethod = cls.getDeclaredMethod(n.c(c), null);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            Method declaredMethod2 = cls.getDeclaredMethod(n.c(d), String.class);
            declaredMethod2.setAccessible(true);
            return (Process) declaredMethod2.invoke(objInvoke, objArr);
        } catch (Throwable unused) {
            return null;
        }
    }
}
