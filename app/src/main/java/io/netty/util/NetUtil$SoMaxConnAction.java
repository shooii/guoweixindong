package io.netty.util;

import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.SystemPropertyUtil;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.security.PrivilegedAction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class NetUtil$SoMaxConnAction implements PrivilegedAction<Integer> {
    private NetUtil$SoMaxConnAction() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Code duplicated, block: B:55:0x00b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0046: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:71), block:B:15:0x0046 */
    @Override // java.security.PrivilegedAction
    public Integer run() throws Throwable {
        BufferedReader bufferedReader;
        Exception e;
        BufferedReader bufferedReader2;
        Integer numAccess$200;
        int iIntValue = PlatformDependent.isWindows() ? 200 : 128;
        File file = new File("/proc/sys/net/core/somaxconn");
        BufferedReader bufferedReader3 = null;
        try {
            try {
                try {
                    if (file.exists()) {
                        bufferedReader = new BufferedReader(new FileReader(file));
                        try {
                            iIntValue = Integer.parseInt(bufferedReader.readLine());
                            if (NetUtil.access$100().isDebugEnabled()) {
                                NetUtil.access$100().debug("{}: {}", file, Integer.valueOf(iIntValue));
                            }
                            bufferedReader3 = bufferedReader;
                        } catch (Exception e2) {
                            e = e2;
                            if (NetUtil.access$100().isDebugEnabled()) {
                                NetUtil.access$100().debug("Failed to get SOMAXCONN from sysctl and file {}. Default: {}", file, Integer.valueOf(iIntValue), e);
                            }
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            return Integer.valueOf(iIntValue);
                        }
                    } else {
                        if (SystemPropertyUtil.getBoolean("io.netty.net.somaxconn.trySysctl", false)) {
                            numAccess$200 = NetUtil.access$200("kern.ipc.somaxconn");
                            if (numAccess$200 == null) {
                                numAccess$200 = NetUtil.access$200("kern.ipc.soacceptqueue");
                                if (numAccess$200 != null) {
                                    iIntValue = numAccess$200.intValue();
                                }
                            } else {
                                iIntValue = numAccess$200.intValue();
                            }
                        } else {
                            numAccess$200 = null;
                        }
                        if (numAccess$200 == null) {
                            NetUtil.access$100().debug("Failed to get SOMAXCONN from sysctl and file {}. Default: {}", file, Integer.valueOf(iIntValue));
                        }
                    }
                    if (bufferedReader3 != null) {
                        bufferedReader3.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    bufferedReader3 = bufferedReader2;
                    if (bufferedReader3 != null) {
                        try {
                            bufferedReader3.close();
                        } catch (Exception unused) {
                        }
                    }
                    throw th;
                }
            } catch (Exception e3) {
                bufferedReader = null;
                e = e3;
            } catch (Throwable th2) {
                th = th2;
                if (bufferedReader3 != null) {
                    bufferedReader3.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        }
        return Integer.valueOf(iIntValue);
    }

    public /* synthetic */ NetUtil$SoMaxConnAction(NetUtil$1 netUtil$1) {
        this();
    }

    @Override // java.security.PrivilegedAction
    public /* bridge */ /* synthetic */ Integer run() {
        return run();
    }
}
