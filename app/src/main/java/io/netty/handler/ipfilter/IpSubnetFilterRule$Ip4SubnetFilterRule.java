package io.netty.handler.ipfilter;

import io.netty.util.NetUtil;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class IpSubnetFilterRule$Ip4SubnetFilterRule implements IpFilterRule {
    private final int networkAddress;
    private final IpFilterRuleType ruleType;
    private final int subnetMask;

    private IpSubnetFilterRule$Ip4SubnetFilterRule(Inet4Address inet4Address, int i, IpFilterRuleType ipFilterRuleType) {
        if (i < 0 || i > 32) {
            kj5.a("IPv4 requires the subnet prefix to be in range of [0,32]. The prefix was: %d", new Object[]{Integer.valueOf(i)});
            throw null;
        }
        int iPrefixToSubnetMask = prefixToSubnetMask(i);
        this.subnetMask = iPrefixToSubnetMask;
        this.networkAddress = NetUtil.ipv4AddressToInt(inet4Address) & iPrefixToSubnetMask;
        this.ruleType = ipFilterRuleType;
    }

    public static /* synthetic */ int access$200(IpSubnetFilterRule$Ip4SubnetFilterRule ipSubnetFilterRule$Ip4SubnetFilterRule) {
        return ipSubnetFilterRule$Ip4SubnetFilterRule.networkAddress;
    }

    public static /* synthetic */ int access$400(IpSubnetFilterRule$Ip4SubnetFilterRule ipSubnetFilterRule$Ip4SubnetFilterRule) {
        return ipSubnetFilterRule$Ip4SubnetFilterRule.subnetMask;
    }

    private static int prefixToSubnetMask(int i) {
        return (int) ((-1) << (32 - i));
    }

    @Override // io.netty.handler.ipfilter.IpFilterRule
    public boolean matches(InetSocketAddress inetSocketAddress) {
        InetAddress address = inetSocketAddress.getAddress();
        return (address instanceof Inet4Address) && (NetUtil.ipv4AddressToInt((Inet4Address) address) & this.subnetMask) == this.networkAddress;
    }

    @Override // io.netty.handler.ipfilter.IpFilterRule
    public IpFilterRuleType ruleType() {
        return this.ruleType;
    }

    public /* synthetic */ IpSubnetFilterRule$Ip4SubnetFilterRule(Inet4Address inet4Address, int i, IpFilterRuleType ipFilterRuleType, IpSubnetFilterRule$1 ipSubnetFilterRule$1) {
        this(inet4Address, i, ipFilterRuleType);
    }
}
