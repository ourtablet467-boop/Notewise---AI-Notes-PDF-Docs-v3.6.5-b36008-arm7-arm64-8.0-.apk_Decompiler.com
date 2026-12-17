package tc;

import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f40210b;

    public g(i iVar) {
        iVar.getClass();
        this.f40210b = iVar;
    }

    @Override // tc.p
    public final boolean apply(Object obj) {
        return b(((Character) obj).charValue());
    }

    @Override // tc.i
    public final boolean b(char c8) {
        return !this.f40210b.b(c8);
    }

    @Override // java.util.function.Predicate
    public final Predicate negate() {
        return this.f40210b;
    }

    public final String toString() {
        return this.f40210b + ".negate()";
    }
}
