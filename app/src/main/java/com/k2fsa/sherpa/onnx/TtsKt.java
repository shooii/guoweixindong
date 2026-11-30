package com.k2fsa.sherpa.onnx;

import com.iflytek.sparkchain.utils.Encrypter;
import com.umeng.analytics.pro.bv;
import defpackage.xm5;
import io.netty.channel.internal.ChannelUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class TtsKt {
    /* JADX WARN: Code duplicated, block: B:39:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:42:0x0103  */
    /* JADX WARN: Code duplicated, block: B:43:0x014e  */
    /* JADX WARN: Code duplicated, block: B:56:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:58:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:59:0x0242  */
    /* JADX WARN: Code duplicated, block: B:61:0x0259  */
    /* JADX WARN: Code duplicated, block: B:63:0x02fc  */
    /* JADX WARN: Instruction removed from duplicated block: B:42:0x0103, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:58:0x01ff, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:61:0x0259, please report this as an issue */
    public static final OfflineTtsConfig getOfflineTtsConfig(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Integer num, boolean z, boolean z2, String str11, String str12, String str13, String str14, String str15, String str16, String str17) {
        int i;
        int iIntValue;
        OfflineTtsVitsModelConfig offlineTtsVitsModelConfig;
        OfflineTtsMatchaModelConfig offlineTtsMatchaModelConfig;
        OfflineTtsKokoroModelConfig offlineTtsKokoroModelConfig;
        OfflineTtsKittenModelConfig offlineTtsKittenModelConfig;
        OfflineTtsSupertonicModelConfig offlineTtsSupertonicModelConfig;
        String str18 = str6;
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str18.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
        str10.getClass();
        str11.getClass();
        str12.getClass();
        str13.getClass();
        str14.getClass();
        str15.getClass();
        str16.getClass();
        str17.getClass();
        if (num == null) {
            if (str5.length() > 0) {
                iIntValue = 4;
            } else {
                i = 2;
            }
            if (z2 && str2.length() == 0 && str3.length() == 0) {
                xm5.a("Please specify a TTS model");
                return null;
            }
            if (str2.length() <= 0 && str3.length() > 0) {
                xm5.a("Please specify either a VITS or a Matcha model, but not both");
                return null;
            }
            if (str3.length() <= 0 && str4.length() == 0) {
                xm5.a("Please provide vocoder for Matcha TTS");
                return null;
            }
            if (str2.length() > 0 || str5.length() != 0 || z2) {
                offlineTtsVitsModelConfig = new OfflineTtsVitsModelConfig(null, null, null, null, null, 0.0f, 0.0f, 0.0f, 255, null);
            } else {
                offlineTtsVitsModelConfig = new OfflineTtsVitsModelConfig(str + '/' + str2, str + '/' + str18, str + "/tokens.txt", str7, null, 0.0f, 0.0f, 0.0f, 240, null);
            }
            if (str3.length() > 0) {
                offlineTtsMatchaModelConfig = new OfflineTtsMatchaModelConfig(str + '/' + str3, str4, str + '/' + str18, str + "/tokens.txt", str7, null, 0.0f, 0.0f, 224, null);
            } else {
                offlineTtsMatchaModelConfig = new OfflineTtsMatchaModelConfig(null, null, null, null, null, null, 0.0f, 0.0f, 255, null);
            }
            if (str5.length() > 0 || z || z2) {
                offlineTtsKokoroModelConfig = new OfflineTtsKokoroModelConfig(null, null, null, null, null, null, null, 0.0f, 255, null);
            } else {
                String str19 = str + '/' + str2;
                String str20 = str + '/' + str5;
                String str21 = str + "/tokens.txt";
                if (!nc2.a(str18, "") && !cp4.G(str18, ",", false, 2, (Object) null)) {
                    str18 = str + '/' + str18;
                }
                offlineTtsKokoroModelConfig = new OfflineTtsKokoroModelConfig(str19, str20, str21, str7, str18, null, null, 0.0f, 224, null);
            }
            if (z) {
                offlineTtsKittenModelConfig = new OfflineTtsKittenModelConfig(str + '/' + str2, str + '/' + str5, str + "/tokens.txt", str7, 0.0f, 16, null);
            } else {
                offlineTtsKittenModelConfig = new OfflineTtsKittenModelConfig(null, null, null, null, 0.0f, 31, null);
            }
            if (z2) {
                offlineTtsSupertonicModelConfig = new OfflineTtsSupertonicModelConfig(str + '/' + str11, str + '/' + str12, str + '/' + str13, str + '/' + str14, str + '/' + str15, str + '/' + str16, str + '/' + str17);
            } else {
                offlineTtsSupertonicModelConfig = new OfflineTtsSupertonicModelConfig((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 127, (ts0) null);
            }
            return new OfflineTtsConfig(new OfflineTtsModelConfig(offlineTtsVitsModelConfig, offlineTtsMatchaModelConfig, offlineTtsKokoroModelConfig, null, offlineTtsKittenModelConfig, null, offlineTtsSupertonicModelConfig, i, true, bv.w, 40, null), str9, str10, 0, 0.0f, 24, null);
        }
        iIntValue = num.intValue();
        i = iIntValue;
        if (z2) {
        }
        if (str2.length() <= 0) {
        }
        if (str3.length() <= 0) {
        }
        if (str2.length() > 0) {
            offlineTtsVitsModelConfig = new OfflineTtsVitsModelConfig(null, null, null, null, null, 0.0f, 0.0f, 0.0f, 255, null);
        } else {
            offlineTtsVitsModelConfig = new OfflineTtsVitsModelConfig(null, null, null, null, null, 0.0f, 0.0f, 0.0f, 255, null);
        }
        if (str3.length() > 0) {
            offlineTtsMatchaModelConfig = new OfflineTtsMatchaModelConfig(str + '/' + str3, str4, str + '/' + str18, str + "/tokens.txt", str7, null, 0.0f, 0.0f, 224, null);
        } else {
            offlineTtsMatchaModelConfig = new OfflineTtsMatchaModelConfig(null, null, null, null, null, null, 0.0f, 0.0f, 255, null);
        }
        if (str5.length() > 0) {
            offlineTtsKokoroModelConfig = new OfflineTtsKokoroModelConfig(null, null, null, null, null, null, null, 0.0f, 255, null);
        } else {
            offlineTtsKokoroModelConfig = new OfflineTtsKokoroModelConfig(null, null, null, null, null, null, null, 0.0f, 255, null);
        }
        if (z) {
            offlineTtsKittenModelConfig = new OfflineTtsKittenModelConfig(str + '/' + str2, str + '/' + str5, str + "/tokens.txt", str7, 0.0f, 16, null);
        } else {
            offlineTtsKittenModelConfig = new OfflineTtsKittenModelConfig(null, null, null, null, 0.0f, 31, null);
        }
        if (z2) {
            offlineTtsSupertonicModelConfig = new OfflineTtsSupertonicModelConfig(str + '/' + str11, str + '/' + str12, str + '/' + str13, str + '/' + str14, str + '/' + str15, str + '/' + str16, str + '/' + str17);
        } else {
            offlineTtsSupertonicModelConfig = new OfflineTtsSupertonicModelConfig((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 127, (ts0) null);
        }
        return new OfflineTtsConfig(new OfflineTtsModelConfig(offlineTtsVitsModelConfig, offlineTtsMatchaModelConfig, offlineTtsKokoroModelConfig, null, offlineTtsKittenModelConfig, null, offlineTtsSupertonicModelConfig, i, true, bv.w, 40, null), str9, str10, 0, 0.0f, 24, null);
    }

    public static /* synthetic */ OfflineTtsConfig getOfflineTtsConfig$default(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Integer num, boolean z, boolean z2, String str11, String str12, String str13, String str14, String str15, String str16, String str17, int i, Object obj) {
        return getOfflineTtsConfig(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, (i & Encrypter.BUFFER_SIZE) != 0 ? null : num, (i & 2048) != 0 ? false : z, (i & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0 ? false : z2, (i & 8192) != 0 ? "" : str11, (i & 16384) != 0 ? "" : str12, (32768 & i) != 0 ? "" : str13, (65536 & i) != 0 ? "" : str14, (131072 & i) != 0 ? "" : str15, (262144 & i) != 0 ? "" : str16, (i & 524288) != 0 ? "" : str17);
    }
}
