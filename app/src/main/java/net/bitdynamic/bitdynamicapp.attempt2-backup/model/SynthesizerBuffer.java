package net.bitdynamic.bitdynamicapp.model;

import defpackage.*;
import java.io.Serializable;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SynthesizerBuffer implements Serializable {
    private int audioUsage;
    private ByteBuffer buffer;
    private int mode;
    private int side;
    private boolean typeSpeaker;

    public SynthesizerBuffer(int i, int i2, ByteBuffer byteBuffer) {
        this.typeSpeaker = false;
        this.audioUsage = 0;
        this.mode = i;
        this.side = i2;
        this.buffer = byteBuffer;
    }

    public int getAudioUsage() {
        return this.audioUsage;
    }

    public ByteBuffer getBuffer() {
        return this.buffer;
    }

    public int getMode() {
        return this.mode;
    }

    public int getSide() {
        return this.side;
    }

    public boolean isTypeSpeaker() {
        return this.typeSpeaker;
    }

    public void setAudioUsage(int i) {
        this.audioUsage = i;
    }

    public void setTypeSpeaker(boolean z) {
        this.typeSpeaker = z;
    }

    public SynthesizerBuffer(int i, ByteBuffer byteBuffer) {
        this.mode = 0;
        this.typeSpeaker = false;
        this.audioUsage = 0;
        this.side = i;
        this.buffer = byteBuffer;
    }
}
