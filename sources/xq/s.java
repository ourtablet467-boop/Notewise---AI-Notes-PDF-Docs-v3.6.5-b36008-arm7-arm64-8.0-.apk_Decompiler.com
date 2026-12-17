package xq;

import java.time.Duration;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum s {
    FLUSH_IMMEDIATELY(Duration.ZERO),
    FLUSH_FAST(Duration.ofMillis(500)),
    FLUSH_SLOW(Duration.ofSeconds(10));


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Duration f45467b;

    s(Duration duration) {
        this.f45467b = duration;
    }
}
