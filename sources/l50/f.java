package l50;

import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f27114e = new f(4611686018427387903L, true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f27115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f27116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f27117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f27118d;

    static {
        new f(LongCompanionObject.MAX_VALUE, false);
    }

    public f(long j11, boolean z5) {
        this.f27115a = j11;
        this.f27116b = z5;
        long j12 = 10;
        this.f27117c = j11 / j12;
        this.f27118d = j11 % j12;
    }
}
