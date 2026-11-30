package com.k2fsa.sherpa.onnx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class EndpointRule {
    private float minTrailingSilence;
    private float minUtteranceLength;
    private boolean mustContainNonSilence;

    public EndpointRule(boolean z, float f, float f2) {
        this.mustContainNonSilence = z;
        this.minTrailingSilence = f;
        this.minUtteranceLength = f2;
    }

    public static /* synthetic */ EndpointRule copy$default(EndpointRule endpointRule, boolean z, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = endpointRule.mustContainNonSilence;
        }
        if ((i & 2) != 0) {
            f = endpointRule.minTrailingSilence;
        }
        if ((i & 4) != 0) {
            f2 = endpointRule.minUtteranceLength;
        }
        return endpointRule.copy(z, f, f2);
    }

    public final boolean component1() {
        return this.mustContainNonSilence;
    }

    public final float component2() {
        return this.minTrailingSilence;
    }

    public final float component3() {
        return this.minUtteranceLength;
    }

    public final EndpointRule copy(boolean z, float f, float f2) {
        return new EndpointRule(z, f, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EndpointRule)) {
            return false;
        }
        EndpointRule endpointRule = (EndpointRule) obj;
        return this.mustContainNonSilence == endpointRule.mustContainNonSilence && Float.compare(this.minTrailingSilence, endpointRule.minTrailingSilence) == 0 && Float.compare(this.minUtteranceLength, endpointRule.minUtteranceLength) == 0;
    }

    public final float getMinTrailingSilence() {
        return this.minTrailingSilence;
    }

    public final float getMinUtteranceLength() {
        return this.minUtteranceLength;
    }

    public final boolean getMustContainNonSilence() {
        return this.mustContainNonSilence;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public int hashCode() {
        boolean z = this.mustContainNonSilence;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        return (((r0 * 31) + Float.hashCode(this.minTrailingSilence)) * 31) + Float.hashCode(this.minUtteranceLength);
    }

    public final void setMinTrailingSilence(float f) {
        this.minTrailingSilence = f;
    }

    public final void setMinUtteranceLength(float f) {
        this.minUtteranceLength = f;
    }

    public final void setMustContainNonSilence(boolean z) {
        this.mustContainNonSilence = z;
    }

    public String toString() {
        return "EndpointRule(mustContainNonSilence=" + this.mustContainNonSilence + ", minTrailingSilence=" + this.minTrailingSilence + ", minUtteranceLength=" + this.minUtteranceLength + ')';
    }
}
