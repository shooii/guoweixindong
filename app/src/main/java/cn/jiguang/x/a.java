package cn.jiguang.x;

import cn.jiguang.av.t;
import cn.jiguang.w.f;
import com.iflytek.sparkchain.utils.DataUtil;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    public static final String a;
    public static final String b;
    private static final String c;
    private static final ThreadLocal<Cipher> d;

    static {
        String str = t.d;
        a = str;
        b = t.e;
        c = str;
        d = new a$1();
    }

    private static void a(int i, String str, File file, File file2) {
        String strSubstring = str.substring(0, 16);
        f.c("CryptoUtils", "doCrypto cipherMode is " + i + ", key is " + str + ", IvParameterSpec is " + strSubstring + ", inputFile is " + file.getAbsolutePath() + ", outputFile is " + file2.getAbsolutePath());
        try {
            Charset charset = StandardCharsets.UTF_8;
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(charset), c);
            IvParameterSpec ivParameterSpec = new IvParameterSpec(strSubstring.getBytes(charset));
            Cipher cipherA = a();
            if (cipherA == null) {
                cipherA = Cipher.getInstance(b);
            }
            cipherA.init(i, secretKeySpec, ivParameterSpec);
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byte[] bArr = new byte[DataUtil.SIZE_1K];
                    while (true) {
                        int i2 = fileInputStream.read(bArr);
                        if (i2 == -1) {
                            break;
                        }
                        byte[] bArrUpdate = cipherA.update(bArr, 0, i2);
                        if (bArrUpdate != null) {
                            byteArrayOutputStream.write(bArrUpdate);
                        }
                        try {
                            fileInputStream.close();
                        } catch (Throwable th) {
                            th.addSuppressed(th);
                        }
                        throw th;
                    }
                    byte[] bArrDoFinal = cipherA.doFinal();
                    if (bArrDoFinal != null) {
                        byteArrayOutputStream.write(bArrDoFinal);
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        byteArrayOutputStream.writeTo(fileOutputStream);
                        fileOutputStream.close();
                        byteArrayOutputStream.close();
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                    throw th4;
                }
            } catch (Throwable th6) {
                fileInputStream.close();
                throw th6;
            }
        } catch (Exception e) {
            f.b("CryptoUtils", "Error encrypting/decrypting file, error message is " + e.getMessage(), e);
        }
    }

    private static Cipher a() {
        ThreadLocal<Cipher> threadLocal = d;
        Cipher cipher = threadLocal.get();
        if (cipher == null) {
            try {
                cipher = Cipher.getInstance(b);
                threadLocal.set(cipher);
                return cipher;
            } catch (Exception e) {
                f.i("CryptoUtils", "Failed to recreate Cipher: " + e.getMessage());
            }
        }
        return cipher;
    }

    public static void a(String str, File file, File file2) {
        a(1, str, file, file2);
    }
}
