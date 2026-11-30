package io.netty.internal.tcnative;

import defpackage.t42;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Library {
    private static final String PROVIDED = "provided";
    private static final String[] NAMES = {"netty_tcnative", "libnetty_tcnative"};
    private static Library _instance = null;

    static {
        tryLoadClasses(ClassLoader.getSystemClassLoader(), Exception.class, NullPointerException.class, IllegalArgumentException.class, OutOfMemoryError.class, String.class, byte[].class, SSLTask.class, CertificateCallbackTask.class, CertificateCallback.class, SSLPrivateKeyMethodTask.class, SSLPrivateKeyMethodSignTask.class, SSLPrivateKeyMethodDecryptTask.class);
    }

    private Library() throws Exception {
        String[] strArrSplit = System.getProperty("java.library.path").split(File.pathSeparator);
        StringBuilder sb = new StringBuilder();
        int i = 0;
        boolean z = false;
        while (true) {
            String[] strArr = NAMES;
            if (i >= strArr.length) {
                break;
            }
            try {
                loadLibrary(strArr[i]);
                z = true;
            } catch (ThreadDeath e) {
                throw e;
            } catch (VirtualMachineError e2) {
                throw e2;
            } catch (Throwable th) {
                String strMapLibraryName = System.mapLibraryName(NAMES[i]);
                for (String str : strArrSplit) {
                    if (new File(str, strMapLibraryName).exists()) {
                        t42.a(th);
                        throw null;
                    }
                }
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(th.getMessage());
            }
            if (z) {
                break;
            } else {
                i++;
            }
        }
        if (!z) {
            throw new UnsatisfiedLinkError(sb.toString());
        }
    }

    private static native boolean aprHasThreads();

    private static native int aprMajorVersion();

    private static native String aprVersionString();

    private static String calculatePackagePrefix() {
        String name = Library.class.getName();
        String strReplace = "io!netty!internal!tcnative!Library".replace('!', '.');
        if (name.endsWith(strReplace)) {
            return name.substring(0, name.length() - strReplace.length());
        }
        throw new UnsatisfiedLinkError(String.format("Could not find prefix added to %s to get %s. When shading, only adding a package prefix is supported", strReplace, name));
    }

    public static boolean initialize(String str, String str2) throws Exception {
        if (_instance == null) {
            _instance = str == null ? new Library() : new Library(str);
            if (aprMajorVersion() < 1) {
                throw new UnsatisfiedLinkError("Unsupported APR Version (" + aprVersionString() + ")");
            }
            if (!aprHasThreads()) {
                throw new UnsatisfiedLinkError("Missing APR_HAS_THREADS");
            }
        }
        return initialize0() && SSL.initialize(str2) == 0;
    }

    private static native boolean initialize0();

    private static void loadLibrary(String str) {
        System.loadLibrary(calculatePackagePrefix().replace('.', '_') + str);
    }

    private static void tryLoadClass(ClassLoader classLoader, String str) {
        try {
            Class.forName(str, true, classLoader);
        } catch (ClassNotFoundException | SecurityException unused) {
        }
    }

    private static void tryLoadClasses(ClassLoader classLoader, Class<?>... clsArr) {
        for (Class<?> cls : clsArr) {
            tryLoadClass(classLoader, cls.getName());
        }
    }

    public static boolean initialize() throws Exception {
        return initialize(PROVIDED, null);
    }

    private Library(String str) {
        if (PROVIDED.equals(str)) {
            return;
        }
        loadLibrary(str);
    }
}
