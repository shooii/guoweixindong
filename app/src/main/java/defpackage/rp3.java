package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class rp3 extends IOException {
    public final boolean contentIsMalformed;
    public final int dataType;

    public rp3(String str, Throwable th, boolean z, int i) {
        super(str, th);
        this.contentIsMalformed = z;
        this.dataType = i;
    }

    public static rp3 createForMalformedContainer(String str, Throwable th) {
        return new rp3(str, th, true, 1);
    }

    public static rp3 createForMalformedDataOfUnknownType(String str, Throwable th) {
        return new rp3(str, th, true, 0);
    }

    public static rp3 createForMalformedManifest(String str, Throwable th) {
        return new rp3(str, th, true, 4);
    }

    public static rp3 createForManifestWithUnsupportedFeature(String str, Throwable th) {
        return new rp3(str, th, false, 4);
    }

    public static rp3 createForUnsupportedContainerFeature(String str) {
        return new rp3(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        return (message != null ? message.concat(" ") : "") + "{contentIsMalformed=" + this.contentIsMalformed + ", dataType=" + this.dataType + "}";
    }
}
