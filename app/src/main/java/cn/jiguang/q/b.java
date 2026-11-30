package cn.jiguang.q;

import android.content.Context;
import android.os.Build$VERSION;
import android.text.TextUtils;
import cn.jiguang.u.g;
import cn.jiguang.u.j;
import com.bluetrum.devicemanager.cmd.Command;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import javax.crypto.Cipher;
import javax.crypto.CipherOutputStream;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    private static final String a = cn.jiguang.s.a.b(new byte[]{87, 84, 99});
    private static final String b = cn.jiguang.s.a.b(new byte[]{73, 83, 66, Command.INFO_BASS_ENGINE_VALUE, 99, 91, 75, 57, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 123, 99, 74, 61, 70, 112, 84, 68, 112, 102, 113});

    public static File a(Context context, File file, int i, int i2, String str) {
        try {
            String strD = j.d(g.a(context));
            if (TextUtils.isEmpty(strD)) {
                a(context, i, i2, "process name to md5 failed");
                return null;
            }
            String strD2 = j.d(strD + file.getName());
            if (TextUtils.isEmpty(strD2)) {
                a(context, i, i2, "process + fileName to md5 failed");
                return null;
            }
            File file2 = new File(file.getParentFile(), strD + File.separator + strD2 + ".d");
            if (file2.exists()) {
                file2.delete();
            }
            file2.getParentFile().mkdirs();
            file2.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    byte[] bArr = new byte[32];
                    if (fileInputStream.read(bArr) != 32) {
                        a(context, i, i2, "failed to read MD5 bytes");
                    } else {
                        Charset charset = StandardCharsets.UTF_8;
                        String str2 = new String(bArr, charset);
                        cn.jiguang.t.b.b("PIU", "Read MD5: ".concat(str2));
                        Cipher cipher = Cipher.getInstance(b);
                        cipher.init(2, new SecretKeySpec(str2.getBytes(charset), a), new IvParameterSpec(str.getBytes(charset)));
                        CipherOutputStream cipherOutputStream = new CipherOutputStream(fileOutputStream, cipher);
                        try {
                            byte[] bArr2 = new byte[8192];
                            while (true) {
                                int i3 = fileInputStream.read(bArr2);
                                if (i3 == -1) {
                                    break;
                                }
                                cipherOutputStream.write(bArr2, 0, i3);
                                try {
                                    fileInputStream.close();
                                } catch (Throwable th) {
                                    th.addSuppressed(th);
                                }
                                throw th;
                            }
                            cipherOutputStream.flush();
                            cipherOutputStream.close();
                            String strA = cn.jiguang.u.c.a(file2.getAbsolutePath());
                            cn.jiguang.t.b.b("PIU", "Calculated file hash: " + strA);
                            if (str2.equals(strA)) {
                                cn.jiguang.t.b.b("PIU", "Decryption successful");
                                if (Build$VERSION.SDK_INT >= 34 && context.getApplicationInfo().targetSdkVersion >= 34) {
                                    file2.setReadOnly();
                                }
                                fileInputStream.close();
                                fileOutputStream.close();
                                return file2;
                            }
                            a(context, i, i2, "file MD5 not match");
                        } catch (Throwable th2) {
                            try {
                                cipherOutputStream.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    }
                    fileInputStream.close();
                    fileOutputStream.close();
                    return null;
                } catch (Throwable th4) {
                    fileInputStream.close();
                    throw th4;
                }
            } catch (Throwable th5) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th6) {
                    th5.addSuppressed(th6);
                }
                throw th5;
            }
        } catch (Exception e) {
            cn.jiguang.t.b.e("PIU", "Decode failed: " + e.getMessage());
            a(context, i, i2, "decode failed " + e.getMessage());
            return null;
        }
    }

    public static File b(Context context, String str, int i, int i2) {
        if (context == null) {
            return null;
        }
        String strA = a(str, i + "", i2);
        File file = new File(context.getFilesDir() + File.separator + ".p", strA + "o");
        cn.jiguang.t.b.b("PIU", "getLibPath mkdirs:" + file.mkdirs());
        return file;
    }

    public static File c(Context context, String str, int i, int i2) {
        String strA = a(str, i + "", i2);
        File file = new File(context.getFilesDir() + File.separator + ".p", strA + "ox");
        cn.jiguang.t.b.b("PIU", "getOptimizedDexPath mkdirs:" + file.mkdirs());
        return file;
    }

    public static File a(Context context, String str, int i, int i2) {
        return new File(context.getFilesDir() + File.separator + ".p", a(str, i + "", i2));
    }

    private static String a(String str, String str2, int i) {
        if (TextUtils.isEmpty(str)) {
            str = str2 + i;
        }
        return "." + str;
    }

    private static void a(Context context, int i, int i2, String str) {
        cn.jiguang.t.b.g("PIU", str);
        cn.jiguang.dy.c.a().a(context, i, i2, cn.jiguang.r.a.d, 2, str);
    }

    public static boolean a(File file, cn.jiguang.r.c cVar, boolean z) {
        if (!file.exists() || !file.canRead()) {
            cn.jiguang.t.b.b("PIU", "p :" + file.getAbsolutePath() + " not.");
            return false;
        }
        if (!z) {
            return true;
        }
        if (TextUtils.isEmpty(cVar.s)) {
            cn.jiguang.t.b.g("PIU", "p M error.");
            return false;
        }
        String strA = cn.jiguang.u.c.a(file.getAbsolutePath());
        if (TextUtils.isEmpty(strA)) {
            cn.jiguang.t.b.g("PIU", "g p M f.");
            return false;
        }
        if (cVar.s.equalsIgnoreCase(strA)) {
            return true;
        }
        file.delete();
        cn.jiguang.t.b.g("PIU", "p M not m, c m: " + cVar.s + ", b f m:" + strA);
        return false;
    }
}
