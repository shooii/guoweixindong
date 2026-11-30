package com.bluetrum.devicemanager.models;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class DeviceCapacities {
    public static final int DEVICE_CAPACITY_SPATIAL_AUDIO = 2;
    public static final int DEVICE_CAPACITY_SUPPORT_ANC = 8;
    public static final int DEVICE_CAPACITY_SUPPORT_ANTI_WIND_NOISE = 64;
    public static final int DEVICE_CAPACITY_SUPPORT_BASS_ENGINE = 32;
    public static final int DEVICE_CAPACITY_SUPPORT_LE_AUDIO_BIS = 64;
    public static final int DEVICE_CAPACITY_SUPPORT_MULTIPOINT = 4;
    public static final int DEVICE_CAPACITY_SUPPORT_SOUND_EFFECT_3D = 2;
    public static final int DEVICE_CAPACITY_SUPPORT_TWS = 1;
    public static final int DEVICE_CAPACITY_SUPPORT_VOICE_RECOGNITION = 16;
    public final int a;

    public DeviceCapacities(int i) {
        this.a = i;
    }

    public boolean supportAnc() {
        return (this.a & 8) != 0;
    }

    public boolean supportAntiWindNoise() {
        return (this.a & 64) != 0;
    }

    public boolean supportBassEngine() {
        return (this.a & 32) != 0;
    }

    public boolean supportLeAudioBis() {
        return (this.a & 64) != 0;
    }

    public boolean supportMultipoint() {
        return (this.a & 4) != 0;
    }

    public boolean supportSoundEffect3d() {
        return (this.a & 2) != 0;
    }

    public boolean supportSpatialAudio() {
        return (this.a & 2) != 0;
    }

    public boolean supportTws() {
        return (this.a & 1) != 0;
    }

    public boolean supportVoiceRecognition() {
        return (this.a & 16) != 0;
    }
}
