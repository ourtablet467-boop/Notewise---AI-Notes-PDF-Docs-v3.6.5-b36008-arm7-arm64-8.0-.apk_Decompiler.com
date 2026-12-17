package m6;

import io.realm.v1;
import kotlin.jvm.internal.Intrinsics;
import t40.j;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v1 f28499a;

    public b(v1 tracker) {
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        this.f28499a = tracker;
    }

    @Override // m6.d
    public final q50.c a(h6.f constraints) {
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        return new q50.c(new c5.c(this, (t40.c) null, 18), j.f39952b, -2, p50.a.f34282b);
    }

    public abstract int c();

    public abstract boolean d(Object obj);
}
