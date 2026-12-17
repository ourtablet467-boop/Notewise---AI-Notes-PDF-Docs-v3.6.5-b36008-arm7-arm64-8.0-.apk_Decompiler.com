package lg;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends v40.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map f27698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f27699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f27700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map f27701e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f27702f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f27703g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c f27704h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f27705i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, v40.c cVar2) {
        super(cVar2);
        this.f27704h = cVar;
    }

    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        this.f27703g = obj;
        this.f27705i |= IntCompanionObject.MIN_VALUE;
        return this.f27704h.b(this);
    }
}
