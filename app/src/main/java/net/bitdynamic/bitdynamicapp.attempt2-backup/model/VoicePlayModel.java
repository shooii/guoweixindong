package net.bitdynamic.bitdynamicapp.model;

import defpackage.*;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class VoicePlayModel implements Serializable {
    private int dominantColor;
    private int playState = -1;
    private int vibrantColor;
    private VoiceModel voiceModel;

    public int getDominantColor() {
        return this.dominantColor;
    }

    public int getPlayState() {
        return this.playState;
    }

    public int getVibrantColor() {
        return this.vibrantColor;
    }

    public VoiceModel getVoiceModel() {
        return this.voiceModel;
    }

    public void setDominantColor(int i) {
        this.dominantColor = i;
    }

    public void setPlayState(int i) {
        this.playState = i;
    }

    public void setVibrantColor(int i) {
        this.vibrantColor = i;
    }

    public void setVoiceModel(VoiceModel voiceModel) {
        this.voiceModel = voiceModel;
    }
}
