package cn.jiguang.u;

import android.content.Context;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.security.MessageDigest;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c {
    private static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static String a(String str) {
        String str2;
        String strA = "";
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            try {
                File file = new File(str);
                if (file.exists()) {
                    str2 = str + "---- f exists = true, length = " + file.length();
                } else {
                    str2 = str + "---- f exists = false";
                }
                cn.jiguang.t.b.b("FU", str2);
                MessageDigest messageDigest = MessageDigest.getInstance(i.c);
                byte[] bArr = new byte[8192];
                while (true) {
                    int i = fileInputStream.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    messageDigest.update(bArr, 0, i);
                    cn.jiguang.t.b.b("FU", str + "---- MD5 = " + strA);
                    return strA;
                }
                strA = a(messageDigest.digest());
                fileInputStream.close();
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception unused) {
        }
        cn.jiguang.t.b.b("FU", str + "---- MD5 = " + strA);
        return strA;
    }

    public static String a(Context context, String str) {
        if (context == null) {
            return null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(context.getFilesDir());
            String str2 = File.separator;
            sb.append(str2);
            sb.append("p_an");
            sb.append(str2);
            sb.append(str);
            return a(new File(sb.toString()));
        } catch (Throwable th) {
            cn.jiguang.t.b.g("FU", "[readFromFileDir] error:" + th.getMessage());
            return null;
        }
    }

    public static String a(File file) {
        if (!file.exists()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        bufferedReader.close();
                        return sb.toString().trim();
                    }
                    sb.append(line);
                    sb.append(System.lineSeparator());
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
                cn.jiguang.t.b.g("FU", "[readFile] error: " + e.getMessage());
                return null;
            }
        } catch (IOException e) {
            cn.jiguang.t.b.g("FU", "[readFile] error: " + e.getMessage());
            return null;
        }
    }

    public static String a(Context context) {
        return context.getFilesDir() + File.separator + "p_an";
    }

    public static String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            char[] cArr = a;
            sb.append(cArr[(bArr[i] & 240) >>> 4]);
            sb.append(cArr[bArr[i] & 15]);
        }
        return sb.toString();
    }

    public static void a(Context context, String str, String str2) {
        if (context == null) {
            return;
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(context.getFilesDir());
            String str3 = File.separator;
            sb.append(str3);
            sb.append("p_an");
            sb.append(str3);
            sb.append(str);
            a(new File(sb.toString()), str2);
        } catch (Throwable th) {
            cn.jiguang.t.b.g("FU", "saveToFileDir error:" + th.getMessage());
        }
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static void a(File file, String str) {
        BufferedWriter bufferedWriter = null;
        try {
            if (file.exists() && TextUtils.isEmpty(str)) {
                file.delete();
                a((Closeable) null);
                return;
            }
            File parentFile = file.getParentFile();
            if (!parentFile.exists()) {
                parentFile.mkdirs();
            }
            if (!file.exists()) {
                file.createNewFile();
            }
            BufferedWriter bufferedWriter2 = new BufferedWriter(new FileWriter(file));
            try {
                bufferedWriter2.write(str);
                bufferedWriter2.flush();
                a(bufferedWriter2);
            } catch (Throwable th) {
                th = th;
                bufferedWriter = bufferedWriter2;
                try {
                    cn.jiguang.t.b.g("FU", "[saveToFile] error:" + th.getMessage());
                } finally {
                    a(bufferedWriter);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
