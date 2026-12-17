package l60;

import java.io.File;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class z implements Comparable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f27245c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f27246b;

    static {
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        f27245c = separator;
    }

    public z(k bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        this.f27246b = bytes;
    }

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        int iA = m60.c.a(this);
        k kVar = this.f27246b;
        if (iA == -1) {
            iA = 0;
        } else if (iA < kVar.d() && kVar.i(iA) == 92) {
            iA++;
        }
        int iD = kVar.d();
        int i11 = iA;
        while (iA < iD) {
            if (kVar.i(iA) == 47 || kVar.i(iA) == 92) {
                arrayList.add(kVar.p(i11, iA));
                i11 = iA + 1;
            }
            iA++;
        }
        if (i11 < kVar.d()) {
            arrayList.add(kVar.p(i11, kVar.d()));
        }
        return arrayList;
    }

    public final z b(z other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int iA = m60.c.a(this);
        k kVar = this.f27246b;
        z zVar = iA == -1 ? null : new z(kVar.p(0, iA));
        other.getClass();
        k kVar2 = other.f27246b;
        int iA2 = m60.c.a(other);
        if (!Intrinsics.areEqual(zVar, iA2 != -1 ? new z(kVar2.p(0, iA2)) : null)) {
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + this + " and " + other).toString());
        }
        ArrayList arrayListA = a();
        ArrayList arrayListA2 = other.a();
        int iMin = Math.min(arrayListA.size(), arrayListA2.size());
        int i11 = 0;
        while (i11 < iMin && Intrinsics.areEqual(arrayListA.get(i11), arrayListA2.get(i11))) {
            i11++;
        }
        if (i11 == iMin && kVar.d() == kVar2.d()) {
            return vf.b.g(".");
        }
        if (arrayListA2.subList(i11, arrayListA2.size()).indexOf(m60.c.f28511e) != -1) {
            throw new IllegalArgumentException(("Impossible relative path to resolve: " + this + " and " + other).toString());
        }
        if (Intrinsics.areEqual(kVar2, m60.c.f28510d)) {
            return this;
        }
        h hVar = new h();
        k kVarC = m60.c.c(other);
        if (kVarC == null && (kVarC = m60.c.c(this)) == null) {
            kVarC = m60.c.f(f27245c);
        }
        int size = arrayListA2.size();
        for (int i12 = i11; i12 < size; i12++) {
            hVar.T0(m60.c.f28511e);
            hVar.T0(kVarC);
        }
        int size2 = arrayListA.size();
        while (i11 < size2) {
            hVar.T0((k) arrayListA.get(i11));
            hVar.T0(kVarC);
            i11++;
        }
        return m60.c.d(hVar, false);
    }

    public final z c(String child) {
        Intrinsics.checkNotNullParameter(child, "child");
        h hVar = new h();
        hVar.d1(child);
        return m60.c.b(this, m60.c.d(hVar, false), false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        z other = (z) obj;
        Intrinsics.checkNotNullParameter(other, "other");
        return this.f27246b.compareTo(other.f27246b);
    }

    public final Character d() {
        k kVar = m60.c.f28507a;
        k kVar2 = this.f27246b;
        if (k.g(kVar2, kVar) != -1 || kVar2.d() < 2 || kVar2.i(1) != 58) {
            return null;
        }
        char cI = (char) kVar2.i(0);
        if (('a' > cI || cI >= '{') && ('A' > cI || cI >= '[')) {
            return null;
        }
        return Character.valueOf(cI);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof z) && Intrinsics.areEqual(((z) obj).f27246b, this.f27246b);
    }

    public final int hashCode() {
        return this.f27246b.hashCode();
    }

    public final File toFile() {
        return new File(this.f27246b.t());
    }

    public final String toString() {
        return this.f27246b.t();
    }
}
