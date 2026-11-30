package io.netty.util.internal;

import defpackage.u33;
import io.netty.util.CharsetUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.security.AccessController;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import okio.Segment;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class NativeLibraryLoader {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final boolean DELETE_NATIVE_LIB_AFTER_LOADING;
    private static final boolean DETECT_NATIVE_LIBRARY_DUPLICATES;
    private static final String NATIVE_RESOURCE_HOME = "META-INF/native/";
    private static final boolean TRY_TO_PATCH_SHADED_ID;
    private static final byte[] UNIQUE_ID_BYTES;
    private static final File WORKDIR;
    private static final InternalLogger logger;

    static {
        InternalLogger internalLoggerFactory = InternalLoggerFactory.getInstance((Class<?>) NativeLibraryLoader.class);
        logger = internalLoggerFactory;
        UNIQUE_ID_BYTES = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".getBytes(CharsetUtil.US_ASCII);
        String str = SystemPropertyUtil.get("io.netty.native.workdir");
        if (str != null) {
            File file = new File(str);
            file.mkdirs();
            try {
                file = file.getAbsoluteFile();
            } catch (Exception unused) {
            }
            WORKDIR = file;
            InternalLogger internalLogger = logger;
            internalLogger.debug("-Dio.netty.native.workdir: " + file);
            internalLoggerFactory = internalLogger;
        } else {
            File fileTmpdir = PlatformDependent.tmpdir();
            WORKDIR = fileTmpdir;
            internalLoggerFactory.debug("-Dio.netty.native.workdir: " + fileTmpdir + " (io.netty.tmpdir)");
        }
        boolean z = SystemPropertyUtil.getBoolean("io.netty.native.deleteLibAfterLoading", true);
        DELETE_NATIVE_LIB_AFTER_LOADING = z;
        internalLoggerFactory.debug("-Dio.netty.native.deleteLibAfterLoading: {}", Boolean.valueOf(z));
        boolean z2 = SystemPropertyUtil.getBoolean("io.netty.native.tryPatchShadedId", true);
        TRY_TO_PATCH_SHADED_ID = z2;
        internalLoggerFactory.debug("-Dio.netty.native.tryPatchShadedId: {}", Boolean.valueOf(z2));
        boolean z3 = SystemPropertyUtil.getBoolean("io.netty.native.detectNativeLibraryDuplicates", true);
        DETECT_NATIVE_LIBRARY_DUPLICATES = z3;
        internalLoggerFactory.debug("-Dio.netty.native.detectNativeLibraryDuplicates: {}", Boolean.valueOf(z3));
    }

    private NativeLibraryLoader() {
    }

    private static String calculateMangledPackagePrefix() {
        String name = NativeLibraryLoader.class.getName();
        String strReplace = "io!netty!util!internal!NativeLibraryLoader".replace('!', '.');
        if (name.endsWith(strReplace)) {
            return name.substring(0, name.length() - strReplace.length()).replace("_", "_1").replace('.', '_');
        }
        throw new UnsatisfiedLinkError(String.format("Could not find prefix added to %s to get %s. When shading, only adding a package prefix is supported", strReplace, name));
    }

    private static byte[] classToByteArray(Class<?> cls) throws ClassNotFoundException {
        String name = cls.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf > 0) {
            name = name.substring(iLastIndexOf + 1);
        }
        URL resource = cls.getResource(name.concat(".class"));
        if (resource == null) {
            throw new ClassNotFoundException(cls.getName());
        }
        byte[] bArr = new byte[Segment.SHARE_MINIMUM];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(4096);
        InputStream inputStreamOpenStream = null;
        try {
            try {
                inputStreamOpenStream = resource.openStream();
                while (true) {
                    int i = inputStreamOpenStream.read(bArr);
                    if (i == -1) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        closeQuietly(inputStreamOpenStream);
                        closeQuietly(byteArrayOutputStream);
                        return byteArray;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                }
            } catch (IOException e) {
                throw new ClassNotFoundException(cls.getName(), e);
            }
        } catch (Throwable th) {
            closeQuietly(inputStreamOpenStream);
            closeQuietly(byteArrayOutputStream);
            throw th;
        }
    }

    private static void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    private static byte[] digest(MessageDigest messageDigest, URL url) throws Throwable {
        InputStream inputStreamOpenStream;
        InputStream inputStream = null;
        try {
            inputStreamOpenStream = url.openStream();
            try {
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i = inputStreamOpenStream.read(bArr);
                        if (i == -1) {
                            byte[] bArrDigest = messageDigest.digest();
                            closeQuietly(inputStreamOpenStream);
                            return bArrDigest;
                        }
                        messageDigest.update(bArr, 0, i);
                        th = th;
                        inputStream = inputStreamOpenStream;
                        closeQuietly(inputStream);
                        throw th;
                    }
                } catch (IOException e) {
                    e = e;
                    logger.debug("Can't read resource.", (Throwable) e);
                    closeQuietly(inputStreamOpenStream);
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                inputStream = inputStreamOpenStream;
            }
        } catch (IOException e2) {
            e = e2;
            inputStreamOpenStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static byte[] generateUniqueId(int i) {
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            byte[] bArr2 = UNIQUE_ID_BYTES;
            bArr[i2] = bArr2[PlatformDependent.threadLocalRandom().nextInt(bArr2.length)];
        }
        return bArr;
    }

    private static URL getResource(String str, ClassLoader classLoader) throws Throwable {
        try {
            ArrayList list = Collections.list(classLoader == null ? ClassLoader.getSystemResources(str) : classLoader.getResources(str));
            int size = list.size();
            if (size == 0) {
                return null;
            }
            if (size == 1) {
                return (URL) list.get(0);
            }
            if (!DETECT_NATIVE_LIBRARY_DUPLICATES) {
                logger.warn("Multiple resources found for '" + str + "' with different content: " + list + ". Please fix your dependency graph.");
                return (URL) list.get(0);
            }
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                URL url = (URL) list.get(0);
                byte[] bArrDigest = digest(messageDigest, url);
                if (bArrDigest != null) {
                    for (int i = 1; i < size; i++) {
                        byte[] bArrDigest2 = digest(messageDigest, (URL) list.get(i));
                        if (bArrDigest2 != null && Arrays.equals(bArrDigest, bArrDigest2)) {
                        }
                    }
                    return url;
                }
            } catch (NoSuchAlgorithmException e) {
                logger.debug("Don't support SHA-256, can't check if resources have same content.", (Throwable) e);
            }
            u33.a("Multiple resources found for '", str, "' with different content: ", list);
            return null;
        } catch (IOException e2) {
            z34.a("An error occurred while getting the resources for ", str, e2);
            return null;
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0153 */
    /* JADX WARN: Code duplicated, block: B:106:0x00c8 A[EDGE_INSN: B:106:0x00c8->B:42:0x00c8 BREAK  A[LOOP:0: B:33:0x00b4->B:35:0x00ba], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x00ba A[Catch: all -> 0x00be, Exception -> 0x00c2, UnsatisfiedLinkError -> 0x00c5, LOOP:0: B:33:0x00b4->B:35:0x00ba, LOOP_END, TryCatch #10 {Exception -> 0x00c2, UnsatisfiedLinkError -> 0x00c5, all -> 0x00be, blocks: (B:32:0x00b2, B:33:0x00b4, B:35:0x00ba, B:42:0x00c8, B:44:0x00d1, B:45:0x00d4), top: B:103:0x00b2 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00d1 A[Catch: all -> 0x00be, Exception -> 0x00c2, UnsatisfiedLinkError -> 0x00c5, TryCatch #10 {Exception -> 0x00c2, UnsatisfiedLinkError -> 0x00c5, all -> 0x00be, blocks: (B:32:0x00b2, B:33:0x00b4, B:35:0x00ba, B:42:0x00c8, B:44:0x00d1, B:45:0x00d4), top: B:103:0x00b2 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0157 A[Catch: all -> 0x0153, TryCatch #5 {, blocks: (B:82:0x0157, B:83:0x015a, B:79:0x0148, B:70:0x0127, B:72:0x012d, B:74:0x0133, B:76:0x0139), top: B:94:0x0127, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0163  */
    /* JADX WARN: Code duplicated, block: B:94:0x0127 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void load(String str, ClassLoader classLoader) throws Throwable {
        File fileCreateTempFile;
        FileOutputStream fileOutputStream;
        InputStream inputStreamOpenStream;
        String str2;
        byte[] bArr;
        int i;
        String strCalculateMangledPackagePrefix = calculateMangledPackagePrefix();
        String str3 = strCalculateMangledPackagePrefix + str;
        ArrayList arrayList = new ArrayList();
        try {
            loadLibrary(classLoader, str3, false);
        } catch (Throwable th) {
            arrayList.add(th);
            String strMapLibraryName = System.mapLibraryName(str3);
            String str4 = NATIVE_RESOURCE_HOME + strMapLibraryName;
            URL resource = getResource(str4, classLoader);
            InputStream inputStream = null;
            inputStream = null;
            inputStream = null;
            inputStream = null;
            File file = null;
            if (resource != null) {
                int iLastIndexOf = strMapLibraryName.lastIndexOf(46);
                fileCreateTempFile = PlatformDependent.createTempFile(strMapLibraryName.substring(0, iLastIndexOf), strMapLibraryName.substring(iLastIndexOf), WORKDIR);
                inputStreamOpenStream = resource.openStream();
                fileOutputStream = new FileOutputStream(fileCreateTempFile);
                bArr = new byte[8192];
                while (true) {
                    i = inputStreamOpenStream.read(bArr);
                    if (i > 0) {
                        break;
                        break;
                    }
                    fileOutputStream.write(bArr, 0, i);
                }
                fileOutputStream.flush();
                if (shouldShadedLibraryIdBePatched(strCalculateMangledPackagePrefix)) {
                    tryPatchShadedLibraryIdAndSign(fileCreateTempFile, str);
                }
                closeQuietly(fileOutputStream);
                loadLibrary(classLoader, fileCreateTempFile.getPath(), true);
                closeQuietly(inputStreamOpenStream);
                closeQuietly(null);
                if (DELETE_NATIVE_LIB_AFTER_LOADING) {
                }
                fileCreateTempFile.deleteOnExit();
                return;
            }
            try {
                if (!PlatformDependent.isOsx()) {
                    FileNotFoundException fileNotFoundException = new FileNotFoundException(str4);
                    ThrowableUtil.addSuppressedAndClear(fileNotFoundException, arrayList);
                    throw fileNotFoundException;
                }
                if (str4.endsWith(".jnilib")) {
                    str2 = "META-INF/native/lib" + str3 + ".dynlib";
                } else {
                    str2 = "META-INF/native/lib" + str3 + ".jnilib";
                }
                resource = getResource(str2, classLoader);
                if (resource == null) {
                    FileNotFoundException fileNotFoundException2 = new FileNotFoundException(str2);
                    ThrowableUtil.addSuppressedAndClear(fileNotFoundException2, arrayList);
                    throw fileNotFoundException2;
                }
                int iLastIndexOf2 = strMapLibraryName.lastIndexOf(46);
                fileCreateTempFile = PlatformDependent.createTempFile(strMapLibraryName.substring(0, iLastIndexOf2), strMapLibraryName.substring(iLastIndexOf2), WORKDIR);
                try {
                    inputStreamOpenStream = resource.openStream();
                    try {
                        fileOutputStream = new FileOutputStream(fileCreateTempFile);
                        try {
                            bArr = new byte[8192];
                            while (true) {
                                i = inputStreamOpenStream.read(bArr);
                                if (i > 0) {
                                    break;
                                } else {
                                    fileOutputStream.write(bArr, 0, i);
                                }
                            }
                            fileOutputStream.flush();
                            if (shouldShadedLibraryIdBePatched(strCalculateMangledPackagePrefix)) {
                                tryPatchShadedLibraryIdAndSign(fileCreateTempFile, str);
                            }
                            closeQuietly(fileOutputStream);
                            loadLibrary(classLoader, fileCreateTempFile.getPath(), true);
                            closeQuietly(inputStreamOpenStream);
                            closeQuietly(null);
                            if (DELETE_NATIVE_LIB_AFTER_LOADING || !fileCreateTempFile.delete()) {
                                fileCreateTempFile.deleteOnExit();
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            e = e;
                            inputStream = inputStreamOpenStream;
                            try {
                                UnsatisfiedLinkError unsatisfiedLinkError = new UnsatisfiedLinkError("could not load a native library: " + str3);
                                unsatisfiedLinkError.initCause(e);
                                ThrowableUtil.addSuppressedAndClear(unsatisfiedLinkError, arrayList);
                                throw unsatisfiedLinkError;
                            } catch (Throwable th2) {
                                th = th2;
                                closeQuietly(inputStream);
                                closeQuietly(fileOutputStream);
                                if (fileCreateTempFile != null && (!DELETE_NATIVE_LIB_AFTER_LOADING || !fileCreateTempFile.delete())) {
                                    fileCreateTempFile.deleteOnExit();
                                }
                                throw th;
                            }
                        } catch (UnsatisfiedLinkError e2) {
                            e = e2;
                            file = fileCreateTempFile;
                            if (file != null) {
                                ThrowableUtil.addSuppressedAndClear(e, arrayList);
                                throw e;
                            }
                            try {
                                if (!file.isFile() && file.canRead() && !NativeLibraryLoader$NoexecVolumeDetector.access$000(file)) {
                                    logger.info("{} exists but cannot be executed even when execute permissions set; check volume for \"noexec\" flag; use -D{}=[path] to set native working directory separately.", file.getPath(), "io.netty.native.workdir");
                                }
                            } catch (Throwable th3) {
                                arrayList.add(th3);
                                logger.debug("Error checking if {} is on a file store mounted with noexec", file, th3);
                            }
                            ThrowableUtil.addSuppressedAndClear(e, arrayList);
                            throw e;
                            closeQuietly(inputStream);
                            closeQuietly(fileOutputStream);
                            if (fileCreateTempFile != null) {
                                fileCreateTempFile.deleteOnExit();
                            }
                            throw th;
                        } catch (Throwable th4) {
                            th = th4;
                            inputStream = inputStreamOpenStream;
                            closeQuietly(inputStream);
                            closeQuietly(fileOutputStream);
                            if (fileCreateTempFile != null) {
                                fileCreateTempFile.deleteOnExit();
                            }
                            throw th;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        fileOutputStream = null;
                    } catch (UnsatisfiedLinkError e4) {
                        e = e4;
                        fileOutputStream = null;
                    } catch (Throwable th5) {
                        th = th5;
                        fileOutputStream = null;
                    }
                } catch (Exception e5) {
                    e = e5;
                    fileOutputStream = null;
                } catch (UnsatisfiedLinkError e6) {
                    e = e6;
                    inputStreamOpenStream = null;
                    fileOutputStream = null;
                } catch (Throwable th6) {
                    th = th6;
                    fileOutputStream = null;
                    closeQuietly(inputStream);
                    closeQuietly(fileOutputStream);
                    if (fileCreateTempFile != null) {
                        fileCreateTempFile.deleteOnExit();
                    }
                    throw th;
                }
            } catch (Exception e7) {
                e = e7;
                fileCreateTempFile = null;
                fileOutputStream = null;
                UnsatisfiedLinkError unsatisfiedLinkError2 = new UnsatisfiedLinkError("could not load a native library: " + str3);
                unsatisfiedLinkError2.initCause(e);
                ThrowableUtil.addSuppressedAndClear(unsatisfiedLinkError2, arrayList);
                throw unsatisfiedLinkError2;
            } catch (UnsatisfiedLinkError e8) {
                e = e8;
                inputStreamOpenStream = null;
                fileOutputStream = null;
                if (file != null) {
                    ThrowableUtil.addSuppressedAndClear(e, arrayList);
                    throw e;
                }
                if (!file.isFile()) {
                    ThrowableUtil.addSuppressedAndClear(e, arrayList);
                    throw e;
                }
                logger.info("{} exists but cannot be executed even when execute permissions set; check volume for \"noexec\" flag; use -D{}=[path] to set native working directory separately.", file.getPath(), "io.netty.native.workdir");
                ThrowableUtil.addSuppressedAndClear(e, arrayList);
                throw e;
                closeQuietly(inputStream);
                closeQuietly(fileOutputStream);
                if (fileCreateTempFile != null) {
                    fileCreateTempFile.deleteOnExit();
                }
                throw th;
            } catch (Throwable th7) {
                th = th7;
                fileCreateTempFile = null;
                fileOutputStream = null;
                closeQuietly(inputStream);
                closeQuietly(fileOutputStream);
                if (fileCreateTempFile != null) {
                    fileCreateTempFile.deleteOnExit();
                }
                throw th;
            }
            closeQuietly(inputStream);
            closeQuietly(fileOutputStream);
            if (fileCreateTempFile != null) {
                fileCreateTempFile.deleteOnExit();
            }
            throw th;
        }
    }

    public static void loadFirstAvailable(ClassLoader classLoader, String... strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            try {
                load(str, classLoader);
                logger.debug("Loaded library with name '{}'", str);
                return;
            } catch (Throwable th) {
                arrayList.add(th);
            }
        }
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Failed to load any of the given libraries: " + Arrays.toString(strArr));
        ThrowableUtil.addSuppressedAndClear(illegalArgumentException, arrayList);
        throw illegalArgumentException;
    }

    private static void loadLibrary(ClassLoader classLoader, String str, boolean z) {
        try {
            try {
                loadLibraryByHelper(tryToLoadClass(classLoader, NativeLibraryUtil.class), str, z);
                logger.debug("Successfully loaded the library {}", str);
            } catch (NoSuchMethodError e) {
                if (0 != 0) {
                    ThrowableUtil.addSuppressed(e, (Throwable) null);
                }
                rethrowWithMoreDetailsIfPossible(str, e);
            }
        } catch (Exception | UnsatisfiedLinkError e2) {
            try {
                NativeLibraryUtil.loadLibrary(str, z);
                logger.debug("Successfully loaded the library {}", str);
            } catch (UnsatisfiedLinkError e3) {
                ThrowableUtil.addSuppressed(e3, e2);
                throw e3;
            }
        }
    }

    private static void loadLibraryByHelper(Class<?> cls, String str, boolean z) throws UnsatisfiedLinkError {
        Object objDoPrivileged = AccessController.doPrivileged(new NativeLibraryLoader$1(cls, str, z));
        if (objDoPrivileged instanceof Throwable) {
            Throwable th = (Throwable) objDoPrivileged;
            Throwable cause = th.getCause();
            if (cause instanceof UnsatisfiedLinkError) {
                throw ((UnsatisfiedLinkError) cause);
            }
            UnsatisfiedLinkError unsatisfiedLinkError = new UnsatisfiedLinkError(th.getMessage());
            unsatisfiedLinkError.initCause(th);
            throw unsatisfiedLinkError;
        }
    }

    private static void rethrowWithMoreDetailsIfPossible(String str, NoSuchMethodError noSuchMethodError) {
        if (PlatformDependent.javaVersion() < 7) {
            throw noSuchMethodError;
        }
        throw new LinkageError("Possible multiple incompatible native libraries on the classpath for '" + str + "'?", noSuchMethodError);
    }

    private static boolean shouldShadedLibraryIdBePatched(String str) {
        return TRY_TO_PATCH_SHADED_ID && PlatformDependent.isOsx() && !str.isEmpty();
    }

    private static boolean tryExec(String str) {
        try {
            int iWaitFor = Runtime.getRuntime().exec(str).waitFor();
            if (iWaitFor != 0) {
                logger.debug("Execution of '{}' failed: {}", str, Integer.valueOf(iWaitFor));
                return false;
            }
            logger.debug("Execution of '{}' succeed: {}", str, Integer.valueOf(iWaitFor));
            return true;
        } catch (IOException e) {
            logger.info("Execution of '{}' failed.", str, e);
            return false;
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return false;
        } catch (SecurityException e2) {
            logger.error("Execution of '{}' failed.", str, e2);
            return false;
        }
    }

    public static void tryPatchShadedLibraryIdAndSign(File file, String str) {
        if (!new File("/Library/Developer/CommandLineTools").exists()) {
            logger.debug("Can't patch shaded library id as CommandLineTools are not installed. Consider installing CommandLineTools with 'xcode-select --install'");
            return;
        }
        if (tryExec("install_name_tool -id " + new String(generateUniqueId(str.length()), CharsetUtil.UTF_8) + " " + file.getAbsolutePath())) {
            tryExec("codesign -s - " + file.getAbsolutePath());
        }
    }

    private static Class<?> tryToLoadClass(ClassLoader classLoader, Class<?> cls) throws ClassNotFoundException {
        try {
            return Class.forName(cls.getName(), false, classLoader);
        } catch (ClassNotFoundException e) {
            if (classLoader == null) {
                throw e;
            }
            try {
                return (Class) AccessController.doPrivileged(new NativeLibraryLoader$2(classLoader, cls, classToByteArray(cls)));
            } catch (ClassNotFoundException e2) {
                ThrowableUtil.addSuppressed(e2, e);
                throw e2;
            } catch (Error e3) {
                ThrowableUtil.addSuppressed(e3, e);
                throw e3;
            } catch (RuntimeException e4) {
                ThrowableUtil.addSuppressed(e4, e);
                throw e4;
            }
        }
    }
}
