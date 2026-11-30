package com.bluetrum.devicemanager.cmd;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface Command {
    public static final byte COMMAND_ANC = 53;

    @Deprecated
    public static final byte COMMAND_ANC_GAIN = 48;

    @Deprecated
    public static final byte COMMAND_ANC_MODE = 44;
    public static final byte COMMAND_ANTI_WIND_NOISE = -16;
    public static final byte COMMAND_AUTO_ANSWER = 43;
    public static final byte COMMAND_AUTO_SHUTDOWN = 35;
    public static final byte COMMAND_BASS_ENGINE = 54;
    public static final byte COMMAND_BLUETOOTH_NAME = 45;
    public static final byte COMMAND_CLEAR_PAIR_RECORD = 47;
    public static final byte COMMAND_DEVICE_INFO = 39;
    public static final byte COMMAND_EQ = 32;
    public static final byte COMMAND_FACTORY_RESET = 36;
    public static final byte COMMAND_FIND_DEVICE = 42;
    public static final byte COMMAND_GESTURE_DISABLED = 63;
    public static final byte COMMAND_GESTURE_SPECIFIC_SCENE = 64;
    public static final byte COMMAND_GESTURE_SPECIFIC_SCENE_REPORT = 65;
    public static final byte COMMAND_IN_EAR_DETECT = 38;
    public static final byte COMMAND_KEY = 34;
    public static final byte COMMAND_LANGUAGE = 41;
    public static final byte COMMAND_LED_MODE = 46;
    public static final byte COMMAND_LE_AUDIO_BIS_SELECT = 56;
    public static final byte COMMAND_LE_AUDIO_BIS_STATUS = 55;
    public static final byte COMMAND_MULTIPOINT = 51;
    public static final byte COMMAND_MUSIC_CONTROL = 33;
    public static final byte COMMAND_NOTIFY = 40;
    public static final byte COMMAND_OPUS_STATE = 59;
    public static final byte COMMAND_RECORD_STATE = 60;
    public static final byte COMMAND_SOUND_EFFECT_3D = 50;
    public static final byte COMMAND_SPATIAL_AUDIO_MODE = 50;

    @Deprecated
    public static final byte COMMAND_TRANSPARENCY_GAIN = 49;
    public static final byte COMMAND_TYPE_NOTIFY = 3;
    public static final byte COMMAND_TYPE_REQUEST = 1;
    public static final byte COMMAND_TYPE_RESPONSE = 2;
    public static final byte COMMAND_VOICE_RECOGNITION = 52;
    public static final byte COMMAND_WORK_MODE = 37;
    public static final byte INFO_ALL_EQ_SETTINGS = 21;
    public static final byte INFO_ANC_FADE_STATUS = 29;
    public static final byte INFO_ANC_GAIN = 17;
    public static final byte INFO_ANC_GAIN_NUM = 19;
    public static final byte INFO_ANC_MODE = 12;
    public static final byte INFO_ANTI_WIND_NOISE = -16;
    public static final byte INFO_AUTO_ANSWER = 11;
    public static final byte INFO_BASS_ENGINE_RANGE = 32;
    public static final byte INFO_BASS_ENGINE_STATUS = 30;
    public static final byte INFO_BASS_ENGINE_VALUE = 31;
    public static final byte INFO_BLUETOOTH_NAME = 3;
    public static final byte INFO_DEVICE_CAPABILITIES = -2;
    public static final byte INFO_DEVICE_POWER = 1;
    public static final byte INFO_DEVICE_PROFILE = -6;
    public static final byte INFO_DEVICE_VOLUME = 6;
    public static final byte INFO_EQ_SETTING = 4;
    public static final byte INFO_FIRMWARE_VERSION = 2;
    public static final byte INFO_FW_CHECKSUM = 16;
    public static final byte INFO_IN_EAR_STATUS = 9;
    public static final byte INFO_IS_TWS = 13;
    public static final byte INFO_KEY_SETTINGS = 5;
    public static final byte INFO_LANGUAGE_SETTING = 10;
    public static final byte INFO_LED_SWITCH = 15;
    public static final byte INFO_MAIN_SIDE = 22;
    public static final byte INFO_MAX_PACKET_SIZE = -1;
    public static final byte INFO_MULTIPOINT_INFO = 26;
    public static final byte INFO_MULTIPOINT_STATUS = 25;
    public static final byte INFO_PLAY_STATE = 7;
    public static final byte INFO_PRODUCT_COLOR = 23;
    public static final byte INFO_SOUND_EFFECT_3D = 24;
    public static final byte INFO_SPATIAL_AUDIO_MODE = 24;
    public static final byte INFO_TRANSPARENCY_GAIN = 18;
    public static final byte INFO_TRANSPARENCY_GAIN_NUM = 20;
    public static final byte INFO_TWS_CONNECTED = 14;
    public static final byte INFO_VOICE_RECOGNITION = 28;
    public static final byte INFO_WORK_MODE = 8;
    public static final byte NOTIFICATION_ANC_GAIN = 17;
    public static final byte NOTIFICATION_ANC_MODE = 12;
    public static final byte NOTIFICATION_ANTI_WIND_NOISE = -16;
    public static final byte NOTIFICATION_BASS_ENGINE_STATUS = 30;
    public static final byte NOTIFICATION_DEVICE_POWER = 1;
    public static final byte NOTIFICATION_DEVICE_VOLUME = 6;
    public static final byte NOTIFICATION_EQ_SETTING = 4;
    public static final byte NOTIFICATION_IN_EAR_STATUS = 9;
    public static final byte NOTIFICATION_KEY_SETTINGS = 5;
    public static final byte NOTIFICATION_LANGUAGE_SETTING = 10;
    public static final byte NOTIFICATION_LED_SWITCH = 15;
    public static final byte NOTIFICATION_LE_AUDIO_BIS_ADD = 33;
    public static final byte NOTIFICATION_LE_AUDIO_BIS_DELETE = 34;
    public static final byte NOTIFICATION_MAIN_SIDE = 22;
    public static final byte NOTIFICATION_MULTIPOINT_EVENT = 27;
    public static final byte NOTIFICATION_MULTIPOINT_INFO = 26;
    public static final byte NOTIFICATION_MULTIPOINT_STATUS = 25;
    public static final byte NOTIFICATION_PLAY_STATE = 7;
    public static final byte NOTIFICATION_SOUND_EFFECT_3D = 24;
    public static final byte NOTIFICATION_SPATIAL_AUDIO_MODE = 24;
    public static final byte NOTIFICATION_TRANSPARENCY_GAIN = 18;
    public static final byte NOTIFICATION_TWS_CONNECTED = 14;
    public static final byte NOTIFICATION_VOICE_RECOGNITION = 28;
    public static final byte NOTIFICATION_WORK_MODE = 8;

    byte getCommand();

    byte getCommandType();

    byte[] getPayload();
}
