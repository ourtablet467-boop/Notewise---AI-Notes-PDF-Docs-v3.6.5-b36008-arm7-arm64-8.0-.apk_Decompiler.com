package z3;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f47345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f47346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f47347c;

    public d(long j11, long j12, List list) {
        this.f47345a = j11;
        this.f47346b = j12;
        this.f47347c = Collections.unmodifiableList(list);
    }

    @Override // z3.b
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SCTE-35 SpliceInsertCommand { programSplicePts=");
        sb2.append(this.f47345a);
        sb2.append(", programSplicePlaybackPositionUs= ");
        return a2.b.j(sb2, this.f47346b, " }");
    }
}
