package na;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class q7 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final q7 f30490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final q7 f30491e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f30492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ii f30493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ii f30494c;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    static {
        int i11;
        gi giVar = ii.f30201c;
        f30490d = new q7(false, ii.f(new Object[4], 0), ii.f(new Object[4], 0));
        Object[] objArrCopyOf = new Object[4];
        Object[] objArr = new Object[4];
        p5 p5Var = new p5();
        int length = objArrCopyOf.length;
        boolean z5 = true;
        int i12 = 0 + 1;
        if (i12 < 0) {
            throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
        }
        if (i12 <= length) {
            i11 = length;
        } else {
            i11 = (length >> 1) + length + 1;
            if (i11 < i12) {
                int iHighestOneBit = Integer.highestOneBit(0);
                i11 = iHighestOneBit + iHighestOneBit;
            }
            if (i11 < 0) {
                i11 = Integer.MAX_VALUE;
            }
        }
        if (i11 > length) {
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, i11);
        }
        objArrCopyOf[0] = p5Var;
        ii.f(objArrCopyOf, 0 + 1);
        ii.f(objArr, 0);
        f30491e = new q7(z5, ii.f(new Object[4], 0), ii.f(new Object[4], 0));
    }

    public /* synthetic */ q7(boolean z5, b bVar, b bVar2) {
        this.f30492a = z5;
        this.f30493b = bVar;
        this.f30494c = bVar2;
    }
}
