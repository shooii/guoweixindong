package com.iflytek.sparkchain.utils;

import android.content.Context;
import android.os.Environment;
import android.os.MemoryFile;
import android.text.TextUtils;
import com.iflytek.sparkchain.media.record.c;
import com.iflytek.sparkchain.utils.log.LogUtil;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class FileUtil {
    private static final String CHILD_FOLDER_NAME = "res";
    private static final String FOLDER_NAME = "msc";
    private static final String FORMAT_PCM = "pcm";
    private static final String FORMAT_WAV = "wav";
    public static final String RES_SUFFIX = ".jet";
    private static String userPath = "";

    public static boolean checkFileMD5(String str, String str2) {
        if (str.equals(Encrypter.getFileMd5(new File(str2)))) {
            return true;
        }
        deleteFile(str2);
        return false;
    }

    public static String codeString(File file) {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            int i = (bufferedInputStream.read() << 8) + bufferedInputStream.read();
            if (i == 4094) {
                return "Unicode";
            }
            if (i != 61371) {
                return i != 65279 ? "GBK" : "YTF-16BE";
            }
            return "UTF-8";
        } catch (FileNotFoundException | IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void copyAssetsFile(Context context, String str, String str2) throws Throwable {
        Throwable th;
        InputStream inputStreamOpen;
        FileOutputStream fileOutputStream = null;
        try {
            inputStreamOpen = context.getAssets().open(str);
            try {
                makeDir(str2);
                FileOutputStream fileOutputStream2 = new FileOutputStream(str2, false);
                try {
                    byte[] bArr = new byte[2048];
                    while (true) {
                        int i = inputStreamOpen.read(bArr);
                        if (i <= 0) {
                            inputStreamOpen.close();
                            fileOutputStream2.close();
                            return;
                        }
                        fileOutputStream2.write(bArr, 0, i);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    if (inputStreamOpen != null) {
                        inputStreamOpen.close();
                    }
                    if (fileOutputStream == null) {
                        throw th;
                    }
                    fileOutputStream.close();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            inputStreamOpen = null;
        }
    }

    public static void deleteFile(String str) {
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
    }

    public static boolean formatPcm(String str, String str2, int i) {
        if (TextUtils.isEmpty(str) || FORMAT_PCM.equals(str)) {
            return true;
        }
        if (FORMAT_WAV.equals(str)) {
            return pcm2Wav(str2, i);
        }
        LogUtil.e("format not supported");
        return false;
    }

    public static String getResFilePath(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            str = System.currentTimeMillis() + "";
        }
        String absolutePath = ("mounted".equals(Environment.getExternalStorageState()) ? Environment.getExternalStorageDirectory() : context.getFilesDir()).getAbsolutePath();
        if (!absolutePath.endsWith("/")) {
            absolutePath = absolutePath.concat("/");
        }
        String strConcat = absolutePath.concat("msc/").concat("res/");
        File file = new File(strConcat);
        if (!file.exists()) {
            file.mkdirs();
        }
        String str2 = strConcat + str;
        return !str2.endsWith(RES_SUFFIX) ? str2.concat(RES_SUFFIX) : str2;
    }

    public static String getUserPath(Context context) {
        if (!TextUtils.isEmpty(userPath)) {
            return userPath;
        }
        String absolutePath = context.getFilesDir().getAbsolutePath();
        if (!absolutePath.endsWith("/")) {
            absolutePath = absolutePath.concat("/");
        }
        String strConcat = absolutePath.concat("msclib/");
        File file = new File(strConcat);
        if (!file.exists()) {
            file.mkdirs();
        }
        userPath = strConcat;
        return strConcat;
    }

    public static void makeDir(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file = new File(str);
        if (!str.endsWith("/")) {
            file = file.getParentFile();
        }
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    public static boolean pcm2Wav(String str, int i) {
        try {
            c cVar = new c(new File(str), i);
            cVar.c();
            cVar.a();
            return true;
        } catch (IOException e) {
            LogUtil.e(e);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0034 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    public static byte[] readFile(String str) throws Throwable {
        Throwable th;
        FileInputStream fileInputStream;
        byte[] bArr;
        IOException e;
        FileInputStream fileInputStream2 = null;
        byte[] bArr2 = null;
        fileInputStream2 = null;
        try {
            try {
                File file = new File(str);
                if (!file.exists()) {
                    return null;
                }
                fileInputStream = new FileInputStream(file);
                try {
                    bArr2 = new byte[fileInputStream.available()];
                    fileInputStream.read(bArr2);
                    try {
                        fileInputStream.close();
                        return bArr2;
                    } catch (IOException e2) {
                        e = e2;
                        LogUtil.e(e);
                        return bArr2;
                    }
                } catch (Exception e3) {
                    e = e3;
                    byte[] bArr3 = bArr2;
                    fileInputStream2 = fileInputStream;
                    bArr = bArr3;
                    LogUtil.e(e);
                    if (fileInputStream2 != null) {
                        return bArr;
                    }
                    try {
                        fileInputStream2.close();
                        return bArr;
                    } catch (IOException e4) {
                        bArr2 = bArr;
                        e = e4;
                        LogUtil.e(e);
                        return bArr2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e5) {
                            LogUtil.e(e5);
                        }
                    }
                    throw th;
                }
            } catch (Exception e6) {
                e = e6;
                bArr = null;
            }
        } catch (Throwable th3) {
            FileInputStream fileInputStream3 = fileInputStream2;
            th = th3;
            fileInputStream = fileInputStream3;
        }
        LogUtil.e(e);
        if (fileInputStream2 != null) {
            return bArr;
        }
        fileInputStream2.close();
        return bArr;
    }

    public static byte[] readFileFromAssets(Context context, String str) throws Throwable {
        byte[] bArr;
        IOException e;
        InputStream inputStream = null;
        byte[] bArr2 = null;
        inputStream = null;
        try {
            try {
                InputStream inputStreamOpen = context.getAssets().open(str);
                try {
                    bArr2 = new byte[inputStreamOpen.available()];
                    inputStreamOpen.read(bArr2);
                    try {
                        inputStreamOpen.close();
                        return bArr2;
                    } catch (IOException e2) {
                        e = e2;
                        LogUtil.e(e);
                        return bArr2;
                    }
                } catch (Exception e3) {
                    e = e3;
                    byte[] bArr3 = bArr2;
                    inputStream = inputStreamOpen;
                    bArr = bArr3;
                    LogUtil.e(e);
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e4) {
                            bArr2 = bArr;
                            e = e4;
                            LogUtil.e(e);
                            return bArr2;
                        }
                    }
                    return bArr;
                } catch (Throwable th) {
                    th = th;
                    inputStream = inputStreamOpen;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e5) {
                            LogUtil.e(e5);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e6) {
            e = e6;
            bArr = null;
        }
    }

    public static boolean saveFile(MemoryFile memoryFile, long j, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        if (memoryFile == null || TextUtils.isEmpty(str)) {
            return false;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    deleteFile(str);
                    makeDir(str);
                    fileOutputStream = new FileOutputStream(str);
                    try {
                        byte[] bArr = new byte[65536];
                        int i = 0;
                        while (true) {
                            long j2 = i;
                            if (j2 >= j) {
                                fileOutputStream.close();
                                return true;
                            }
                            long j3 = j - j2;
                            if (j3 > 65536) {
                                j3 = 65536;
                            }
                            int i2 = (int) j3;
                            memoryFile.readBytes(bArr, i, 0, i2);
                            fileOutputStream.write(bArr, 0, i2);
                            i += i2;
                        }
                    } catch (Exception e) {
                        e = e;
                        fileOutputStream2 = fileOutputStream;
                        LogUtil.e(e);
                        if (fileOutputStream2 != null) {
                            fileOutputStream2.close();
                        }
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Exception unused) {
                            }
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream2;
            }
        } catch (Exception unused2) {
        }
    }

    public static boolean saveFile(ConcurrentLinkedQueue<byte[]> concurrentLinkedQueue, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                makeDir(str);
                fileOutputStream = new FileOutputStream(str);
                try {
                    Iterator<byte[]> it = concurrentLinkedQueue.iterator();
                    while (it.hasNext()) {
                        fileOutputStream.write(it.next());
                    }
                    fileOutputStream.close();
                    return true;
                } catch (Exception e) {
                    e = e;
                    fileOutputStream2 = fileOutputStream;
                    LogUtil.e(e);
                    if (fileOutputStream2 == null) {
                        return false;
                    }
                    try {
                        fileOutputStream2.close();
                        return false;
                    } catch (Exception e2) {
                        LogUtil.e(e2);
                        return false;
                    }
                } catch (Throwable th) {
                    th = th;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Exception e3) {
                            LogUtil.e(e3);
                        }
                    }
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = fileOutputStream2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x003b A[Catch: Exception -> 0x003e, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x003e, blocks: (B:23:0x0030, B:29:0x003b), top: B:37:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0042 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public static boolean saveFile(byte[] bArr, String str, boolean z, int i) throws Throwable {
        Throwable th;
        RandomAccessFile randomAccessFile;
        Exception e;
        RandomAccessFile randomAccessFile2 = null;
        try {
            if (!z) {
                try {
                    try {
                        deleteFile(str);
                    } catch (Exception e2) {
                        e = e2;
                        LogUtil.e(e);
                        bArr = 0;
                        bArr = 0;
                        if (randomAccessFile2 != null) {
                            randomAccessFile2.close();
                        }
                        return bArr;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    randomAccessFile = randomAccessFile2;
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (Exception unused) {
                        }
                    }
                    throw th;
                }
            }
            makeDir(str);
            randomAccessFile = new RandomAccessFile(str, "rw");
            try {
                if (z) {
                    randomAccessFile.seek(i < 0 ? randomAccessFile.length() : i);
                } else {
                    randomAccessFile.setLength(0L);
                }
                randomAccessFile.write(bArr);
                randomAccessFile.close();
                return true;
            } catch (Exception e3) {
                e = e3;
                randomAccessFile2 = randomAccessFile;
                LogUtil.e(e);
                bArr = 0;
                bArr = 0;
                if (randomAccessFile2 != null) {
                    randomAccessFile2.close();
                }
                return bArr;
            } catch (Throwable th3) {
                th = th3;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        }
    }
}
