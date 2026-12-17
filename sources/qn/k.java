package qn;

import io.ably.lib.realtime.Channel;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Duration f36833d = Duration.ofMinutes(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Channel f36834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f36835b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f36836c = new HashMap();

    public k(Channel channel) {
        this.f36834a = channel;
    }
}
