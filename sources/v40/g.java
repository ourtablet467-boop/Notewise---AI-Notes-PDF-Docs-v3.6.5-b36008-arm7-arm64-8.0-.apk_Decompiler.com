package v40;

import t40.j;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class g extends a {
    public g(t40.c cVar) {
        super(cVar);
        if (cVar != null && cVar.getContext() != j.f39952b) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    @Override // t40.c
    public final t40.i getContext() {
        return j.f39952b;
    }
}
