package w40;

import java.io.Serializable;
import java.util.RandomAccess;
import kotlin.jvm.internal.Intrinsics;
import p40.d;
import p40.i;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends d implements a, RandomAccess, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Enum[] f43858b;

    public b(Enum[] entries) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        this.f43858b = entries;
    }

    @Override // p40.a
    public final int a() {
        return this.f43858b.length;
    }

    @Override // p40.a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum element = (Enum) obj;
        Intrinsics.checkNotNullParameter(element, "element");
        return ((Enum) i.q(this.f43858b, element.ordinal())) == element;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        Enum[] enumArr = this.f43858b;
        int length = enumArr.length;
        if (i11 < 0 || i11 >= length) {
            throw new IndexOutOfBoundsException(a2.b.e(i11, "index: ", length, ", size: "));
        }
        return enumArr[i11];
    }

    @Override // p40.d, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum element = (Enum) obj;
        Intrinsics.checkNotNullParameter(element, "element");
        int iOrdinal = element.ordinal();
        if (((Enum) i.q(this.f43858b, iOrdinal)) == element) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // p40.d, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum element = (Enum) obj;
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(element, "element");
        int iOrdinal = element.ordinal();
        if (((Enum) i.q(this.f43858b, iOrdinal)) == element) {
            return iOrdinal;
        }
        return -1;
    }
}
