package io.netty.handler.codec.compression;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class Bzip2DivSufSort$TRBudget {
    int budget;
    int chance;

    public Bzip2DivSufSort$TRBudget(int i, int i2) {
        this.budget = i;
        this.chance = i2;
    }

    public boolean update(int i, int i2) {
        int i3 = this.budget - i2;
        this.budget = i3;
        if (i3 <= 0) {
            int i4 = this.chance - 1;
            this.chance = i4;
            if (i4 == 0) {
                return false;
            }
            this.budget = i3 + i;
        }
        return true;
    }
}
