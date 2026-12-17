package j50;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class g implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f24841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f24842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d50.a f24843c;

    public g(i sequence, boolean z5, d50.a predicate) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        this.f24841a = sequence;
        this.f24842b = z5;
        this.f24843c = predicate;
    }

    @Override // j50.i
    public final Iterator iterator() {
        return new f(this);
    }
}
