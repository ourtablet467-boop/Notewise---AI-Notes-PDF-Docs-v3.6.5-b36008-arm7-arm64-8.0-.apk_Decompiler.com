package tc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class d extends i {
    @Override // tc.p
    public final boolean apply(Object obj) {
        return b(((Character) obj).charValue());
    }

    @Override // java.util.function.Predicate
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public i negate() {
        return new g(this);
    }
}
