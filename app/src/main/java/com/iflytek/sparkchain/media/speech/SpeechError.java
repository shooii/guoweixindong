package com.iflytek.sparkchain.media.speech;

import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.iflytek.sparkchain.utils.log.LogUtil;
import defpackage.cj5;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SpeechError extends Exception {
    protected static final int TIP_ENGINE_NOT_INSTALLED = 29;
    public static final int TIP_ERROR_ALREADY_EXIST = 66;
    protected static final int TIP_ERROR_AUDIO_RECORD = 9;
    public static final int TIP_ERROR_AUTHID_NOT_AVAILABLE = 71;
    protected static final int TIP_ERROR_BROWSER_NOT_INSTALLED = 26;
    protected static final int TIP_ERROR_CLIENT = 8;
    protected static final int TIP_ERROR_EMPTY_UTTERANCE = 13;
    protected static final int TIP_ERROR_ENGINE_INIT_FAIL = 28;
    protected static final int TIP_ERROR_EXIST_UNLISTED_WORD = 42;
    protected static final int TIP_ERROR_FACE_IMAGE_FULL_LEFT = 44;
    protected static final int TIP_ERROR_FACE_IMAGE_FULL_RIGHT = 45;
    protected static final int TIP_ERROR_FACE_INVALID_MODEL = 51;
    protected static final int TIP_ERROR_FACE_OCCULTATION = 50;
    protected static final int TIP_ERROR_FILE_ACCESS = 14;
    protected static final int TIP_ERROR_FUSION_ENOUGH_DATA = 54;
    protected static final int TIP_ERROR_FUSION_INVALID_INPUT_TYPE = 52;
    protected static final int TIP_ERROR_FUSION_NO_ENOUGH_DATA = 53;
    public static final int TIP_ERROR_GROUP_EMPTY = 68;
    protected static final int TIP_ERROR_ILLUMINATION = 49;
    protected static final int TIP_ERROR_IMAGE_CLOCKWISE_WHIRL = 46;
    protected static final int TIP_ERROR_IMAGE_COUNTET_CLOCKWISE_WHIRL = 47;
    protected static final int TIP_ERROR_INSUFFICIENT_PERMISSIONS = 4;
    protected static final int TIP_ERROR_INTERRUPT = 27;
    protected static final int TIP_ERROR_INVALID_DATA = 20;
    protected static final int TIP_ERROR_INVALID_ENCODING = 12;
    protected static final int TIP_ERROR_INVALID_GRAMMAR = 21;
    protected static final int TIP_ERROR_INVALID_LOCAL_RESOURCE = 22;
    protected static final int TIP_ERROR_INVALID_PARAM = 7;
    protected static final int TIP_ERROR_INVALID_RESULT = 5;
    protected static final int TIP_ERROR_IN_USE = 19;
    public static final int TIP_ERROR_IVP_EXTRA_RGN_SOPPORT = 56;
    public static final int TIP_ERROR_IVP_GENERAL = 55;
    public static final int TIP_ERROR_IVP_MUCH_NOISE = 58;
    public static final int TIP_ERROR_IVP_NO_ENOUGH_AUDIO = 63;
    public static final int TIP_ERROR_IVP_TEXT_NOT_MATCH = 62;
    public static final int TIP_ERROR_IVP_TOO_LOW = 59;
    public static final int TIP_ERROR_IVP_TRUNCATED = 57;
    public static final int TIP_ERROR_IVP_UTTER_TOO_SHORT = 61;
    public static final int TIP_ERROR_IVP_ZERO_AUDIO = 60;
    protected static final int TIP_ERROR_LOGIN = 18;
    protected static final int TIP_ERROR_LOGIN_INVALID_PWD = 24;
    protected static final int TIP_ERROR_LOGIN_INVALID_USER = 23;
    protected static final int TIP_ERROR_MEMORY_WRANING = 16;
    public static final int TIP_ERROR_MODEL_IS_CREATING = 65;
    public static final int TIP_ERROR_MODEL_NOT_FOUND = 64;
    protected static final int TIP_ERROR_NET_EXPECTION = 3;
    protected static final int TIP_ERROR_NOISY_OR_SHORT_AUDIO = 36;
    protected static final int TIP_ERROR_NOT_FACE_IMAGE = 43;
    protected static final int TIP_ERROR_NOT_PAPER_DATA = 37;
    protected static final int TIP_ERROR_NO_CONTENT = 34;
    public static final int TIP_ERROR_NO_GROUP = 67;
    protected static final int TIP_ERROR_NO_MATCH = 10;
    protected static final int TIP_ERROR_NO_PICTURE = 33;
    public static final int TIP_ERROR_NO_USER = 69;
    protected static final int TIP_ERROR_OTHER_DATA_EXCEPTION = 40;
    public static final int TIP_ERROR_OVERFLOW_IN_GROUP = 70;
    protected static final int TIP_ERROR_PERMISSION_DENIED = 25;
    protected static final int TIP_ERROR_PLAY_MEDIA = 15;
    protected static final int TIP_ERROR_SERVER_CONNECT = 6;
    protected static final int TIP_ERROR_SILENT_OR_LOW_VOLUME = 35;
    protected static final int TIP_ERROR_SPEECH_TIMEOUT = 11;
    protected static final int TIP_ERROR_TEXT_OVERFLOW = 17;
    protected static final int TIP_ERROR_VALID_IMAGE_SIZE = 48;
    protected static final int TIP_ERROR_WRONG_AUDIO_FORMAT = 39;
    protected static final int TIP_ERROR_WRONG_PAPER_CONTENT = 38;
    protected static final int TIP_ERROR_WRONG_PAPER_FORMAT = 41;
    protected static final int TIP_INVALID_AUTHORIZATION = 32;
    protected static final int TIP_LOCAL_ENGINE_ERROR = 30;
    protected static final int TIP_NO_NETWORK = 1;
    protected static final int TIP_RESULT_TIMEOUT = 2;
    protected static final int TIP_SCRIPT_ERROR = 31;
    private static final long serialVersionUID = 4434424251478985596L;
    private String mDescription;
    private int mErrorCode;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:113:0x0112  */
    /* JADX WARN: Code duplicated, block: B:128:0x014d  */
    /* JADX WARN: Code duplicated, block: B:143:0x016e  */
    /* JADX WARN: Code duplicated, block: B:155:0x0188  */
    /* JADX WARN: Code duplicated, block: B:54:0x0080  */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0117, code lost:
    
        if (r7 == 11503) goto L116;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public SpeechError(int i) {
        this.mDescription = "";
        this.mErrorCode = i;
        int i2 = 7;
        int i3 = 64;
        int i4 = 3;
        if (i < 20001) {
            if (i == 10118) {
                i2 = 11;
            } else if (10106 == i || 10107 == i || 10124 == i) {
                LogUtil.d("sdk errorcode", this.mErrorCode + "");
            } else if (i == 10110) {
                i2 = 32;
            } else if (i == 10111) {
                i2 = 28;
            } else if (i >= 10200 && i < 10300) {
                i2 = 3;
            } else if (i == 10117 || i == 10101) {
                i2 = 16;
            } else if (i == 10113) {
                i2 = 17;
            } else if (i == 10116) {
                i2 = 64;
            } else if (i == 10121) {
                i2 = 66;
            } else if (i >= 10400 && i <= 10407) {
                i2 = 18;
            } else if (i < 11000 || i >= 11099) {
                if (i == 10129) {
                    i2 = 19;
                } else if (i == 10109) {
                    i2 = 20;
                } else if (i == 10702) {
                    i2 = 21;
                } else if (i >= 10500 && i < 10600) {
                    i2 = TIP_ERROR_INVALID_LOCAL_RESOURCE;
                } else if (i >= 11200 && i <= 11250) {
                    i2 = 25;
                } else if ((i >= 14000 && i <= 14006) || (i >= 16000 && i <= 16006)) {
                    i2 = 31;
                } else if (11401 == i) {
                    i2 = TIP_ERROR_SILENT_OR_LOW_VOLUME;
                } else if (11402 == i) {
                    i2 = TIP_ERROR_NOISY_OR_SHORT_AUDIO;
                } else if (11403 == i) {
                    i2 = TIP_ERROR_NOT_PAPER_DATA;
                } else if (11404 == i) {
                    i2 = TIP_ERROR_WRONG_PAPER_CONTENT;
                } else if (11405 == i) {
                    i2 = TIP_ERROR_WRONG_AUDIO_FORMAT;
                } else if (11406 == i) {
                    i2 = 40;
                } else if (11407 == i) {
                    i2 = TIP_ERROR_WRONG_PAPER_FORMAT;
                } else if (11408 == i) {
                    i2 = TIP_ERROR_EXIST_UNLISTED_WORD;
                } else if (i == 11501) {
                    i2 = 65;
                } else if (i == 11502) {
                    i2 = 64;
                }
            } else if (i == 11005) {
                i2 = TIP_ERROR_LOGIN_INVALID_USER;
            } else if (i == 11006) {
                i2 = TIP_ERROR_LOGIN_INVALID_PWD;
            } else {
                i2 = 18;
            }
            i4 = i2;
        } else if (i < 30000) {
            if (i == 20001) {
                i2 = 1;
            } else if (i == 20002) {
                i2 = 2;
            } else if (i == 20003) {
                i2 = 3;
            } else if (i == 20004) {
                i2 = 5;
            } else if (i == 20005) {
                i2 = 10;
            } else if (i == 20006) {
                i2 = 9;
            } else if (i == 20007) {
                i2 = 12;
            } else if (i == 20008) {
                i2 = 11;
            } else if (i == 20009) {
                i2 = 13;
            } else if (i == 20010) {
                i2 = 14;
            } else if (i != 20012) {
                if (i == 21003) {
                    i2 = 28;
                } else {
                    i2 = (i == 21002 || i == 21001) ? 29 : i == 26001 ? 71 : 30;
                }
            }
            i4 = i2;
        }
        int i5 = this.mErrorCode;
        if (i5 != 10031) {
            if (i5 != 11610) {
                switch (i5) {
                    case ErrorCode.MSP_ERROR_GROUP_EMPTY /* 10141 */:
                        i3 = 68;
                        break;
                    case ErrorCode.MSP_ERROR_NO_USER /* 10142 */:
                        i3 = 69;
                        break;
                    case ErrorCode.MSP_ERROR_NO_GROUP /* 10143 */:
                        i3 = 67;
                        break;
                    case ErrorCode.MSP_ERROR_OVERFLOW_IN_GROUP /* 10144 */:
                        i3 = 70;
                        break;
                    default:
                        switch (i5) {
                            case ErrorCode.MSP_ERROR_IVP_GENERAL /* 11600 */:
                                i3 = 55;
                                break;
                            case ErrorCode.MSP_ERROR_IVP_EXTRA_RGN_SOPPORT /* 11601 */:
                                i3 = 56;
                                break;
                            case ErrorCode.MSP_ERROR_IVP_TRUNCATED /* 11602 */:
                                i3 = 57;
                                break;
                            case ErrorCode.MSP_ERROR_IVP_MUCH_NOISE /* 11603 */:
                                i3 = 58;
                                break;
                            case ErrorCode.MSP_ERROR_IVP_TOO_LOW /* 11604 */:
                                i3 = 59;
                                break;
                            case ErrorCode.MSP_ERROR_IVP_ZERO_AUDIO /* 11605 */:
                                i3 = 60;
                                break;
                            case ErrorCode.MSP_ERROR_IVP_UTTER_TOO_SHORT /* 11606 */:
                                i3 = 61;
                                break;
                            case ErrorCode.MSP_ERROR_IVP_TEXT_NOT_MATCH /* 11607 */:
                                i3 = 62;
                                break;
                            case ErrorCode.MSP_ERROR_IVP_NO_ENOUGH_AUDIO /* 11608 */:
                                i3 = 63;
                                break;
                            default:
                                switch (i5) {
                                    case ErrorCode.MSP_ERROR_IFR_NOT_FACE_IMAGE /* 11700 */:
                                        i3 = TIP_ERROR_NOT_FACE_IMAGE;
                                        break;
                                    case ErrorCode.MSP_ERROR_FACE_IMAGE_FULL_LEFT /* 11701 */:
                                        i3 = TIP_ERROR_FACE_IMAGE_FULL_LEFT;
                                        break;
                                    case ErrorCode.MSP_ERROR_FACE_IMAGE_FULL_RIGHT /* 11702 */:
                                        i3 = TIP_ERROR_FACE_IMAGE_FULL_RIGHT;
                                        break;
                                    case ErrorCode.MSP_ERROR_IMAGE_CLOCKWISE_WHIRL /* 11703 */:
                                        i3 = TIP_ERROR_IMAGE_CLOCKWISE_WHIRL;
                                        break;
                                    case ErrorCode.MSP_ERROR_IMAGE_COUNTET_CLOCKWISE_WHIRL /* 11704 */:
                                        i3 = TIP_ERROR_IMAGE_COUNTET_CLOCKWISE_WHIRL;
                                        break;
                                    case ErrorCode.MSP_ERROR_VALID_IMAGE_SIZE /* 11705 */:
                                        i3 = TIP_ERROR_VALID_IMAGE_SIZE;
                                        break;
                                    case ErrorCode.MSP_ERROR_ILLUMINATION /* 11706 */:
                                        i3 = TIP_ERROR_ILLUMINATION;
                                        break;
                                    case ErrorCode.MSP_ERROR_FACE_OCCULTATION /* 11707 */:
                                        i3 = 50;
                                        break;
                                    case ErrorCode.MSP_ERROR_FACE_INVALID_MODEL /* 11708 */:
                                        i3 = TIP_ERROR_FACE_INVALID_MODEL;
                                        break;
                                    case ErrorCode.MSP_ERROR_FUSION_INVALID_INPUT_TYPE /* 11709 */:
                                        i3 = 52;
                                        break;
                                    case ErrorCode.MSP_ERROR_FUSION_NO_ENOUGH_DATA /* 11710 */:
                                        i3 = TIP_ERROR_FUSION_NO_ENOUGH_DATA;
                                        break;
                                    case ErrorCode.MSP_ERROR_FUSION_ENOUGH_DATA /* 11711 */:
                                        i3 = 54;
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            this.mDescription = cj5.a(i4);
        }
        i3 = 65;
        i4 = i3;
        this.mDescription = cj5.a(i4);
    }

    public int getErrorCode() {
        return this.mErrorCode;
    }

    public String getErrorDescription() {
        return this.mDescription;
    }

    public String getHtmlDescription(boolean z) {
        String str = this.mDescription + "...";
        if (!z) {
            return str;
        }
        return (str.concat("<br>(") + cj5.b(0) + ":") + this.mErrorCode + ")";
    }

    public String getPlainDescription(boolean z) {
        String str = this.mDescription;
        if (!z) {
            return str;
        }
        return ((str + ".") + "(" + cj5.b(0) + ":") + this.mErrorCode + ")";
    }

    @Override // java.lang.Throwable
    public String toString() {
        return getPlainDescription(true);
    }

    public SpeechError(int i, String str) {
        this(i);
    }

    public SpeechError(Exception exc) {
        this.mDescription = "";
        this.mErrorCode = ErrorCode.ERROR_UNKNOWN;
        this.mDescription = exc.toString();
    }

    public SpeechError(Throwable th, int i) {
        this(i);
        initCause(th);
    }
}
