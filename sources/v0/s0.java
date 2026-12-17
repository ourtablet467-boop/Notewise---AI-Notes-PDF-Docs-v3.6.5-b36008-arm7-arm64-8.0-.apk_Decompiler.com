package v0;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMutableIterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class s0 implements Iterator, KMutableIterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f41900c;

    public s0(ViewGroup viewGroup) {
        this.f41900c = viewGroup;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f41899b < this.f41900c.getChildCount();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Iterator
    public final Object next() {
        int i11 = this.f41899b;
        this.f41899b = i11 + 1;
        View childAt = this.f41900c.getChildAt(i11);
        if (childAt != null) {
            return childAt;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i11 = this.f41899b - 1;
        this.f41899b = i11;
        this.f41900c.removeViewAt(i11);
    }
}
