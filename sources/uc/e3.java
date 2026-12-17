package uc;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e3 extends pa.b0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f41174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f41175e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e3(s4 s4Var, Iterator it, int i11) {
        super(it, 1);
        this.f41174d = i11;
        this.f41175e = s4Var;
    }

    @Override // pa.b0
    public final Object a(Object obj) {
        switch (this.f41174d) {
            case 0:
                return new y0(obj, ((m4) this.f41175e).apply(obj));
            case 1:
                return new p4(this, (Map.Entry) obj);
            default:
                return c0.a(((r4) this.f41175e).f41344c, (Collection) obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(Iterator it, m4 m4Var) {
        super(it, 1);
        this.f41174d = 0;
        this.f41175e = m4Var;
    }
}
