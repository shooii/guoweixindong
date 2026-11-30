package io.netty.channel.group;

import io.netty.channel.Channel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ChannelMatchers$InvertMatcher implements ChannelMatcher {
    private final ChannelMatcher matcher;

    public ChannelMatchers$InvertMatcher(ChannelMatcher channelMatcher) {
        this.matcher = channelMatcher;
    }

    @Override // io.netty.channel.group.ChannelMatcher
    public boolean matches(Channel channel) {
        return !this.matcher.matches(channel);
    }
}
