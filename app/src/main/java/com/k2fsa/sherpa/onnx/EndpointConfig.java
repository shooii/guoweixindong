package com.k2fsa.sherpa.onnx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class EndpointConfig {
    private EndpointRule rule1;
    private EndpointRule rule2;
    private EndpointRule rule3;

    public /* synthetic */ EndpointConfig(EndpointRule endpointRule, EndpointRule endpointRule2, EndpointRule endpointRule3, int i, ts0 ts0Var) {
        this((i & 1) != 0 ? new EndpointRule(false, 2.4f, 0.0f) : endpointRule, (i & 2) != 0 ? new EndpointRule(true, 1.4f, 0.0f) : endpointRule2, (i & 4) != 0 ? new EndpointRule(false, 0.0f, 20.0f) : endpointRule3);
    }

    public static /* synthetic */ EndpointConfig copy$default(EndpointConfig endpointConfig, EndpointRule endpointRule, EndpointRule endpointRule2, EndpointRule endpointRule3, int i, Object obj) {
        if ((i & 1) != 0) {
            endpointRule = endpointConfig.rule1;
        }
        if ((i & 2) != 0) {
            endpointRule2 = endpointConfig.rule2;
        }
        if ((i & 4) != 0) {
            endpointRule3 = endpointConfig.rule3;
        }
        return endpointConfig.copy(endpointRule, endpointRule2, endpointRule3);
    }

    public final EndpointRule component1() {
        return this.rule1;
    }

    public final EndpointRule component2() {
        return this.rule2;
    }

    public final EndpointRule component3() {
        return this.rule3;
    }

    public final EndpointConfig copy(EndpointRule endpointRule, EndpointRule endpointRule2, EndpointRule endpointRule3) {
        endpointRule.getClass();
        endpointRule2.getClass();
        endpointRule3.getClass();
        return new EndpointConfig(endpointRule, endpointRule2, endpointRule3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EndpointConfig)) {
            return false;
        }
        EndpointConfig endpointConfig = (EndpointConfig) obj;
        return nc2.a(this.rule1, endpointConfig.rule1) && nc2.a(this.rule2, endpointConfig.rule2) && nc2.a(this.rule3, endpointConfig.rule3);
    }

    public final EndpointRule getRule1() {
        return this.rule1;
    }

    public final EndpointRule getRule2() {
        return this.rule2;
    }

    public final EndpointRule getRule3() {
        return this.rule3;
    }

    public int hashCode() {
        return (((this.rule1.hashCode() * 31) + this.rule2.hashCode()) * 31) + this.rule3.hashCode();
    }

    public final void setRule1(EndpointRule endpointRule) {
        endpointRule.getClass();
        this.rule1 = endpointRule;
    }

    public final void setRule2(EndpointRule endpointRule) {
        endpointRule.getClass();
        this.rule2 = endpointRule;
    }

    public final void setRule3(EndpointRule endpointRule) {
        endpointRule.getClass();
        this.rule3 = endpointRule;
    }

    public String toString() {
        return "EndpointConfig(rule1=" + this.rule1 + ", rule2=" + this.rule2 + ", rule3=" + this.rule3 + ')';
    }

    public EndpointConfig(EndpointRule endpointRule, EndpointRule endpointRule2, EndpointRule endpointRule3) {
        endpointRule.getClass();
        endpointRule2.getClass();
        endpointRule3.getClass();
        this.rule1 = endpointRule;
        this.rule2 = endpointRule2;
        this.rule3 = endpointRule3;
    }

    public EndpointConfig() {
        this(null, null, null, 7, null);
    }
}
