package com.k2fsa.sherpa.onnx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class FastClusteringConfig {
    private int numClusters;
    private float threshold;

    public /* synthetic */ FastClusteringConfig(int i, float f, int i2, ts0 ts0Var) {
        this((i2 & 1) != 0 ? -1 : i, (i2 & 2) != 0 ? 0.5f : f);
    }

    public static /* synthetic */ FastClusteringConfig copy$default(FastClusteringConfig fastClusteringConfig, int i, float f, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = fastClusteringConfig.numClusters;
        }
        if ((i2 & 2) != 0) {
            f = fastClusteringConfig.threshold;
        }
        return fastClusteringConfig.copy(i, f);
    }

    public final int component1() {
        return this.numClusters;
    }

    public final float component2() {
        return this.threshold;
    }

    public final FastClusteringConfig copy(int i, float f) {
        return new FastClusteringConfig(i, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FastClusteringConfig)) {
            return false;
        }
        FastClusteringConfig fastClusteringConfig = (FastClusteringConfig) obj;
        return this.numClusters == fastClusteringConfig.numClusters && Float.compare(this.threshold, fastClusteringConfig.threshold) == 0;
    }

    public final int getNumClusters() {
        return this.numClusters;
    }

    public final float getThreshold() {
        return this.threshold;
    }

    public int hashCode() {
        return (Integer.hashCode(this.numClusters) * 31) + Float.hashCode(this.threshold);
    }

    public final void setNumClusters(int i) {
        this.numClusters = i;
    }

    public final void setThreshold(float f) {
        this.threshold = f;
    }

    public String toString() {
        return "FastClusteringConfig(numClusters=" + this.numClusters + ", threshold=" + this.threshold + ')';
    }

    public FastClusteringConfig(int i, float f) {
        this.numClusters = i;
        this.threshold = f;
    }

    public FastClusteringConfig() {
        this(0, 0.0f, 3, null);
    }
}
