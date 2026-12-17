package bt;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends pn.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f3527b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(int i11, pn.a aVar, int i12) {
        super(i11, aVar);
        this.f3527b = i12;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.util.LruCache
    public final int sizeOf(Object obj, Object obj2) {
        switch (this.f3527b) {
            case 0:
                return ((ct.a) obj2).f15673a.getByteCount();
            default:
                return ((dt.a) obj2).f17039b.getByteCount();
        }
    }
}
