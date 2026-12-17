package ma;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class t2 implements Iterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f29068b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CharSequence f29070d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z1 f29073g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f29069c = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f29071e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f29072f = Integer.MAX_VALUE;

    public t2(CharSequence charSequence, z1 z1Var) {
        this.f29073g = z1Var;
        this.f29070d = charSequence;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i11;
        int i12 = this.f29069c;
        if (i12 == 4) {
            throw new IllegalStateException();
        }
        int i13 = i12 - 1;
        String string = null;
        if (i12 == 0) {
            throw null;
        }
        boolean z5 = true;
        if (i13 != 0) {
            if (i13 != 2) {
                this.f29069c = 4;
                int i14 = this.f29071e;
                loop0: while (true) {
                    while (true) {
                        int i15 = this.f29071e;
                        if (i15 == -1) {
                            this.f29069c = 3;
                            break loop0;
                        }
                        z1 z1Var = this.f29073g;
                        CharSequence charSequence = this.f29070d;
                        int iG = z1Var.G(i15, charSequence);
                        if (iG == -1) {
                            iG = charSequence.length();
                            this.f29071e = -1;
                            i11 = -1;
                        } else {
                            i11 = iG + 1;
                            this.f29071e = i11;
                        }
                        if (i11 != i14) {
                            if (i14 < iG) {
                                charSequence.charAt(i14);
                            }
                            if (i14 < iG) {
                                charSequence.charAt(iG - 1);
                            }
                            int i16 = this.f29072f;
                            if (i16 == 1) {
                                iG = charSequence.length();
                                this.f29071e = -1;
                                if (iG > i14) {
                                    charSequence.charAt(iG - 1);
                                }
                                string = charSequence.subSequence(i14, iG).toString();
                                break loop0;
                            }
                            this.f29072f = i16 - 1;
                            string = charSequence.subSequence(i14, iG).toString();
                            break loop0;
                        }
                        int i17 = i11 + 1;
                        this.f29071e = i17;
                        if (i17 > charSequence.length()) {
                            this.f29071e = -1;
                        }
                    }
                }
                this.f29068b = string;
                if (this.f29069c != 3) {
                    this.f29069c = 1;
                    return true;
                }
            }
            z5 = false;
        }
        return z5;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f29069c = 2;
        String str = this.f29068b;
        this.f29068b = null;
        return str;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
