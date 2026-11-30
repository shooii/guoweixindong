package com.bluetrum.devicemanager.cmd.request;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class KeyRequest extends TlvRequest {
    public static final byte KEY_FUNCTION_ANC_MODE = 9;
    public static final byte KEY_FUNCTION_ASSISTANT = 2;
    public static final byte KEY_FUNCTION_GAME_MODE = 8;
    public static final byte KEY_FUNCTION_NEXT = 4;
    public static final byte KEY_FUNCTION_NONE = 0;
    public static final byte KEY_FUNCTION_PLAY_PAUSE = 7;
    public static final byte KEY_FUNCTION_PREVIOUS = 3;
    public static final byte KEY_FUNCTION_RECALL = 1;
    public static final byte KEY_FUNCTION_VOLUME_DOWN = 6;
    public static final byte KEY_FUNCTION_VOLUME_UP = 5;
    public static final byte KEY_LEFT_DOUBLE_TAP = 3;
    public static final byte KEY_LEFT_LONG_PRESS = 7;
    public static final byte KEY_LEFT_SINGLE_TAP = 1;
    public static final byte KEY_LEFT_TRIPLE_TAP = 5;
    public static final byte KEY_RIGHT_DOUBLE_TAP = 4;
    public static final byte KEY_RIGHT_LONG_PRESS = 8;
    public static final byte KEY_RIGHT_SINGLE_TAP = 2;
    public static final byte KEY_RIGHT_TRIPLE_TAP = 6;
    public static final byte KEY_TOUCH_SENSITIVE_HIGH = 2;
    public static final byte KEY_TOUCH_SENSITIVE_LOW = 1;
    public static final byte KEY_TOUCH_SENSITIVE_NORMAL = 0;
    public final byte d;
    public final byte e;

    public KeyRequest(byte b, byte b2) {
        super((byte) 34);
        this.d = b;
        this.e = b2;
        generatePayload();
    }

    public static KeyRequest LeftDoubleTapKeyRequest(byte b) {
        return new KeyRequest((byte) 3, b);
    }

    public static KeyRequest LeftLongPressKeyRequest(byte b) {
        return new KeyRequest((byte) 7, b);
    }

    public static KeyRequest LeftSingleTapKeyRequest(byte b) {
        return new KeyRequest((byte) 1, b);
    }

    public static KeyRequest LeftTripleTapKeyRequest(byte b) {
        return new KeyRequest((byte) 5, b);
    }

    public static KeyRequest RightDoubleTapKeyRequest(byte b) {
        return new KeyRequest((byte) 4, b);
    }

    public static KeyRequest RightSingleTapKeyRequest(byte b) {
        return new KeyRequest((byte) 2, b);
    }

    public static KeyRequest RightTripleTapKeyRequest(byte b) {
        return new KeyRequest((byte) 6, b);
    }

    public static KeyRequest rightLongPressKeyRequest(byte b) {
        return new KeyRequest((byte) 8, b);
    }

    public byte getKeyFunction() {
        return this.e;
    }

    public byte getKeyType() {
        return this.d;
    }

    public byte[] getPayload() {
        return getPreGeneratedPayload();
    }

    @Override // com.bluetrum.devicemanager.cmd.request.TlvRequest
    public Map<Byte, Object> getTlvObjectMap() {
        return new c(this);
    }
}
