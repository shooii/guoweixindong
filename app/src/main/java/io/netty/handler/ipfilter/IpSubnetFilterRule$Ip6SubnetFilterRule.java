package io.netty.handler.ipfilter;

import java.math.BigInteger;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class IpSubnetFilterRule$Ip6SubnetFilterRule implements IpFilterRule {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final BigInteger MINUS_ONE = BigInteger.valueOf(-1);
    private final BigInteger networkAddress;
    private final IpFilterRuleType ruleType;
    private final BigInteger subnetMask;

    private IpSubnetFilterRule$Ip6SubnetFilterRule(Inet6Address inet6Address, int i, IpFilterRuleType ipFilterRuleType) {
        if (i < 0 || i > 128) {
            kj5.a("IPv6 requires the subnet prefix to be in range of [0,128]. The prefix was: %d", new Object[]{Integer.valueOf(i)});
            throw null;
        }
        BigInteger bigIntegerPrefixToSubnetMask = prefixToSubnetMask(i);
        this.subnetMask = bigIntegerPrefixToSubnetMask;
        this.networkAddress = ipToInt(inet6Address).and(bigIntegerPrefixToSubnetMask);
        this.ruleType = ipFilterRuleType;
    }

    public static /* synthetic */ BigInteger access$300(IpSubnetFilterRule$Ip6SubnetFilterRule ipSubnetFilterRule$Ip6SubnetFilterRule) {
        return ipSubnetFilterRule$Ip6SubnetFilterRule.networkAddress;
    }

    public static /* synthetic */ BigInteger access$500(Inet6Address inet6Address) {
        return ipToInt(inet6Address);
    }

    private static BigInteger ipToInt(Inet6Address inet6Address) {
        return new BigInteger(inet6Address.getAddress());
    }

    private static BigInteger prefixToSubnetMask(int i) {
        return MINUS_ONE.shiftLeft(128 - i);
    }

    @Override // io.netty.handler.ipfilter.IpFilterRule
    public boolean matches(InetSocketAddress inetSocketAddress) {
        InetAddress address = inetSocketAddress.getAddress();
        if (!(address instanceof Inet6Address)) {
            return false;
        }
        BigInteger bigIntegerIpToInt = ipToInt((Inet6Address) address);
        return bigIntegerIpToInt.and(this.subnetMask).equals(this.subnetMask) || bigIntegerIpToInt.and(this.subnetMask).equals(this.networkAddress);
    }

    @Override // io.netty.handler.ipfilter.IpFilterRule
    public IpFilterRuleType ruleType() {
        return this.ruleType;
    }

    public /* synthetic */ IpSubnetFilterRule$Ip6SubnetFilterRule(Inet6Address inet6Address, int i, IpFilterRuleType ipFilterRuleType, IpSubnetFilterRule$1 ipSubnetFilterRule$1) {
        this(inet6Address, i, ipFilterRuleType);
    }
}
