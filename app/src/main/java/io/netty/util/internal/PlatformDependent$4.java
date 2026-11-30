package io.netty.util.internal;

import io.netty.util.CharsetUtil;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.security.PrivilegedAction;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class PlatformDependent$4 implements PrivilegedAction<Boolean> {
    final /* synthetic */ Set val$allowedClassifiers;
    final /* synthetic */ Set val$availableClassifiers;
    final /* synthetic */ File val$file;
    final /* synthetic */ String val$osReleaseFileName;

    public PlatformDependent$4(File file, Set set, Set set2, String str) {
        this.val$file = file;
        this.val$allowedClassifiers = set;
        this.val$availableClassifiers = set2;
        this.val$osReleaseFileName = str;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Code duplicated, block: B:50:0x009c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.security.PrivilegedAction
    public Boolean run() throws Throwable {
        Throwable th;
        BufferedReader bufferedReader;
        SecurityException e;
        IOException e2;
        try {
            if (this.val$file.exists()) {
                BufferedReader bufferedReader2 = null;
                try {
                    try {
                        bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(this.val$file), CharsetUtil.UTF_8));
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                if (line.startsWith("ID=")) {
                                    PlatformDependent.access$100(this.val$allowedClassifiers, this.val$availableClassifiers, new String[]{PlatformDependent.access$000(line.substring(3))});
                                } else if (line.startsWith("ID_LIKE=")) {
                                    PlatformDependent.access$100(this.val$allowedClassifiers, this.val$availableClassifiers, PlatformDependent.access$000(line.substring(8)).split("[ ]+"));
                                }
                            } catch (IOException e3) {
                                e2 = e3;
                                PlatformDependent.access$200().debug("Error while reading content of {}", this.val$osReleaseFileName, e2);
                                if (bufferedReader != null) {
                                    try {
                                        bufferedReader.close();
                                    } catch (IOException unused) {
                                    }
                                }
                                return Boolean.TRUE;
                            } catch (SecurityException e4) {
                                e = e4;
                                PlatformDependent.access$200().debug("Unable to read {}", this.val$osReleaseFileName, e);
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                return Boolean.TRUE;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (0 != 0) {
                            try {
                                bufferedReader2.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                } catch (IOException e5) {
                    bufferedReader = null;
                    e2 = e5;
                } catch (SecurityException e6) {
                    bufferedReader = null;
                    e = e6;
                } catch (Throwable th3) {
                    th = th3;
                    if (0 != 0) {
                        bufferedReader2.close();
                    }
                    throw th;
                }
                bufferedReader.close();
                return Boolean.TRUE;
            }
        } catch (SecurityException e7) {
            PlatformDependent.access$200().debug("Unable to check if {} exists", this.val$osReleaseFileName, e7);
        }
        return Boolean.FALSE;
    }

    @Override // java.security.PrivilegedAction
    public /* bridge */ /* synthetic */ Boolean run() {
        return run();
    }
}
