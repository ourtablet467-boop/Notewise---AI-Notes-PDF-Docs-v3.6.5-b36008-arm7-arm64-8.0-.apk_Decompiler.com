package w;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Iterator, KMutableIterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f43674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f43675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f43676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f43677e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f43678f;

    public a(int i11) {
        this.f43674b = i11;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f43675c < this.f43674b;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Iterator
    public final Object next() {
        Object objG;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f43675c;
        switch (this.f43677e) {
            case 0:
                objG = ((e) this.f43678f).g(i11);
                break;
            case 1:
                objG = ((e) this.f43678f).k(i11);
                break;
            default:
                objG = ((f) this.f43678f).f43689c[i11];
                break;
        }
        this.f43675c++;
        this.f43676d = true;
        return objG;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f43676d) {
            Intrinsics.checkNotNullParameter("Call next() before removing an element.", "message");
            throw new IllegalStateException("Call next() before removing an element.");
        }
        int i11 = this.f43675c - 1;
        this.f43675c = i11;
        switch (this.f43677e) {
            case 0:
                ((e) this.f43678f).i(i11);
                break;
            case 1:
                ((e) this.f43678f).i(i11);
                break;
            default:
                ((f) this.f43678f).a(i11);
                break;
        }
        this.f43674b--;
        this.f43676d = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(f fVar) {
        this(fVar.f43690d);
        this.f43677e = 2;
        this.f43678f = fVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public a(e eVar, int i11) {
        this(eVar.f43706d);
        this.f43677e = i11;
        switch (i11) {
            case 1:
                this.f43678f = eVar;
                this(eVar.f43706d);
                break;
            default:
                this.f43678f = eVar;
                break;
        }
    }
}
