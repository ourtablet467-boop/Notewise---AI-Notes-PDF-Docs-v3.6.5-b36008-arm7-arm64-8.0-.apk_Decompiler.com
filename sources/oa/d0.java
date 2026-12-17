package oa;

import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class d0 {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public String a() {
        if (this instanceof te.a0) {
            return p40.p.D(((te.a0) this).f40264a.b(), "|", null, null, new p6.g(10), 30);
        }
        if (!(this instanceof te.b0)) {
            throw new NoWhenBranchMatchedException();
        }
        te.z zVar = ((te.b0) this).f40268a;
        String str = zVar.f40351e;
        long j11 = zVar.f40352f;
        te.c cVar = zVar.f40354h;
        te.c cVar2 = zVar.f40353g;
        String string = zVar.f40347a;
        if (string == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(zVar.f40350d.c());
            if (str != null) {
                sb2.append("|cg:");
                sb2.append(str);
            }
            sb2.append("|f:");
            Iterator it = zVar.f40349c.iterator();
            while (it.hasNext()) {
                sb2.append(((te.j) it.next()).a());
            }
            sb2.append("|ob:");
            for (te.p pVar : zVar.f40348b) {
                sb2.append(pVar.f40317b.c());
                sb2.append(z.d.b(pVar.f40316a, 1) ? "asc" : "desc");
            }
            if (j11 != -1) {
                sb2.append("|l:");
                sb2.append(j11);
            }
            String str2 = "a:";
            if (cVar2 != null) {
                sb2.append("|lb:");
                sb2.append(cVar2.f40269a ? "b:" : str2);
                sb2.append(cVar2.a());
            }
            if (cVar != null) {
                sb2.append("|ub:");
                if (!cVar.f40269a) {
                    str2 = "b:";
                }
                sb2.append(str2);
                sb2.append(cVar.a());
            }
            string = sb2.toString();
            zVar.f40347a = string;
        }
        Intrinsics.checkNotNullExpressionValue(string, "getCanonicalId(...)");
        return string;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public we.m b() {
        String[] strArrB;
        if (this instanceof te.a0) {
            re.i0 i0Var = ((te.a0) this).f40264a;
            if (c0.c(i0Var) == te.q.f40320d && (strArrB = c0.b(i0Var)) != null && strArrB.length == 1) {
                return we.m.m(strArrB[0]);
            }
        } else {
            if (!(this instanceof te.b0)) {
                throw new NoWhenBranchMatchedException();
            }
            te.z zVar = ((te.b0) this).f40268a;
            if (zVar.d()) {
                return zVar.f40350d;
            }
        }
        return null;
    }

    public te.z c() {
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.google.firebase.firestore.core.TargetOrPipeline.TargetWrapper");
        return ((te.b0) this).f40268a;
    }
}
