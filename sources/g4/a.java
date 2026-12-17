package g4;

import java.util.List;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f1 f19875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f19876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f19877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f19878d;

    public a(long j11, long j12, List list) {
        this.f19875a = f1.n(list);
        this.f19876b = j11;
        this.f19877c = j12;
        long j13 = -9223372036854775807L;
        if (j11 != -9223372036854775807L && j12 != -9223372036854775807L) {
            j13 = j11 + j12;
        }
        this.f19878d = j13;
    }
}
