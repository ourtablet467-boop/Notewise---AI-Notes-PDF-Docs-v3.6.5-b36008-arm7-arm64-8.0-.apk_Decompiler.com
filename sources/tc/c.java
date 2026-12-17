package tc;

import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c extends f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f40194d = new c("CharMatcher.any()", 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f40195e = new c("CharMatcher.none()", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f40196c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(String str, int i11) {
        super(str);
        this.f40196c = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // tc.i
    public final boolean b(char c8) {
        switch (this.f40196c) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // tc.d
    /* JADX INFO: renamed from: c */
    public final i negate() {
        switch (this.f40196c) {
            case 0:
                return f40195e;
            default:
                return f40194d;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // tc.d, java.util.function.Predicate
    public final Predicate negate() {
        switch (this.f40196c) {
            case 0:
                return f40195e;
            default:
                return f40194d;
        }
    }
}
