package e60;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class m0 extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a60.a f17852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a60.a f17853b;

    public m0(a60.a aVar, a60.a aVar2) {
        this.f17852a = aVar;
        this.f17853b = aVar2;
    }

    @Override // e60.a
    public final void f(d60.a decoder, int i11, Object obj) {
        Map builder = (Map) obj;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        g0 g0Var = ((h0) this).f17831c;
        Object objX = decoder.x(g0Var, i11, this.f17852a, null);
        int iC = decoder.C(g0Var);
        if (iC != i11 + 1) {
            throw new IllegalArgumentException(a2.b.e(i11, "Value must follow key in a map, index for key: ", iC, ", returned index for value: ").toString());
        }
        boolean zContainsKey = builder.containsKey(objX);
        a60.a aVar = this.f17853b;
        builder.put(objX, (!zContainsKey || (aVar.getDescriptor().e() instanceof c60.e)) ? decoder.x(g0Var, iC, aVar, null) : decoder.x(g0Var, iC, aVar, p40.a0.b(builder, objX)));
    }

    @Override // a60.a
    public final void serialize(d60.d encoder, Object obj) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        int iD = d(obj);
        g0 g0Var = ((h0) this).f17831c;
        d60.b bVarC = encoder.C(g0Var, iD);
        Iterator itC = c(obj);
        int i11 = 0;
        while (itC.hasNext()) {
            Map.Entry entry = (Map.Entry) itC.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i12 = i11 + 1;
            bVarC.k(g0Var, i11, this.f17852a, key);
            i11 += 2;
            bVarC.k(g0Var, i12, this.f17853b, value);
        }
        bVarC.c(g0Var);
    }
}
