package j50;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f24828a;

    public a(i sequence) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        this.f24828a = new AtomicReference(sequence);
    }

    @Override // j50.i
    public final Iterator iterator() {
        i iVar = (i) this.f24828a.getAndSet(null);
        if (iVar != null) {
            return iVar.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
