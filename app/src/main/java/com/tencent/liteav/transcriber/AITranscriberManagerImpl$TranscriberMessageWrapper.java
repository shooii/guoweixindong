package com.tencent.liteav.transcriber;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AITranscriberManagerImpl$TranscriberMessageWrapper {
    public static AITranscriberManager$TranscriberMessage constructor() {
        return new AITranscriberManager$TranscriberMessage();
    }

    public static void putTranslationText(AITranscriberManager$TranscriberMessage aITranscriberManager$TranscriberMessage, String str, String str2) {
        Map map = aITranscriberManager$TranscriberMessage.translationTexts;
        if (map == null) {
            map = new HashMap();
            aITranscriberManager$TranscriberMessage.translationTexts = map;
        }
        map.put(str, str2);
    }

    public static void setIsCompleted(AITranscriberManager$TranscriberMessage aITranscriberManager$TranscriberMessage, boolean z) {
        aITranscriberManager$TranscriberMessage.isCompleted = z;
    }

    public static void setSegmentId(AITranscriberManager$TranscriberMessage aITranscriberManager$TranscriberMessage, String str) {
        aITranscriberManager$TranscriberMessage.segmentId = str;
    }

    public static void setSourceText(AITranscriberManager$TranscriberMessage aITranscriberManager$TranscriberMessage, String str) {
        aITranscriberManager$TranscriberMessage.sourceText = str;
    }

    public static void setSpeakerUserId(AITranscriberManager$TranscriberMessage aITranscriberManager$TranscriberMessage, String str) {
        aITranscriberManager$TranscriberMessage.speakerUserId = str;
    }

    public static void setTimestamp(AITranscriberManager$TranscriberMessage aITranscriberManager$TranscriberMessage, long j) {
        aITranscriberManager$TranscriberMessage.timestamp = j;
    }
}
