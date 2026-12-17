package tc;

import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f40205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final char f40206c;

    public /* synthetic */ e(char c8, int i11) {
        this.f40205b = i11;
        this.f40206c = c8;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // tc.i
    public final boolean b(char c8) {
        switch (this.f40205b) {
            case 0:
                return c8 == this.f40206c;
            default:
                return c8 != this.f40206c;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // tc.d
    /* JADX INFO: renamed from: c */
    public final i negate() {
        switch (this.f40205b) {
            case 0:
                return new e(this.f40206c, 1);
            default:
                return new e(this.f40206c, 0);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // tc.d, java.util.function.Predicate
    public final /* bridge */ /* synthetic */ Predicate negate() {
        switch (this.f40205b) {
            case 0:
                break;
        }
        return negate();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final String toString() {
        switch (this.f40205b) {
            case 0:
                return "CharMatcher.is('" + i.a(this.f40206c) + "')";
            default:
                return "CharMatcher.isNot('" + i.a(this.f40206c) + "')";
        }
    }
}
