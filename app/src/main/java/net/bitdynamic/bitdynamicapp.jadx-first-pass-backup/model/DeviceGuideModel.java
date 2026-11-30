package net.bitdynamic.bitdynamicapp.model;

import defpackage.*;
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DeviceGuideModel {
    private String description;
    private String goTo;
    private int id;
    private int imageResource;
    private String mark;
    private String step;

    public DeviceGuideModel(int i, String str, String str2, int i2, String str3) {
        this.id = i;
        this.step = str;
        this.description = str2;
        this.imageResource = i2;
        this.goTo = str3;
    }

    public String getDescription() {
        return this.description;
    }

    public String getGoTo() {
        return this.goTo;
    }

    public int getId() {
        return this.id;
    }

    public int getImageResource() {
        return this.imageResource;
    }

    public String getMark() {
        return this.mark;
    }

    public String getStep() {
        return this.step;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setGoTo(String str) {
        this.goTo = str;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setImageResource(int i) {
        this.imageResource = i;
    }

    public void setMark(String str) {
        this.mark = str;
    }

    public void setStep(String str) {
        this.step = str;
    }
}
