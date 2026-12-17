package m7;

import android.content.Context;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import o7.y;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f implements m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f28561b;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public f(m... mVarArr) {
        if (mVarArr.length == 0) {
            throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
        }
        this.f28561b = Arrays.asList(mVarArr);
    }

    @Override // m7.e
    public final void a(MessageDigest messageDigest) {
        Iterator it = this.f28561b.iterator();
        while (it.hasNext()) {
            ((m) it.next()).a(messageDigest);
        }
    }

    @Override // m7.m
    public final y b(Context context, y yVar, int i11, int i12) {
        Iterator it = this.f28561b.iterator();
        y yVar2 = yVar;
        while (it.hasNext()) {
            y yVarB = ((m) it.next()).b(context, yVar2, i11, i12);
            if (yVar2 != null && !yVar2.equals(yVar) && !yVar2.equals(yVarB)) {
                yVar2.b();
            }
            yVar2 = yVarB;
        }
        return yVar2;
    }

    @Override // m7.e
    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f28561b.equals(((f) obj).f28561b);
        }
        return false;
    }

    @Override // m7.e
    public final int hashCode() {
        return this.f28561b.hashCode();
    }
}
