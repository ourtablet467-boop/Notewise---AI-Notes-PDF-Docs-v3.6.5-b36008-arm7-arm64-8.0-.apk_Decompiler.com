package y50;

import java.util.concurrent.atomic.AtomicReferenceArray;
import s50.t;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class j extends t {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f45969e;

    public j(long j11, j jVar, int i11) {
        super(j11, jVar, i11);
        this.f45969e = new AtomicReferenceArray(i.f45968f);
    }

    @Override // s50.t
    public final int g() {
        return i.f45968f;
    }

    @Override // s50.t
    public final void h(int i11, t40.i iVar) {
        this.f45969e.set(i11, i.f45967e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.f38985c + ", hashCode=" + hashCode() + ']';
    }
}
