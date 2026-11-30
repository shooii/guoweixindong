package cn.jiguang.commons.L;

import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import cn.jiguang.commons.p000a.d$a;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.iflytek.sparkchain.utils.DataUtil;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.file.Files;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class m {
    private static volatile String a;
    private static final Object c = new Object();

    public static boolean a(File file, String str) {
        if (TextUtils.isEmpty(str)) {
            return c(file);
        }
        a(file);
        File file2 = new File(file.getParent(), file.getName() + ".tmp." + Thread.currentThread().getId() + "." + System.currentTimeMillis());
        try {
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2));
                try {
                    a(bufferedOutputStream, e(str));
                    bufferedOutputStream.flush();
                    boolean zRenameTo = file2.renameTo(file);
                    if (!zRenameTo) {
                        cn.jiguang.commons.w.a.a("FileUtils", "rename failed, trying safe copy: " + file2.getAbsolutePath() + " -> " + file.getAbsolutePath());
                        zRenameTo = a(file2, file);
                    }
                    bufferedOutputStream.close();
                    if (file2.exists() && !file2.delete()) {
                        cn.jiguang.commons.w.a.a("FileUtils", "failed to delete temp file: " + file2.getAbsolutePath());
                    }
                    return zRenameTo;
                } catch (Throwable th) {
                    try {
                        bufferedOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                cn.jiguang.commons.w.a.f("FileUtils", "save failed: " + file.getAbsolutePath() + ", error: " + e.getMessage());
                if (!file2.exists() || file2.delete()) {
                    return false;
                }
                cn.jiguang.commons.w.a.a("FileUtils", "failed to delete temp file: " + file2.getAbsolutePath());
                return false;
            }
        } catch (Throwable th3) {
            if (file2.exists() && !file2.delete()) {
                cn.jiguang.commons.w.a.a("FileUtils", "failed to delete temp file: " + file2.getAbsolutePath());
            }
            throw th3;
        }
    }

    private static String c(RandomAccessFile randomAccessFile) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int iMin = (int) Math.min(Math.max(PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM, randomAccessFile.length() / 4), PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH);
        byte[] bArr = new byte[iMin];
        while (true) {
            int i = randomAccessFile.read(bArr, 0, iMin);
            if (i == -1) {
                return c(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    private static File d(File file) {
        if (file == null) {
            return null;
        }
        try {
            File parentFile = file.getParentFile();
            if (parentFile == null) {
                return null;
            }
            return "0".equals(parentFile.getName()) ? parentFile : d(parentFile);
        } catch (Exception unused) {
            return null;
        }
    }

    private static boolean e(File file) {
        if (file != null && file.exists()) {
            try {
                return Files.isSymbolicLink(file.toPath());
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public static File f(String str) {
        File filesDir = h.a().getFilesDir();
        if (filesDir != null) {
            return new File(filesDir, str);
        }
        return null;
    }

    public static String g(File file) {
        String strA;
        if (!f(file)) {
            return null;
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            try {
                long length = randomAccessFile.length();
                if (length == 0) {
                    strA = "";
                } else {
                    strA = length > 655360 ? a(randomAccessFile) : c(randomAccessFile);
                }
                randomAccessFile.close();
                return strA;
            } catch (Throwable th) {
                try {
                    randomAccessFile.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            cn.jiguang.commons.w.a.f("FileUtils", "Read failed: " + e.getMessage());
            return null;
        }
    }

    public static String h(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        char[] charArray = str.toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            charArray[i] = (char) (charArray[i] ^ 2000);
        }
        return new String(charArray);
    }

    public static JSONObject i(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            String strJ = j(str);
            if (TextUtils.isEmpty(strJ)) {
                return null;
            }
            return new JSONObject(strJ.trim());
        } catch (Exception e) {
            cn.jiguang.commons.w.a.a("FileUtils", "Cannot build " + str + " into JSONObject, give up read: " + e.getMessage());
            return null;
        }
    }

    public static String j(String str) {
        return g(f(str));
    }

    private static boolean f(File file) {
        return (file == null || !file.exists() || file.isDirectory()) ? false : true;
    }

    private static String e(String str) {
        return h(str);
    }

    public static String d() {
        File externalFilesDir;
        File fileD;
        try {
            Context contextA = h.a();
            return (contextA == null || (externalFilesDir = contextA.getExternalFilesDir(null)) == null || (fileD = d(externalFilesDir)) == null) ? "/storage/emulated/0" : fileD.getAbsolutePath();
        } catch (Exception unused) {
            return "/storage/emulated/0";
        }
    }

    public static void d(String str) {
        c(f(str));
    }

    public static String c() {
        try {
            String strD = d();
            if (TextUtils.isEmpty(strD)) {
                return "";
            }
            StringBuilder sb = new StringBuilder();
            sb.append(strD);
            String str = File.separator;
            sb.append(str);
            sb.append("Android");
            sb.append(str);
            sb.append(JThirdPlatFormInterface.KEY_DATA);
            return sb.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    private static String c(String str) {
        return h(str);
    }

    public static boolean c(File file) {
        File[] fileArrListFiles;
        if (file == null || !file.exists()) {
            return false;
        }
        if (file.isDirectory() && !e(file) && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (!c(file2)) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    public static boolean c(String str, String str2) {
        return a(f(str), str2);
    }

    public static boolean g(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(str);
        return file.exists() && file.length() > 0;
    }

    public static String a(int i) {
        return d$a.a + (i + 4567) + ".cache";
    }

    private static String a(RandomAccessFile randomAccessFile) throws IOException {
        StringBuilder sb = new StringBuilder();
        byte[] bArr = new byte[4096];
        while (true) {
            int i = randomAccessFile.read(bArr);
            if (i == -1) {
                return c(sb.toString());
            }
            sb.append(new String(bArr, 0, i, "UTF-8"));
        }
    }

    public static String a(String str) {
        if (!g(str)) {
            return null;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            try {
                byte[] bArr = new byte[8192];
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                while (true) {
                    int i = fileInputStream.read(bArr);
                    if (i == -1) {
                        String strD = k.d(byteArrayOutputStream.toByteArray());
                        fileInputStream.close();
                        return strD;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                    return null;
                }
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
            return null;
        }
    }

    private static void a(BufferedOutputStream bufferedOutputStream, String str) throws IOException {
        int i = 0;
        while (i < str.length()) {
            int length = str.length();
            int i2 = DataUtil.SIZE_64K + i;
            bufferedOutputStream.write(str.substring(i, Math.min(length, i2)).getBytes("UTF-8"));
            bufferedOutputStream.flush();
            i = i2;
        }
    }

    public static void a(File file) {
        if (file == null || file.exists()) {
            return;
        }
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists()) {
            parentFile.mkdirs();
        }
        try {
            file.createNewFile();
        } catch (IOException unused) {
        }
    }

    public static void a(String str, String str2) {
        try {
            File fileF = f(str);
            if (fileF.exists()) {
                File fileF2 = f(str2);
                a(fileF2);
                FileInputStream fileInputStream = new FileInputStream(fileF);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(fileF2);
                    try {
                        byte[] bArr = new byte[4096];
                        while (true) {
                            int i = fileInputStream.read(bArr);
                            if (i == -1) {
                                fileOutputStream.close();
                                fileInputStream.close();
                                return;
                            }
                            fileOutputStream.write(bArr, 0, i);
                            try {
                                fileInputStream.close();
                            } catch (Throwable th) {
                                th.addSuppressed(th);
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    fileInputStream.close();
                    throw th4;
                }
            }
        } catch (IOException | Exception unused) {
        }
    }

    private static boolean a(File file, File file2) {
        try {
            if (!file.exists()) {
                cn.jiguang.commons.w.a.f("FileUtils", "copy failed: source file not exists: " + file.getAbsolutePath());
                return false;
            }
            File parentFile = file2.getParentFile();
            if (parentFile == null || parentFile.exists() || parentFile.mkdirs()) {
                FileChannel channel = new FileInputStream(file).getChannel();
                try {
                    FileChannel channel2 = new FileOutputStream(file2).getChannel();
                    try {
                        channel.transferTo(0L, channel.size(), channel2);
                        if (channel2 != null) {
                            channel2.close();
                        }
                        channel.close();
                        return true;
                    } catch (Throwable th) {
                        if (channel2 == null) {
                            throw th;
                        }
                        try {
                            channel2.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                        cn.jiguang.commons.w.a.f("FileUtils", "copy failed: " + file.getAbsolutePath() + " -> " + file2.getAbsolutePath() + ", error: " + e.getMessage());
                        return false;
                    }
                } catch (Throwable th3) {
                    if (channel == null) {
                        throw th3;
                    }
                    try {
                        channel.close();
                        throw th3;
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                        throw th3;
                    }
                }
            }
            cn.jiguang.commons.w.a.f("FileUtils", "copy failed: cannot create dest directory: " + parentFile.getAbsolutePath());
            return false;
        } catch (IOException e) {
            cn.jiguang.commons.w.a.f("FileUtils", "copy failed: " + file.getAbsolutePath() + " -> " + file2.getAbsolutePath() + ", error: " + e.getMessage());
            return false;
        }
    }

    public static String a() {
        String str;
        if (a != null) {
            return a;
        }
        synchronized (c) {
            try {
                if (a == null) {
                    a = c();
                }
                str = a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public static boolean a(File file, byte[] bArr) {
        if (file != null && bArr != null) {
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                return false;
            }
            File file2 = new File(file.getParent(), file.getName() + ".tmp");
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    fileOutputStream.write(bArr);
                    fileOutputStream.flush();
                    fileOutputStream.getFD().sync();
                    fileOutputStream.close();
                    boolean zRenameTo = file2.renameTo(file);
                    if (file2.exists()) {
                        file2.delete();
                    }
                    return zRenameTo;
                } catch (Throwable th) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Exception unused) {
                if (file2.exists()) {
                    file2.delete();
                }
            } catch (Throwable th3) {
                if (file2.exists()) {
                    file2.delete();
                }
                throw th3;
            }
        }
        return false;
    }

    public static boolean a(String str, String str2, String str3) {
        boolean zA;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            synchronized (str) {
                try {
                    File file = new File(h.a().getFilesDir(), str2);
                    if (!file.exists()) {
                        file.mkdir();
                    }
                    File file2 = new File(file, str);
                    if (!file2.exists()) {
                        file2.createNewFile();
                    }
                    zA = a(file2, str3);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return zA;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean a(String str, JSONObject jSONObject) {
        return c(str, jSONObject != null ? jSONObject.toString() : null);
    }
}
