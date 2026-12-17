package uc;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class n extends com.google.android.gms.internal.mlkit_vision_digital_ink.x2 implements ListIterator {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o f41260f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar) {
        super(oVar);
        this.f41260f = oVar;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        o oVar = this.f41260f;
        boolean zIsEmpty = oVar.isEmpty();
        d().add(obj);
        oVar.f41269g.f41292h++;
        if (zIsEmpty) {
            oVar.a();
        }
    }

    public final ListIterator d() {
        b();
        return (ListIterator) this.f8250c;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return d().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return d().nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return d().previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return d().previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        d().set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar, int i11) {
        super(oVar, ((List) oVar.f41249c).listIterator(i11));
        this.f41260f = oVar;
    }
}
