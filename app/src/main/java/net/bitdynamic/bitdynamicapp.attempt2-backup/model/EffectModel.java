package net.bitdynamic.bitdynamicapp.model;

import defpackage.*;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class EffectModel implements Serializable {
    private int iconSrc;
    private String name;

    public EffectModel(String str, int i) {
        this.name = str;
        this.iconSrc = i;
    }

    public int getIconSrc() {
        return this.iconSrc;
    }

    public String getName() {
        return this.name;
    }
}
