package io.netty.handler.codec.spdy;

import defpackage.a;
import io.netty.util.internal.StringUtil;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultSpdySettingsFrame implements SpdySettingsFrame {
    private boolean clear;
    private final Map<Integer, DefaultSpdySettingsFrame$Setting> settingsMap = new TreeMap();

    private void appendSettings(StringBuilder sb) {
        for (Map$Entry<Integer, DefaultSpdySettingsFrame$Setting> map$Entry : getSettings()) {
            DefaultSpdySettingsFrame$Setting value = map$Entry.getValue();
            sb.append("--> ");
            sb.append(map$Entry.getKey());
            sb.append(':');
            sb.append(value.getValue());
            sb.append(" (persist value: ");
            sb.append(value.isPersist());
            sb.append("; persisted: ");
            sb.append(value.isPersisted());
            sb.append(')');
            sb.append(StringUtil.NEWLINE);
        }
    }

    private Set<Map$Entry<Integer, DefaultSpdySettingsFrame$Setting>> getSettings() {
        return this.settingsMap.entrySet();
    }

    @Override // io.netty.handler.codec.spdy.SpdySettingsFrame
    public boolean clearPreviouslyPersistedSettings() {
        return this.clear;
    }

    @Override // io.netty.handler.codec.spdy.SpdySettingsFrame
    public int getValue(int i) {
        DefaultSpdySettingsFrame$Setting defaultSpdySettingsFrame$Setting = this.settingsMap.get(Integer.valueOf(i));
        if (defaultSpdySettingsFrame$Setting != null) {
            return defaultSpdySettingsFrame$Setting.getValue();
        }
        return -1;
    }

    @Override // io.netty.handler.codec.spdy.SpdySettingsFrame
    public Set<Integer> ids() {
        return this.settingsMap.keySet();
    }

    @Override // io.netty.handler.codec.spdy.SpdySettingsFrame
    public boolean isPersistValue(int i) {
        DefaultSpdySettingsFrame$Setting defaultSpdySettingsFrame$Setting = this.settingsMap.get(Integer.valueOf(i));
        return defaultSpdySettingsFrame$Setting != null && defaultSpdySettingsFrame$Setting.isPersist();
    }

    @Override // io.netty.handler.codec.spdy.SpdySettingsFrame
    public boolean isPersisted(int i) {
        DefaultSpdySettingsFrame$Setting defaultSpdySettingsFrame$Setting = this.settingsMap.get(Integer.valueOf(i));
        return defaultSpdySettingsFrame$Setting != null && defaultSpdySettingsFrame$Setting.isPersisted();
    }

    @Override // io.netty.handler.codec.spdy.SpdySettingsFrame
    public boolean isSet(int i) {
        return this.settingsMap.containsKey(Integer.valueOf(i));
    }

    @Override // io.netty.handler.codec.spdy.SpdySettingsFrame
    public SpdySettingsFrame removeValue(int i) {
        this.settingsMap.remove(Integer.valueOf(i));
        return this;
    }

    @Override // io.netty.handler.codec.spdy.SpdySettingsFrame
    public SpdySettingsFrame setClearPreviouslyPersistedSettings(boolean z) {
        this.clear = z;
        return this;
    }

    @Override // io.netty.handler.codec.spdy.SpdySettingsFrame
    public SpdySettingsFrame setPersistValue(int i, boolean z) {
        DefaultSpdySettingsFrame$Setting defaultSpdySettingsFrame$Setting = this.settingsMap.get(Integer.valueOf(i));
        if (defaultSpdySettingsFrame$Setting != null) {
            defaultSpdySettingsFrame$Setting.setPersist(z);
        }
        return this;
    }

    @Override // io.netty.handler.codec.spdy.SpdySettingsFrame
    public SpdySettingsFrame setPersisted(int i, boolean z) {
        DefaultSpdySettingsFrame$Setting defaultSpdySettingsFrame$Setting = this.settingsMap.get(Integer.valueOf(i));
        if (defaultSpdySettingsFrame$Setting != null) {
            defaultSpdySettingsFrame$Setting.setPersisted(z);
        }
        return this;
    }

    @Override // io.netty.handler.codec.spdy.SpdySettingsFrame
    public SpdySettingsFrame setValue(int i, int i2, boolean z, boolean z2) {
        if (i < 0 || i > 16777215) {
            a.a("Setting ID is not valid: ", i);
            return null;
        }
        Integer numValueOf = Integer.valueOf(i);
        DefaultSpdySettingsFrame$Setting defaultSpdySettingsFrame$Setting = this.settingsMap.get(numValueOf);
        if (defaultSpdySettingsFrame$Setting == null) {
            this.settingsMap.put(numValueOf, new DefaultSpdySettingsFrame$Setting(i2, z, z2));
            return this;
        }
        defaultSpdySettingsFrame$Setting.setValue(i2);
        defaultSpdySettingsFrame$Setting.setPersist(z);
        defaultSpdySettingsFrame$Setting.setPersisted(z2);
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(StringUtil.simpleClassName(this));
        String str = StringUtil.NEWLINE;
        sb.append(str);
        appendSettings(sb);
        sb.setLength(sb.length() - str.length());
        return sb.toString();
    }

    @Override // io.netty.handler.codec.spdy.SpdySettingsFrame
    public SpdySettingsFrame setValue(int i, int i2) {
        return setValue(i, i2, false, false);
    }
}
