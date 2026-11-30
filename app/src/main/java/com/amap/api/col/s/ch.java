package com.amap.api.col.s;

import android.content.Context;
import android.os.Build$VERSION;
import android.os.Environment;
import android.os.storage.StorageManager;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ch {
    public static final String a = cd.c("SYmFja3Vwcw");
    public static final String b = cd.c("SLmFkaXU");
    public static final String c = cd.c("JIw");

    public static synchronized void a(Context context, String str, String str2) {
        FileChannel channel;
        RandomAccessFile randomAccessFile;
        if (context != null) {
            if (context.checkCallingOrSelfPermission(cd.c("EYW5kcm9pZC5wZXJtaXNzaW9uLldSSVRFX0VYVEVSTkFMX1NUT1JBR0U=")) == 0 && context.checkCallingOrSelfPermission(cd.c("EYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfRVhURVJOQUxfU1RPUkFHRQ==")) == 0) {
                String strA = a(context);
                if (TextUtils.isEmpty(strA)) {
                    return;
                }
                String str3 = str + c + str2;
                File file = new File(strA + File.separator + a);
                File file2 = new File(file, b);
                FileLock fileLockTryLock = null;
                try {
                    if (!file.exists() || file.isDirectory()) {
                        file.mkdirs();
                    }
                    file2.createNewFile();
                    randomAccessFile = new RandomAccessFile(file2, "rws");
                    try {
                        channel = randomAccessFile.getChannel();
                        try {
                            fileLockTryLock = channel.tryLock();
                            if (fileLockTryLock != null) {
                                channel.write(ByteBuffer.wrap(str3.getBytes("UTF-8")));
                            }
                            if (fileLockTryLock != null) {
                                try {
                                    fileLockTryLock.release();
                                } catch (IOException unused) {
                                }
                            }
                            try {
                                channel.close();
                            } catch (IOException unused2) {
                            }
                            try {
                                randomAccessFile.close();
                            } catch (Throwable unused3) {
                            }
                        } catch (Throwable unused4) {
                            if (fileLockTryLock != null) {
                                try {
                                    fileLockTryLock.release();
                                } catch (IOException unused5) {
                                }
                            }
                            if (channel != null) {
                                try {
                                    channel.close();
                                } catch (IOException unused6) {
                                }
                            }
                            if (randomAccessFile != null) {
                                try {
                                    randomAccessFile.close();
                                } catch (Throwable unused7) {
                                }
                            }
                        }
                    } catch (Throwable unused8) {
                        channel = null;
                    }
                } catch (Throwable unused9) {
                    channel = null;
                    randomAccessFile = null;
                }
            }
        }
    }

    private static String a(Context context) {
        int i = Build$VERSION.SDK_INT;
        if (i < 31 && (context.getApplicationInfo().targetSdkVersion < 30 || i < 30)) {
            StorageManager storageManager = (StorageManager) context.getSystemService("storage");
            try {
                Class<?> cls = Class.forName(cd.c("SYW5kcm9pZC5vcy5zdG9yYWdlLlN0b3JhZ2VWb2x1bWU"));
                Method method = storageManager.getClass().getMethod(cd.c("FZ2V0Vm9sdW1lTGlzdA"), null);
                Method method2 = cls.getMethod(cd.c("ZZ2V0UGF0aA"), null);
                Method method3 = cls.getMethod(cd.c("AaXNSZW1vdmFibGUK"), null);
                Object objInvoke = method.invoke(storageManager, null);
                int length = Array.getLength(objInvoke);
                for (int i2 = 0; i2 < length; i2++) {
                    Object obj = Array.get(objInvoke, i2);
                    String str = (String) method2.invoke(obj, null);
                    if (!((Boolean) method3.invoke(obj, null)).booleanValue()) {
                        return str;
                    }
                }
                return null;
            } catch (Throwable unused) {
                return Environment.getExternalStorageDirectory().getAbsolutePath();
            }
        }
        return context.getApplicationContext().getExternalFilesDir("").getAbsolutePath();
    }
}
