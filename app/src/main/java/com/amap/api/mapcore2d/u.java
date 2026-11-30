package com.amap.api.mapcore2d;

import android.content.Context;
import android.os.Environment;
import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.utils.BluetoothUtils;
import com.iflytek.sparkchain.utils.DataUtil;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class u {
    private Context a;
    private String c;
    private ba b = null;
    private final int d = 128;

    public u(Context context, boolean z, an anVar) {
        boolean zExists;
        this.c = "/sdcard/Amap/RMap";
        this.a = context;
        if (anVar == null) {
            return;
        }
        if (z) {
            this.c = context.getFilesDir().getPath();
        } else {
            String str = anVar.m;
            if (str == null || str.equals("")) {
                zExists = false;
            } else {
                File file = new File(anVar.m);
                zExists = file.exists();
                zExists = zExists ? zExists : file.mkdirs();
                this.c = anVar.m;
            }
            if (!zExists) {
                this.c = a(this.a, this.c, anVar);
            }
        }
        bg.a().b("cache_path", this.c);
    }

    private int b(byte[] bArr) {
        return (bArr[0] & Command.INFO_MAX_PACKET_SIZE) | ((bArr[1] << 8) & 65280) | ((bArr[2] << Command.INFO_FW_CHECKSUM) & 16711680) | ((bArr[3] << 24) & (-16777216));
    }

    public static boolean c(String str) {
        File file = new File(str);
        if (!file.isFile() || !file.exists()) {
            return false;
        }
        file.delete();
        return true;
    }

    public static boolean d(String str) {
        String str2 = File.separator;
        if (!str.endsWith(str2)) {
            str = str + str2;
        }
        File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            boolean zD = true;
            for (int i = 0; i < fileArrListFiles.length; i++) {
                if (fileArrListFiles[i].isFile()) {
                    zD = c(fileArrListFiles[i].getAbsolutePath());
                    if (!zD) {
                        break;
                    }
                } else {
                    zD = d(fileArrListFiles[i].getAbsolutePath());
                    if (!zD) {
                        break;
                    }
                }
            }
            if (zD && file.delete()) {
                return true;
            }
        }
        return false;
    }

    public synchronized boolean a(byte[] bArr, bs bsVar) {
        boolean zCreateNewFile;
        RandomAccessFile randomAccessFile;
        long length;
        boolean zCreateNewFile2;
        long length2;
        if (bArr == null) {
            return false;
        }
        try {
            int length3 = bArr.length;
            if (length3 <= 0) {
                return false;
            }
            try {
                String[] strArrA = a(bsVar, false);
                if (strArrA != null && strArrA.length == 2 && !strArrA[0].equals("") && !Arrays.equals(strArrA, new String[strArrA.length])) {
                    File file = new File(strArrA[1]);
                    if (!file.exists()) {
                        try {
                            zCreateNewFile = file.createNewFile();
                        } catch (Throwable th) {
                            cm.a(th, "CachManager", "addDataToCach");
                            zCreateNewFile = false;
                        }
                        if (!zCreateNewFile) {
                            return false;
                        }
                    }
                    RandomAccessFile randomAccessFile2 = null;
                    try {
                        randomAccessFile = new RandomAccessFile(file, "rws");
                    } catch (Throwable th2) {
                        cm.a(th2, "CachManager", "addDataToCach");
                        randomAccessFile = null;
                    }
                    if (randomAccessFile == null) {
                        return false;
                    }
                    byte[] bArrA = a(length3);
                    a(bArrA);
                    try {
                        length = randomAccessFile.length();
                    } catch (Throwable th3) {
                        cm.a(th3, "CachManager", "addDataToCach");
                        length = 0;
                    }
                    try {
                        randomAccessFile.seek(length);
                    } catch (Throwable th4) {
                        cm.a(th4, "CachManager", "addDataToCach");
                    }
                    try {
                        randomAccessFile.write(bArrA);
                    } catch (Throwable th5) {
                        cm.a(th5, "CachManager", "addDataToCach");
                    }
                    try {
                        randomAccessFile.write(bArr);
                    } catch (Throwable th6) {
                        cm.a(th6, "CachManager", "addDataToCach");
                    }
                    try {
                        randomAccessFile.close();
                    } catch (Throwable th7) {
                        cm.a(th7, "CachManager", "addDataToCach");
                    }
                    File file2 = new File(strArrA[0]);
                    if (!file2.exists()) {
                        try {
                            zCreateNewFile2 = file2.createNewFile();
                        } catch (IOException e) {
                            cm.a(e, "CachManager", "addDataToCach");
                            zCreateNewFile2 = false;
                        }
                        if (!zCreateNewFile2) {
                            return false;
                        }
                    }
                    try {
                        randomAccessFile2 = new RandomAccessFile(file2, "rws");
                    } catch (Throwable th8) {
                        cm.a(th8, "CachManager", "addDataToCach");
                    }
                    if (randomAccessFile2 == null) {
                        return false;
                    }
                    try {
                        length2 = randomAccessFile2.length();
                    } catch (Throwable th9) {
                        cm.a(th9, "CachManager", "addDataToCach");
                        length2 = 0;
                    }
                    if (length2 == 0) {
                        try {
                            byte[] bArr2 = new byte[DataUtil.SIZE_64K];
                            Arrays.fill(bArr2, (byte) -1);
                            randomAccessFile2.write(bArr2);
                        } catch (Throwable th10) {
                            cm.a(th10, "CachManager", "addDataToCach");
                        }
                    }
                    int iA = a(bsVar.b, bsVar.c);
                    if (iA < 0) {
                        try {
                            randomAccessFile2.close();
                        } catch (Throwable th11) {
                            cm.a(th11, "CachManager", "addDataToCach");
                        }
                        return false;
                    }
                    try {
                        randomAccessFile2.seek(iA * 4);
                    } catch (Throwable th12) {
                        cm.a(th12, "CachManager", "addDataToCach");
                    }
                    byte[] bArrA2 = a((int) length);
                    a(bArrA2);
                    try {
                        randomAccessFile2.write(bArrA2);
                    } catch (Throwable th13) {
                        cm.a(th13, "CachManager", "addDataToCach");
                    }
                    try {
                        randomAccessFile2.close();
                    } catch (Throwable th14) {
                        cm.a(th14, "CachManager", "addDataToCach");
                    }
                    return true;
                }
                return false;
            } catch (Throwable th15) {
                cm.a(th15, "CachManager", "addDataToCach");
            }
        } catch (Throwable th16) {
            throw th16;
        }
    }

    public static boolean b(String str) {
        File file = new File(str);
        if (!file.exists()) {
            return false;
        }
        if (file.isFile()) {
            return c(str);
        }
        return d(str);
    }

    private String[] a(bs bsVar, boolean z) {
        int i = (bsVar.b / 128) / 10;
        int i2 = (bsVar.c / 128) / 10;
        String[] strArr = new String[2];
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(this.c);
            sb.append("/");
            sb.append(bsVar.d);
            sb.append("/");
            sb.append(i);
            sb.append("/");
            sb.append(i2);
            sb.append("/");
            if (!z) {
                File file = new File(sb.toString());
                if (!file.exists()) {
                    file.mkdirs();
                }
            }
            sb.append(bsVar.c());
            strArr[0] = sb.toString().concat(".idx");
            strArr[1] = sb.toString().concat(".dat");
            return strArr;
        } catch (Throwable th) {
            cm.a(th, "CachManager", "getCachFileName");
            return strArr;
        }
    }

    public void a(ba baVar) {
        this.b = baVar;
    }

    private byte[] a(int i) {
        return new byte[]{(byte) (i & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA), (byte) ((65280 & i) >> 8), (byte) ((16711680 & i) >> 16), (byte) ((i & (-16777216)) >> 24)};
    }

    private void a(byte[] bArr) {
        if (bArr == null || bArr.length != 4) {
            return;
        }
        byte b = bArr[0];
        bArr[0] = bArr[3];
        bArr[3] = b;
        byte b2 = bArr[1];
        bArr[1] = bArr[2];
        bArr[2] = b2;
    }

    private int a(int i, int i2) {
        return ((i % 128) * 128) + (i2 % 128);
    }

    public int a(bs bsVar) {
        int iA;
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2;
        try {
            String[] strArrA = a(bsVar, true);
            if (strArrA != null && strArrA.length == 2 && !strArrA[0].equals("") && !Arrays.equals(strArrA, new String[strArrA.length])) {
                File file = new File(strArrA[0]);
                if (!file.exists() || (iA = a(bsVar.b, bsVar.c)) < 0) {
                    return -1;
                }
                byte[] bArr = null;
                try {
                    randomAccessFile = new RandomAccessFile(file, "r");
                } catch (FileNotFoundException e) {
                    cm.a(e, "CachManager", "getTileFromCach");
                    randomAccessFile = null;
                }
                if (randomAccessFile == null) {
                    return -1;
                }
                try {
                    randomAccessFile.seek(iA * 4);
                } catch (IOException e2) {
                    cm.a(e2, "CachManager", "getTileFromCach");
                }
                byte[] bArr2 = new byte[4];
                try {
                    randomAccessFile.read(bArr2, 0, 4);
                } catch (IOException e3) {
                    cm.a(e3, "CachManager", "getTileFromCach");
                }
                a(bArr2);
                int iB = b(bArr2);
                try {
                    randomAccessFile.close();
                } catch (Throwable th) {
                    cm.a(th, "CachManager", "getTileFromCach");
                }
                if (iB < 0) {
                    return -1;
                }
                File file2 = new File(strArrA[1]);
                if (!file2.exists()) {
                    return -1;
                }
                try {
                    randomAccessFile2 = new RandomAccessFile(file2, "r");
                } catch (FileNotFoundException e4) {
                    cm.a(e4, "CachManager", "getTileFromCach");
                    randomAccessFile2 = null;
                }
                if (randomAccessFile2 == null) {
                    return -1;
                }
                try {
                    randomAccessFile2.seek(iB);
                } catch (IOException e5) {
                    cm.a(e5, "CachManager", "getTileFromCach");
                }
                try {
                    randomAccessFile2.read(bArr2, 0, 4);
                } catch (IOException e6) {
                    cm.a(e6, "CachManager", "getTileFromCach");
                }
                a(bArr2);
                int iB2 = b(bArr2);
                if (iB2 > 0 && iB2 <= 204800) {
                    try {
                        bArr = new byte[iB2];
                        randomAccessFile2.read(bArr, 0, iB2);
                    } catch (Throwable th2) {
                        cm.a(th2, "CachManager", "getTileFromCach");
                    }
                    byte[] bArr3 = bArr;
                    try {
                        randomAccessFile2.close();
                    } catch (IOException e7) {
                        cm.a(e7, "CachManager", "getTileFromCach");
                    }
                    ba baVar = this.b;
                    if (baVar == null) {
                        return -1;
                    }
                    return baVar.a(bArr3, null, true, null, bsVar.c());
                }
                try {
                    randomAccessFile2.close();
                } catch (IOException e8) {
                    cm.a(e8, "CachManager", "getTileFromCach");
                }
                cm.a(th, "CachManager", "getTileFromCach");
                return -1;
            }
            return -1;
        } catch (Throwable th3) {
            cm.a(th3, "CachManager", "getTileFromCach");
            return -1;
        }
    }

    public static String a(Context context, String str, an anVar) {
        if (!Environment.getExternalStorageState().equals("mounted")) {
            return context.getFilesDir().getPath();
        }
        File file = new File(cm.b(context), anVar.b);
        if (!file.exists()) {
            file.mkdir();
        }
        return file.toString() + "/";
    }

    public static void a(String str) {
        new Thread(new u$1(str)).start();
    }
}
