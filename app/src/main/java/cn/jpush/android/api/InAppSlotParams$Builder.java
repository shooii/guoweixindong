package cn.jpush.android.api;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class InAppSlotParams$Builder {
    InAppSlotParams a = new InAppSlotParams();

    public InAppSlotParams build() {
        return this.a;
    }

    public InAppSlotParams$Builder setAdEvent(String str) {
        this.a.c = str;
        return this;
    }

    public InAppSlotParams$Builder setAdSlot(String str) {
        this.a.b = str;
        return this;
    }

    public InAppSlotParams$Builder setSequence(int i) {
        this.a.a = i;
        return this;
    }
}
