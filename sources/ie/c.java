package ie;

import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.EmptyStackException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import va.s;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Iterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f23345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f23346c;

    public c(s sVar) {
        this.f23345b = 2;
        this.f23346c = sVar.f42843b.keySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f23345b) {
            case 0:
                return ((Iterator) this.f23346c).hasNext();
            case 1:
                return ((Iterator) this.f23346c).hasNext();
            case 2:
                return ((Iterator) this.f23346c).hasNext();
            default:
                return ((ArrayDeque) this.f23346c).size() > 0;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f23345b) {
            case 0:
                return ((Map.Entry) ((Iterator) this.f23346c).next()).getKey();
            case 1:
                return ((Map.Entry) ((Iterator) this.f23346c).next()).getValue();
            case 2:
                return (String) ((Iterator) this.f23346c).next();
            default:
                ArrayDeque arrayDeque = (ArrayDeque) this.f23346c;
                try {
                    i iVar = (i) arrayDeque.pop();
                    AbstractMap.SimpleEntry simpleEntry = new AbstractMap.SimpleEntry(iVar.f23350a, iVar.f23351b);
                    for (g gVarA = iVar.f23353d; !gVarA.isEmpty(); gVarA = gVarA.a()) {
                        arrayDeque.push((i) gVarA);
                    }
                    return simpleEntry;
                } catch (EmptyStackException unused) {
                    throw new NoSuchElementException();
                }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f23345b) {
            case 0:
                ((Iterator) this.f23346c).remove();
                return;
            case 1:
                ((Iterator) this.f23346c).remove();
                return;
            case 2:
                throw new UnsupportedOperationException("Remove not supported");
            default:
                throw new UnsupportedOperationException("remove called on immutable collection");
        }
    }

    public c(g gVar, Object obj, Comparator comparator) {
        this.f23345b = 3;
        this.f23346c = new ArrayDeque();
        while (!gVar.isEmpty()) {
            int iCompare = obj != null ? comparator.compare(gVar.getKey(), obj) : 1;
            if (iCompare < 0) {
                gVar = gVar.f();
            } else if (iCompare == 0) {
                ((ArrayDeque) this.f23346c).push((i) gVar);
                return;
            } else {
                ((ArrayDeque) this.f23346c).push((i) gVar);
                gVar = gVar.a();
            }
        }
    }

    public c(Iterator it, int i11) {
        this.f23345b = i11;
        switch (i11) {
            case 1:
                it.getClass();
                this.f23346c = it;
                break;
            default:
                this.f23346c = it;
                break;
        }
    }
}
