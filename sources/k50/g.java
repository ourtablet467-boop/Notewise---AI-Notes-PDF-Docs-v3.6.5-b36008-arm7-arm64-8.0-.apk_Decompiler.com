package k50;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Matcher;
import ko.b0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends p40.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f25842b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f25843c;

    public g(List delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f25843c = delegate;
    }

    @Override // p40.a
    public final int a() {
        switch (this.f25842b) {
            case 0:
                return ((Matcher) ((b0) this.f25843c).f26540b).groupCount() + 1;
            default:
                return ((List) this.f25843c).size();
        }
    }

    @Override // p40.a, java.util.Collection, java.util.List
    public /* bridge */ boolean contains(Object obj) {
        switch (this.f25842b) {
            case 0:
                if (obj instanceof String) {
                    return super.contains((String) obj);
                }
                return false;
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.List
    public final Object get(int i11) {
        switch (this.f25842b) {
            case 0:
                String strGroup = ((Matcher) ((b0) this.f25843c).f26540b).group(i11);
                return strGroup == null ? "" : strGroup;
            default:
                List list = (List) this.f25843c;
                if (i11 >= 0 && i11 <= p40.m.f(this)) {
                    return list.get(p40.m.f(this) - i11);
                }
                StringBuilder sbM = a2.b.m(i11, "Element index ", " must be in range [");
                sbM.append(new h50.f(0, p40.m.f(this), 1));
                sbM.append("].");
                throw new IndexOutOfBoundsException(sbM.toString());
        }
    }

    @Override // p40.d, java.util.List
    public /* bridge */ int indexOf(Object obj) {
        switch (this.f25842b) {
            case 0:
                if (obj instanceof String) {
                    return super.indexOf((String) obj);
                }
                return -1;
            default:
                return super.indexOf(obj);
        }
    }

    @Override // p40.d, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        switch (this.f25842b) {
            case 1:
                return new p40.b0(this, 0);
            default:
                return super.iterator();
        }
    }

    @Override // p40.d, java.util.List
    public /* bridge */ int lastIndexOf(Object obj) {
        switch (this.f25842b) {
            case 0:
                if (obj instanceof String) {
                    return super.lastIndexOf((String) obj);
                }
                return -1;
            default:
                return super.lastIndexOf(obj);
        }
    }

    @Override // p40.d, java.util.List
    public ListIterator listIterator() {
        switch (this.f25842b) {
            case 1:
                return new p40.b0(this, 0);
            default:
                return super.listIterator();
        }
    }

    @Override // p40.d, java.util.List
    public ListIterator listIterator(int i11) {
        switch (this.f25842b) {
            case 1:
                return new p40.b0(this, i11);
            default:
                return super.listIterator(i11);
        }
    }

    public g(b0 b0Var) {
        this.f25843c = b0Var;
    }
}
