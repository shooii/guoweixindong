package io.netty.channel.group;

import io.netty.channel.Channel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ChannelMatchers$CompositeMatcher implements ChannelMatcher {
    private final ChannelMatcher[] matchers;

    public ChannelMatchers$CompositeMatcher(ChannelMatcher... channelMatcherArr) {
        this.matchers = channelMatcherArr;
    }

    @Override // io.netty.channel.group.ChannelMatcher
    public boolean matches(Channel channel) {
        for (ChannelMatcher channelMatcher : this.matchers) {
            if (!channelMatcher.matches(channel)) {
                return false;
            }
        }
        return true;
    }
}
