package f9;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c implements g4.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f19132b;

    public c(List list) {
        this.f19132b = list;
    }

    @Override // g4.d
    public int a(long j11) {
        return j11 < 0 ? 0 : -1;
    }

    @Override // g4.d
    public long c(int i11) {
        tc.b.e(i11 == 0);
        return 0L;
    }

    @Override // g4.d
    public List h(long j11) {
        return j11 >= 0 ? this.f19132b : Collections.EMPTY_LIST;
    }

    @Override // g4.d
    public int i() {
        return 1;
    }
}
