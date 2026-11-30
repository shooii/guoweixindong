package okhttp3.internal.platform;

import defpackage.if0;
import defpackage.nc2;
import defpackage.ts0;
import java.security.Security;
import java.util.ArrayList;
import java.util.List;
import okhttp3.Protocol;
import okhttp3.internal.platform.android.AndroidLog;
import okio.Buffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Platform$Companion {
    public /* synthetic */ Platform$Companion(ts0 ts0Var) {
        this();
    }

    public static final /* synthetic */ Platform access$findPlatform(Platform$Companion platform$Companion) {
        return platform$Companion.findPlatform();
    }

    private final Platform findAndroidPlatform() {
        AndroidLog.INSTANCE.enable();
        Platform platformBuildIfSupported = Android10Platform.Companion.buildIfSupported();
        if (platformBuildIfSupported != null) {
            return platformBuildIfSupported;
        }
        Platform platformBuildIfSupported2 = AndroidPlatform.Companion.buildIfSupported();
        platformBuildIfSupported2.getClass();
        return platformBuildIfSupported2;
    }

    private final Platform findJvmPlatform() {
        OpenJSSEPlatform openJSSEPlatformBuildIfSupported;
        BouncyCastlePlatform bouncyCastlePlatformBuildIfSupported;
        ConscryptPlatform conscryptPlatformBuildIfSupported;
        if (isConscryptPreferred() && (conscryptPlatformBuildIfSupported = ConscryptPlatform.Companion.buildIfSupported()) != null) {
            return conscryptPlatformBuildIfSupported;
        }
        if (isBouncyCastlePreferred() && (bouncyCastlePlatformBuildIfSupported = BouncyCastlePlatform.Companion.buildIfSupported()) != null) {
            return bouncyCastlePlatformBuildIfSupported;
        }
        if (isOpenJSSEPreferred() && (openJSSEPlatformBuildIfSupported = OpenJSSEPlatform.Companion.buildIfSupported()) != null) {
            return openJSSEPlatformBuildIfSupported;
        }
        Jdk9Platform jdk9PlatformBuildIfSupported = Jdk9Platform.Companion.buildIfSupported();
        if (jdk9PlatformBuildIfSupported != null) {
            return jdk9PlatformBuildIfSupported;
        }
        Platform platformBuildIfSupported = Jdk8WithJettyBootPlatform.Companion.buildIfSupported();
        return platformBuildIfSupported != null ? platformBuildIfSupported : new Platform();
    }

    private final Platform findPlatform() {
        return isAndroid() ? findAndroidPlatform() : findJvmPlatform();
    }

    private final boolean isBouncyCastlePreferred() {
        return nc2.a("BC", Security.getProviders()[0].getName());
    }

    private final boolean isConscryptPreferred() {
        return nc2.a("Conscrypt", Security.getProviders()[0].getName());
    }

    private final boolean isOpenJSSEPreferred() {
        return nc2.a("OpenJSSE", Security.getProviders()[0].getName());
    }

    public static /* synthetic */ void resetForTests$default(Platform$Companion platform$Companion, Platform platform, int i, Object obj) {
        if ((i & 1) != 0) {
            platform = platform$Companion.findPlatform();
        }
        platform$Companion.resetForTests(platform);
    }

    public final List<String> alpnProtocolNames(List<? extends Protocol> list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Protocol) obj) != Protocol.HTTP_1_0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(if0.u(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList2.add(((Protocol) obj2).toString());
        }
        return arrayList2;
    }

    public final byte[] concatLengthPrefixed(List<? extends Protocol> list) {
        list.getClass();
        Buffer buffer = new Buffer();
        for (String str : alpnProtocolNames(list)) {
            buffer.writeByte(str.length());
            buffer.writeUtf8(str);
        }
        return buffer.readByteArray();
    }

    public final Platform get() {
        return Platform.access$getPlatform$cp();
    }

    public final boolean isAndroid() {
        return nc2.a("Dalvik", System.getProperty("java.vm.name"));
    }

    public final void resetForTests(Platform platform) {
        platform.getClass();
        Platform.access$setPlatform$cp(platform);
    }

    private Platform$Companion() {
    }
}
