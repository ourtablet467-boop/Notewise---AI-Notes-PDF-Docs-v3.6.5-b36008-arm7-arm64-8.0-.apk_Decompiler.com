package oa;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class cg extends com.google.android.gms.internal.mlkit_vision_digital_ink.x2 implements ListIterator {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.mlkit_vision_digital_ink.c3 f31848f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cg(com.google.android.gms.internal.mlkit_vision_digital_ink.c3 c3Var) {
        super(c3Var, (byte) 0);
        this.f31848f = c3Var;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        com.google.android.gms.internal.mlkit_vision_digital_ink.c3 c3Var = this.f31848f;
        boolean zIsEmpty = c3Var.isEmpty();
        c();
        ((ListIterator) this.f8250c).add(obj);
        if (zIsEmpty) {
            c3Var.a();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        c();
        return ((ListIterator) this.f8250c).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        c();
        return ((ListIterator) this.f8250c).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        c();
        return ((ListIterator) this.f8250c).previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        c();
        return ((ListIterator) this.f8250c).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        c();
        ((ListIterator) this.f8250c).set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cg(com.google.android.gms.internal.mlkit_vision_digital_ink.c3 c3Var, int i11) {
        super(c3Var, ((List) c3Var.f7020d).listIterator(i11), (byte) 0);
        this.f31848f = c3Var;
    }
}
