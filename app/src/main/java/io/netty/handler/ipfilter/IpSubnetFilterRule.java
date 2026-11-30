package io.netty.handler.ipfilter;

import io.netty.util.NetUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.SocketUtils;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class IpSubnetFilterRule implements IpFilterRule, Comparable<IpSubnetFilterRule> {
    private final IpFilterRule filterRule;
    private final String ipAddress;

    public IpSubnetFilterRule(String str, int i, IpFilterRuleType ipFilterRuleType) {
        try {
            this.ipAddress = str;
            this.filterRule = selectFilterRule(SocketUtils.addressByName(str), i, ipFilterRuleType);
        } catch (UnknownHostException e) {
            throw new IllegalArgumentException("ipAddress", e);
        }
    }

    private static int compareInt(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i == i2 ? 0 : 1;
    }

    private static IpFilterRule selectFilterRule(InetAddress inetAddress, int i, IpFilterRuleType ipFilterRuleType) {
        ObjectUtil.checkNotNull(inetAddress, "ipAddress");
        ObjectUtil.checkNotNull(ipFilterRuleType, "ruleType");
        if (inetAddress instanceof Inet4Address) {
            return new IpSubnetFilterRule$Ip4SubnetFilterRule((Inet4Address) inetAddress, i, ipFilterRuleType, null);
        }
        if (inetAddress instanceof Inet6Address) {
            return new IpSubnetFilterRule$Ip6SubnetFilterRule((Inet6Address) inetAddress, i, ipFilterRuleType, null);
        }
        xm5.a("Only IPv4 and IPv6 addresses are supported");
        return null;
    }

    public int compareTo(InetSocketAddress inetSocketAddress) {
        IpFilterRule ipFilterRule = this.filterRule;
        if (!(ipFilterRule instanceof IpSubnetFilterRule$Ip4SubnetFilterRule)) {
            IpSubnetFilterRule$Ip6SubnetFilterRule ipSubnetFilterRule$Ip6SubnetFilterRule = (IpSubnetFilterRule$Ip6SubnetFilterRule) ipFilterRule;
            return IpSubnetFilterRule$Ip6SubnetFilterRule.access$300(ipSubnetFilterRule$Ip6SubnetFilterRule).compareTo(IpSubnetFilterRule$Ip6SubnetFilterRule.access$500((Inet6Address) inetSocketAddress.getAddress()).and(IpSubnetFilterRule$Ip6SubnetFilterRule.access$300(ipSubnetFilterRule$Ip6SubnetFilterRule)));
        }
        IpSubnetFilterRule$Ip4SubnetFilterRule ipSubnetFilterRule$Ip4SubnetFilterRule = (IpSubnetFilterRule$Ip4SubnetFilterRule) ipFilterRule;
        return compareInt(IpSubnetFilterRule$Ip4SubnetFilterRule.access$200(ipSubnetFilterRule$Ip4SubnetFilterRule), IpSubnetFilterRule$Ip4SubnetFilterRule.access$400(ipSubnetFilterRule$Ip4SubnetFilterRule) & NetUtil.ipv4AddressToInt((Inet4Address) inetSocketAddress.getAddress()));
    }

    public IpFilterRule getFilterRule() {
        return this.filterRule;
    }

    public String getIpAddress() {
        return this.ipAddress;
    }

    @Override // io.netty.handler.ipfilter.IpFilterRule
    public boolean matches(InetSocketAddress inetSocketAddress) {
        return this.filterRule.matches(inetSocketAddress);
    }

    @Override // io.netty.handler.ipfilter.IpFilterRule
    public IpFilterRuleType ruleType() {
        return this.filterRule.ruleType();
    }

    public IpSubnetFilterRule(InetAddress inetAddress, int i, IpFilterRuleType ipFilterRuleType) {
        this.ipAddress = inetAddress.getHostAddress();
        this.filterRule = selectFilterRule(inetAddress, i, ipFilterRuleType);
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(IpSubnetFilterRule ipSubnetFilterRule) {
        IpFilterRule ipFilterRule = this.filterRule;
        if (ipFilterRule instanceof IpSubnetFilterRule$Ip4SubnetFilterRule) {
            return compareInt(IpSubnetFilterRule$Ip4SubnetFilterRule.access$200((IpSubnetFilterRule$Ip4SubnetFilterRule) ipFilterRule), IpSubnetFilterRule$Ip4SubnetFilterRule.access$200((IpSubnetFilterRule$Ip4SubnetFilterRule) ipSubnetFilterRule.filterRule));
        }
        return IpSubnetFilterRule$Ip6SubnetFilterRule.access$300((IpSubnetFilterRule$Ip6SubnetFilterRule) ipFilterRule).compareTo(IpSubnetFilterRule$Ip6SubnetFilterRule.access$300((IpSubnetFilterRule$Ip6SubnetFilterRule) ipSubnetFilterRule.filterRule));
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(IpSubnetFilterRule ipSubnetFilterRule) {
        return compareTo2(ipSubnetFilterRule);
    }
}
