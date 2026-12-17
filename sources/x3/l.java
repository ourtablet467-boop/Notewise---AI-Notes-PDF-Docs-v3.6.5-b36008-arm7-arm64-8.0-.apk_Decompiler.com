package x3;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f44938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f44939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f44940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f44941e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f44942f;

    public l(int i11, int i12, int i13, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.f44938b = i11;
        this.f44939c = i12;
        this.f44940d = i13;
        this.f44941e = iArr;
        this.f44942f = iArr2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l.class == obj.getClass()) {
            l lVar = (l) obj;
            if (this.f44938b == lVar.f44938b && this.f44939c == lVar.f44939c && this.f44940d == lVar.f44940d && Arrays.equals(this.f44941e, lVar.f44941e) && Arrays.equals(this.f44942f, lVar.f44942f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f44942f) + ((Arrays.hashCode(this.f44941e) + ((((((527 + this.f44938b) * 31) + this.f44939c) * 31) + this.f44940d) * 31)) * 31);
    }
}
