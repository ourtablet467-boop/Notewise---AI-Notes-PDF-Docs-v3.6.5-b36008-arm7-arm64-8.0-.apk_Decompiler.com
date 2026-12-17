package v2;

import io.ably.lib.util.AgentHeaderCreator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u3.a[] f42087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f42088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f42089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f42090d;

    public g(String str, String str2, long[] jArr, u3.a[] aVarArr) {
        this.f42089c = str;
        this.f42090d = str2;
        this.f42088b = jArr;
        this.f42087a = aVarArr;
    }

    public final String a() {
        return this.f42089c + AgentHeaderCreator.AGENT_DIVIDER + this.f42090d;
    }
}
