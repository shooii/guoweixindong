package io.netty.util;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public enum ResourceLeakDetector$Level {
    DISABLED,
    SIMPLE,
    ADVANCED,
    PARANOID;

    public static ResourceLeakDetector$Level parseLevel(String str) {
        String strTrim = str.trim();
        for (ResourceLeakDetector$Level resourceLeakDetector$Level : values()) {
            if (strTrim.equalsIgnoreCase(resourceLeakDetector$Level.name()) || strTrim.equals(String.valueOf(resourceLeakDetector$Level.ordinal()))) {
                return resourceLeakDetector$Level;
            }
        }
        return ResourceLeakDetector.access$000();
    }
}
