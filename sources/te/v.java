package te;

import f00.h1;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import na.ge;
import oa.d0;
import re.i0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class v {
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final Comparator a() {
        ye.p pVar;
        if (!(this instanceof t)) {
            if (!(this instanceof u)) {
                throw new NoWhenBranchMatchedException();
            }
            h1 h1Var = new h1(((u) this).f40341a.c());
            Intrinsics.checkNotNullExpressionValue(h1Var, "comparator(...)");
            return h1Var;
        }
        i0 i0Var = ((t) this).f40340a;
        List listB = i0Var.b();
        Intrinsics.checkNotNullParameter(listB, "<this>");
        Iterator it = new k50.g(listB).iterator();
        do {
            ListIterator listIterator = ((p40.b0) it).f34249b;
            if (!listIterator.hasPrevious()) {
                la.y.a("RealtimePipeline must contain at least one Sort stage (ensured by RewriteStages).", new Object[0]);
                throw null;
            }
            pVar = (ye.p) listIterator.previous();
        } while (!(pVar instanceof ye.o));
        ze.i context = new ze.i(i0Var);
        Intrinsics.checkNotNullParameter(context, "context");
        return new ye.q(((ye.o) pVar).f46324c, context);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final boolean b(we.k doc) {
        Intrinsics.checkNotNullParameter(doc, "doc");
        if (this instanceof t) {
            Intrinsics.checkNotNullParameter(doc, "doc");
            return !((t) this).f40340a.a(ge.c(doc)).isEmpty();
        }
        if (this instanceof u) {
            return ((u) this).f40341a.e(doc);
        }
        throw new NoWhenBranchMatchedException();
    }

    public final i0 c() {
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.google.firebase.firestore.core.QueryOrPipeline.PipelineWrapper");
        return ((t) this).f40340a;
    }

    public final r d() {
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.google.firebase.firestore.core.QueryOrPipeline.QueryWrapper");
        return ((u) this).f40341a;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final d0 e() {
        if (this instanceof t) {
            return new a0(((t) this).f40340a);
        }
        if (!(this instanceof u)) {
            throw new NoWhenBranchMatchedException();
        }
        z zVarG = ((u) this).f40341a.g();
        Intrinsics.checkNotNullExpressionValue(zVarG, "toTarget(...)");
        return new b0(zVarG);
    }

    public abstract String toString();
}
