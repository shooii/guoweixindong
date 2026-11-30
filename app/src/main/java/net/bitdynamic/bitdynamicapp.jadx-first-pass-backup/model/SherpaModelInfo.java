package net.bitdynamic.bitdynamicapp.model;

import defpackage.*;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SherpaModelInfo implements Serializable {
    public static final int OFFLINE = 0;
    public static final int OFFLINE_QWEN3 = 5;
    public static final int ONLINE = 1;
    public static final int ONLINE_KROKO = 2;
    public static final int ONLINE_NEMOTRON = 0;
    public static final int TTS_KOKORO = 2;
    public static final int TTS_MATCHA = 1;
    public static final int TTS_SUPERTONIC = 0;
    private String name;
    private String path;
    private int recognizerType = 0;
    private int modelType = 0;

    public int getModelType() {
        return this.modelType;
    }

    public String getName() {
        return this.name;
    }

    public String getPath() {
        return this.path;
    }

    public int getRecognizerType() {
        return this.recognizerType;
    }

    public void setModelType(int i) {
        this.modelType = i;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public void setRecognizerType(int i) {
        this.recognizerType = i;
    }

    public String toString() {
        return "SherpaModelInfo{recognizerType=" + this.recognizerType + ", modelType=" + this.modelType + ", name='" + this.name + "', path='" + this.path + "'}";
    }
}
