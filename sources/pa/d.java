package pa;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d extends b implements ListIterator {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.mlkit_vision_digital_ink.c3 f34672f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(com.google.android.gms.internal.mlkit_vision_digital_ink.c3 c3Var) {
        super(c3Var);
        this.f34672f = c3Var;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        com.google.android.gms.internal.mlkit_vision_digital_ink.c3 c3Var = this.f34672f;
        boolean zIsEmpty = c3Var.isEmpty();
        a();
        ((ListIterator) this.f34628c).add(obj);
        if (zIsEmpty) {
            c3Var.a();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        a();
        return ((ListIterator) this.f34628c).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        a();
        return ((ListIterator) this.f34628c).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        return ((ListIterator) this.f34628c).previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        a();
        return ((ListIterator) this.f34628c).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        a();
        ((ListIterator) this.f34628c).set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(com.google.android.gms.internal.mlkit_vision_digital_ink.c3 c3Var, int i11) {
        super(c3Var, ((List) c3Var.f7020d).listIterator(i11));
        this.f34672f = c3Var;
    }
}
