package j50;

import androidx.lifecycle.w0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import na.e0;
import na.ge;
import p40.s;
import ud.mSe.SRcMOMBVE;

/* JADX INFO: loaded from: classes5.dex */
public abstract class k extends e0 {
    public static a a(Iterator it) {
        Intrinsics.checkNotNullParameter(it, "<this>");
        a50.d dVar = new a50.d(it, 2);
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        return new a(dVar);
    }

    public static i b(i iVar, int i11) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException(a2.b.f(i11, "Requested element count ", " is less than zero.").toString());
        }
        if (i11 == 0) {
            return iVar;
        }
        return iVar instanceof d ? ((d) iVar).b(i11) : new c(iVar, i11, 0);
    }

    public static g c(m mVar) {
        Intrinsics.checkNotNullParameter(mVar, "<this>");
        c60.k predicate = new c60.k(10);
        Intrinsics.checkNotNullParameter(mVar, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        g gVar = new g(mVar, false, predicate);
        Intrinsics.checkNotNull(gVar, "null cannot be cast to non-null type kotlin.sequences.Sequence<T of kotlin.sequences.SequencesKt___SequencesKt.filterNotNull>");
        return gVar;
    }

    public static i d(d50.a nextFunction, Object obj) {
        Intrinsics.checkNotNullParameter(nextFunction, "nextFunction");
        return obj == null ? e.f24835a : new m(nextFunction, new w0(obj, 14));
    }

    public static String e(i iVar, String separator) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Intrinsics.checkNotNullParameter(separator, "separator");
        Intrinsics.checkNotNullParameter("", "prefix");
        Intrinsics.checkNotNullParameter("", "postfix");
        Intrinsics.checkNotNullParameter("...", "truncated");
        StringBuilder buffer = new StringBuilder();
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(separator, "separator");
        Intrinsics.checkNotNullParameter("", "prefix");
        Intrinsics.checkNotNullParameter("", "postfix");
        Intrinsics.checkNotNullParameter("...", "truncated");
        buffer.append((CharSequence) "");
        int i11 = 0;
        for (Object obj : iVar) {
            i11++;
            if (i11 > 1) {
                buffer.append((CharSequence) separator);
            }
            k50.k.a(buffer, obj, null);
        }
        buffer.append((CharSequence) "");
        return buffer.toString();
    }

    public static i g(i iVar, int i11) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException(a2.b.f(i11, "Requested element count ", " is less than zero.").toString());
        }
        if (i11 == 0) {
            return e.f24835a;
        }
        return iVar instanceof d ? ((d) iVar).a(i11) : new c(iVar, i11, 1);
    }

    public static List h(i iVar) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Iterator it = iVar.iterator();
        if (!it.hasNext()) {
            return s.f34277b;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return ge.c(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static m f(i iVar, d50.a transform) {
        Intrinsics.checkNotNullParameter(iVar, SRcMOMBVE.ieDzSdAXc);
        Intrinsics.checkNotNullParameter(transform, "transform");
        return new m(iVar, transform, 1);
    }
}
