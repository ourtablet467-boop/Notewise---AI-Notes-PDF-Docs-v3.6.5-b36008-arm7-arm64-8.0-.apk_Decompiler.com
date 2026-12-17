package ue;

import cf.w;
import java.util.Arrays;
import we.h;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Comparable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f41368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f41369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f41370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f41371e;

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public a(int i11, h hVar, byte[] bArr, byte[] bArr2) {
        this.f41368b = i11;
        if (hVar == null) {
            throw new NullPointerException("Null documentKey");
        }
        this.f41369c = hVar;
        if (bArr == null) {
            throw new NullPointerException("Null arrayValue");
        }
        this.f41370d = bArr;
        if (bArr2 == null) {
            throw new NullPointerException("Null directionalValue");
        }
        this.f41371e = bArr2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        a aVar = (a) obj;
        int iCompare = Integer.compare(this.f41368b, aVar.f41368b);
        if (iCompare != 0) {
            return iCompare;
        }
        int iCompareTo = this.f41369c.compareTo(aVar.f41369c);
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int iC = w.c(this.f41370d, aVar.f41370d);
        return iC != 0 ? iC : w.c(this.f41371e, aVar.f41371e);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f41368b == aVar.f41368b && this.f41369c.equals(aVar.f41369c) && Arrays.equals(this.f41370d, aVar.f41370d) && Arrays.equals(this.f41371e, aVar.f41371e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f41368b ^ 1000003) * 1000003) ^ this.f41369c.f44207b.hashCode()) * 1000003) ^ Arrays.hashCode(this.f41370d)) * 1000003) ^ Arrays.hashCode(this.f41371e);
    }

    public final String toString() {
        return "IndexEntry{indexId=" + this.f41368b + ", documentKey=" + this.f41369c + ", arrayValue=" + Arrays.toString(this.f41370d) + ", directionalValue=" + Arrays.toString(this.f41371e) + "}";
    }
}
