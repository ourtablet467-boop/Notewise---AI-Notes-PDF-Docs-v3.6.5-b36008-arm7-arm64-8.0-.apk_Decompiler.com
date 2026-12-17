package q1;

import io.ably.lib.util.AgentHeaderCreator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f36068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f36069b;

    public e(long j11, long j12) {
        if (j12 == 0) {
            this.f36068a = 0L;
            this.f36069b = 1L;
        } else {
            this.f36068a = j11;
            this.f36069b = j12;
        }
    }

    public final String toString() {
        return this.f36068a + AgentHeaderCreator.AGENT_DIVIDER + this.f36069b;
    }
}
