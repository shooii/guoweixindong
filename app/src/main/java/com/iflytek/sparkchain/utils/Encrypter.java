package com.iflytek.sparkchain.utils;

import com.iflytek.sparkchain.utils.log.LogUtil;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel$MapMode;
import java.security.MessageDigest;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Encrypter {
    public static final int BUFFER_SIZE = 1024;
    public static final byte GZIP_KEY = 5;
    private static final String RSA_PUBLIC_KEY = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCt8H0BF3SquJmk6xIo2bTldgvtazLIeSbR4cle\np7zeUAtI/mC7UgFl8xXFCTemVambyQFnM5GsZOI1BpAMJO7N/YHRX7hvCZG6D0rEXQEdKXhKFIBQ\nmOYRYZP042vWRcKZ6iQLdLYmyg6tIzjYVfH0f6YX8OLIU7fy0TA/c88rzwIDAQAB";
    private static final int SDK_VERSION_KITKAT = 19;

    public static synchronized String MD5(String str) {
        StringBuffer stringBuffer;
        try {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                char[] charArray = str.toCharArray();
                byte[] bArr = new byte[charArray.length];
                for (int i = 0; i < charArray.length; i++) {
                    bArr[i] = (byte) charArray[i];
                }
                byte[] bArrDigest = messageDigest.digest(bArr);
                stringBuffer = new StringBuffer();
                for (byte b : bArrDigest) {
                    int i2 = b & 255;
                    if (i2 < 16) {
                        stringBuffer.append("0");
                    }
                    stringBuffer.append(Integer.toHexString(i2));
                }
            } catch (Exception e) {
                LogUtil.e(e);
                return "";
            }
        } catch (Throwable th) {
            throw th;
        }
        return stringBuffer.toString();
    }

    public static int byteArrayToInt(byte[] bArr) {
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            i += (bArr[i2] & 255) << ((3 - i2) * 8);
        }
        return i;
    }

    public static synchronized String cut16MD5(String str) {
        try {
            LogUtil.d("cut16MD5 start:" + str);
            String strMD5 = MD5(str);
            LogUtil.d("cut16MD5 start:" + strMD5);
            StringBuffer stringBuffer = new StringBuffer();
            if (strMD5 != null && strMD5.length() != 0) {
                LogUtil.d("cut16MD5 md5 size is:" + strMD5.length());
                for (int i = 0; i < strMD5.length(); i++) {
                    if (i % 2 == 0) {
                        LogUtil.d("cut16MD5 result i:" + strMD5.charAt(i));
                        stringBuffer.append(strMD5.charAt(i));
                    }
                    LogUtil.d("cut16MD5 result i = :" + i);
                }
                LogUtil.d("cut16MD5 result:" + ((Object) stringBuffer));
                return stringBuffer.toString();
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static byte[] encrypt(byte[] bArr) {
        try {
            byte[] encoded = AESUtil.generateKey().getEncoded();
            byte[] bArrEncrypt = bArr != null ? AESUtil.encrypt(zip(bArr), encoded) : null;
            byte[] bArrEncryptByPublicKey = RSAUtil.encryptByPublicKey(encoded, RSAUtil.loadPublicKey(RSA_PUBLIC_KEY));
            if (bArrEncryptByPublicKey != null && bArrEncrypt != null) {
                int length = bArrEncryptByPublicKey.length;
                int length2 = bArrEncrypt.length;
                byte[] bArr2 = new byte[length + length2 + 10];
                bArr2[0] = 1;
                System.arraycopy(intToByteArray(length), 0, bArr2, 1, 4);
                System.arraycopy(bArrEncryptByPublicKey, 0, bArr2, 5, length);
                bArr2[length + 5] = 3;
                System.arraycopy(intToByteArray(length2), 0, bArr2, length + 6, 4);
                System.arraycopy(bArrEncrypt, 0, bArr2, length + 10, length2);
                return bArr2;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x005c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:? A[SYNTHETIC] */
    public static String getFileMd5(File file) throws Throwable {
        Throwable th;
        Exception exc;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            if (!file.exists()) {
                return null;
            }
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    MappedByteBuffer map = fileInputStream.getChannel().map(FileChannel$MapMode.READ_ONLY, 0L, file.length());
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    messageDigest.update(map);
                    String string = new BigInteger(1, messageDigest.digest()).toString(16);
                    fileInputStream.close();
                    return string;
                } catch (Exception e) {
                    exc = e;
                    try {
                        exc.printStackTrace();
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream2 = fileInputStream;
                        fileInputStream = fileInputStream2;
                        if (fileInputStream == null) {
                            throw th;
                        }
                        try {
                            fileInputStream.close();
                            throw th;
                        } catch (IOException e2) {
                            e2.printStackTrace();
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (fileInputStream == null) {
                        throw th;
                    }
                    fileInputStream.close();
                    throw th;
                }
            } catch (Exception e3) {
                exc = e3;
                fileInputStream = null;
            } catch (Throwable th4) {
                th = th4;
                fileInputStream = fileInputStream2;
                if (fileInputStream == null) {
                    throw th;
                }
                fileInputStream.close();
                throw th;
            }
        } catch (IOException e4) {
            e4.printStackTrace();
        }
    }

    public static byte[] intToByteArray(int i) {
        return new byte[]{(byte) ((i >> 24) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 8) & 255), (byte) (i & 255)};
    }

    public static byte[] lightcode(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        for (int i = 0; i < bArr.length; i++) {
            bArr[i] = (byte) (bArr[i] ^ 5);
        }
        return bArr;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x003b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private static byte[] zip(byte[] bArr) throws Throwable {
        GZIPOutputStream gZIPOutputStream;
        byte[] byteArray = null;
        byteArray = null;
        byteArray = null;
        GZIPOutputStream gZIPOutputStream2 = null;
        if (bArr == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream.write(bArr);
                    gZIPOutputStream.finish();
                    byteArray = byteArrayOutputStream.toByteArray();
                    gZIPOutputStream.close();
                } catch (IOException e) {
                    e = e;
                    try {
                        e.printStackTrace();
                        if (gZIPOutputStream != null) {
                            gZIPOutputStream.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        gZIPOutputStream2 = gZIPOutputStream;
                        gZIPOutputStream = gZIPOutputStream2;
                        if (gZIPOutputStream != null) {
                            try {
                                gZIPOutputStream.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                                throw th;
                            }
                        }
                        byteArrayOutputStream.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (gZIPOutputStream != null) {
                        gZIPOutputStream.close();
                    }
                    byteArrayOutputStream.close();
                    throw th;
                }
            } catch (IOException e3) {
                e3.printStackTrace();
            }
        } catch (IOException e4) {
            e = e4;
            gZIPOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            gZIPOutputStream = gZIPOutputStream2;
            if (gZIPOutputStream != null) {
                gZIPOutputStream.close();
            }
            byteArrayOutputStream.close();
            throw th;
        }
        byteArrayOutputStream.close();
        return byteArray;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.zip.GZIPInputStream] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.io.ByteArrayOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public static byte[] zip5xDecode(byte[] bArr) throws Throwable {
        IOException iOException;
        byte[] bArr2;
        Throwable th;
        ?? r3;
        ?? r9;
        ?? r10;
        byte[] byteArray = null;
        byteArray = null;
        GZIPInputStream gZIPInputStream = null;
        if (bArr == null) {
            return null;
        }
        for (int i = 0; i < bArr.length; i++) {
            bArr[i] = (byte) (bArr[i] ^ 5);
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        ?? byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                GZIPInputStream gZIPInputStream2 = new GZIPInputStream(byteArrayInputStream);
                try {
                    byte[] bArr3 = new byte[BUFFER_SIZE];
                    while (true) {
                        int i2 = gZIPInputStream2.read(bArr3, 0, BUFFER_SIZE);
                        if (i2 == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr3, 0, i2);
                    }
                    byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.flush();
                    try {
                        gZIPInputStream2.close();
                        byteArrayInputStream.close();
                        byteArrayOutputStream.close();
                        byteArrayOutputStream = byteArrayOutputStream;
                    } catch (IOException e) {
                        LogUtil.e(e);
                        byteArrayOutputStream = e;
                    }
                } catch (IOException e2) {
                    bArr2 = byteArray;
                    gZIPInputStream = gZIPInputStream2;
                    iOException = e2;
                    LogUtil.e(iOException);
                    if (gZIPInputStream != null) {
                        try {
                            gZIPInputStream.close();
                        } catch (IOException e3) {
                            LogUtil.e(e3);
                            r10 = e3;
                            byteArray = bArr2;
                            byteArrayOutputStream = r10;
                            return byteArray;
                        }
                    }
                    byteArrayInputStream.close();
                    byteArrayOutputStream.close();
                    r10 = byteArrayOutputStream;
                    byteArray = bArr2;
                    byteArrayOutputStream = r10;
                } catch (Throwable th2) {
                    th = th2;
                    r3 = gZIPInputStream2;
                    r9 = byteArrayOutputStream;
                    if (r3 != 0) {
                        try {
                            r3.close();
                        } catch (IOException e4) {
                            LogUtil.e(e4);
                            throw th;
                        }
                    }
                    byteArrayInputStream.close();
                    r9.close();
                    throw th;
                }
            } catch (Throwable th3) {
                byte[] bArr4 = byteArray;
                th = th3;
                r3 = bArr4;
                r9 = byteArrayOutputStream;
            }
        } catch (IOException e5) {
            iOException = e5;
            bArr2 = null;
        }
        return byteArray;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.OutputStream, java.util.zip.GZIPOutputStream] */
    public static byte[] zip5xEncode(byte[] bArr) throws Throwable {
        byte[] bArr2;
        ?? gZIPOutputStream;
        byte[] byteArray = null;
        byteArray = null;
        ?? r0 = 0;
        if (bArr == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream.write(bArr);
                    gZIPOutputStream.finish();
                    byteArray = byteArrayOutputStream.toByteArray();
                    for (int i = 0; i < byteArray.length; i++) {
                        byteArray[i] = (byte) (byteArray[i] ^ 5);
                    }
                    try {
                        gZIPOutputStream.close();
                        byteArrayOutputStream.close();
                    } catch (IOException e) {
                        LogUtil.e(e);
                    }
                } catch (IOException e2) {
                    e = e2;
                    bArr2 = byteArray;
                    r0 = gZIPOutputStream;
                    LogUtil.e(e);
                    if (r0 != 0) {
                        try {
                            r0.close();
                        } catch (IOException e3) {
                            LogUtil.e(e3);
                            byteArray = bArr2;
                            return byteArray;
                        }
                    }
                    byteArrayOutputStream.close();
                    byteArray = bArr2;
                } catch (Throwable th) {
                    th = th;
                    if (gZIPOutputStream != 0) {
                        try {
                            gZIPOutputStream.close();
                        } catch (IOException e4) {
                            LogUtil.e(e4);
                            throw th;
                        }
                    }
                    byteArrayOutputStream.close();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                gZIPOutputStream = byteArray;
            }
        } catch (IOException e5) {
            e = e5;
            bArr2 = null;
        }
        return byteArray;
    }
}
