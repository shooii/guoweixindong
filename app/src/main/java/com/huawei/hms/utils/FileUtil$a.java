package com.huawei.hms.utils;

import com.huawei.hms.support.log.HMSLog;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class FileUtil$a implements Runnable {
    final /* synthetic */ File a;
    final /* synthetic */ long b;
    final /* synthetic */ String c;

    public FileUtil$a(File file, long j, String str) {
        this.a = file;
        this.b = j;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        RandomAccessFile randomAccessFile;
        File file = this.a;
        if (file == null) {
            HMSLog.e("FileUtil", "In writeFile Failed to get local file.");
            return;
        }
        File parentFile = file.getParentFile();
        if (parentFile == null || !(parentFile.mkdirs() || parentFile.isDirectory())) {
            HMSLog.e("FileUtil", "In writeFile, Failed to create directory.");
            return;
        }
        RandomAccessFile randomAccessFile2 = null;
        try {
            try {
                long length = this.a.length();
                if (length > this.b) {
                    String canonicalPath = this.a.getCanonicalPath();
                    if (!this.a.delete()) {
                        HMSLog.e("FileUtil", "last file delete failed.");
                    }
                    randomAccessFile2 = new RandomAccessFile(new File(canonicalPath), "rw");
                } else {
                    randomAccessFile = new RandomAccessFile(this.a, "rw");
                    try {
                        randomAccessFile.seek(length);
                        randomAccessFile2 = randomAccessFile;
                    } catch (IOException e) {
                        e = e;
                        randomAccessFile2 = randomAccessFile;
                        HMSLog.e("FileUtil", "writeFile exception:", e);
                    } catch (Throwable th) {
                        th = th;
                        IOUtils.closeQuietly(randomAccessFile);
                        throw th;
                    }
                }
                randomAccessFile2.writeBytes(this.c + System.getProperty("line.separator"));
            } catch (Throwable th2) {
                th = th2;
                randomAccessFile = null;
            }
        } catch (IOException e2) {
            e = e2;
        }
        IOUtils.closeQuietly(randomAccessFile2);
    }
}
