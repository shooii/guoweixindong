package io.netty.handler.codec.spdy;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DefaultSpdySettingsFrame$Setting {
    private boolean persist;
    private boolean persisted;
    private int value;

    public DefaultSpdySettingsFrame$Setting(int i, boolean z, boolean z2) {
        this.value = i;
        this.persist = z;
        this.persisted = z2;
    }

    public int getValue() {
        return this.value;
    }

    public boolean isPersist() {
        return this.persist;
    }

    public boolean isPersisted() {
        return this.persisted;
    }

    public void setPersist(boolean z) {
        this.persist = z;
    }

    public void setPersisted(boolean z) {
        this.persisted = z;
    }

    public void setValue(int i) {
        this.value = i;
    }
}
