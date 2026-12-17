package k50;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements Iterator, KMappedMarker {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharSequence f25835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25837d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25838e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f25839f;

    public e(CharSequence string) {
        Intrinsics.checkNotNullParameter(string, "string");
        this.f25835b = string;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i11;
        int i12;
        int i13 = this.f25836c;
        if (i13 != 0) {
            return i13 == 1;
        }
        if (this.f25839f < 0) {
            this.f25836c = 2;
            return false;
        }
        CharSequence charSequence = this.f25835b;
        int length = charSequence.length();
        int length2 = charSequence.length();
        for (int i14 = this.f25837d; i14 < length2; i14++) {
            char cCharAt = charSequence.charAt(i14);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i11 = (cCharAt == '\r' && (i12 = i14 + 1) < charSequence.length() && charSequence.charAt(i12) == '\n') ? 2 : 1;
                length = i14;
                this.f25836c = 1;
                this.f25839f = i11;
                this.f25838e = length;
                return true;
            }
        }
        i11 = -1;
        this.f25836c = 1;
        this.f25839f = i11;
        this.f25838e = length;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f25836c = 0;
        int i11 = this.f25838e;
        int i12 = this.f25837d;
        this.f25837d = this.f25839f + i11;
        return this.f25835b.subSequence(i12, i11).toString();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
