package p40;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import na.sc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class g0 extends v40.h implements d50.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f34265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Iterator f34266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34267e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f34268f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f34269g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f34270h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Iterator f34271i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(Iterator it, t40.c cVar) {
        super(2, cVar);
        this.f34271i = it;
    }

    @Override // v40.a
    public final t40.c create(Object obj, t40.c cVar) {
        g0 g0Var = new g0(this.f34271i, cVar);
        g0Var.f34270h = obj;
        return g0Var;
    }

    @Override // d50.b
    public final Object invoke(Object obj, Object obj2) {
        return ((g0) create((j50.j) obj, (t40.c) obj2)).invokeSuspend(o40.w.f31517a);
    }

    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        int i11;
        int i12;
        ArrayList arrayList;
        Iterator it;
        int i13;
        int i14;
        int i15;
        d0 d0Var;
        Object[] array;
        j50.j jVar = (j50.j) this.f34270h;
        u40.a aVar = u40.a.f40975b;
        int i16 = this.f34269g;
        boolean z5 = true;
        if (i16 != 0) {
            if (i16 != 1) {
                if (i16 != 2) {
                    if (i16 == 3) {
                        i14 = this.f34268f;
                        int i17 = this.f34267e;
                        Iterator it2 = this.f34266d;
                        d0 d0Var2 = (d0) this.f34265c;
                        sc.b(obj);
                        d0Var2.b();
                        while (true) {
                            int i18 = d0Var2.f34260c;
                            Object[] objArr = d0Var2.f34259b;
                            if (!it2.hasNext()) {
                                i15 = i17;
                                d0Var = d0Var2;
                                break;
                            }
                            Object next = it2.next();
                            boolean z11 = z5;
                            if (d0Var2.a() == i18) {
                                throw new IllegalStateException("ring buffer is full");
                            }
                            int i19 = d0Var2.f34261d;
                            int i21 = d0Var2.f34262e;
                            objArr[(i19 + i21) % i18] = next;
                            d0Var2.f34262e = i21 + 1;
                            if (d0Var2.a() == i18) {
                                if (d0Var2.f34262e >= 20) {
                                    ArrayList arrayList2 = new ArrayList(d0Var2);
                                    this.f34270h = jVar;
                                    this.f34265c = d0Var2;
                                    this.f34266d = it2;
                                    this.f34267e = i17;
                                    this.f34268f = i14;
                                    this.f34269g = 3;
                                    jVar.e(arrayList2, this);
                                    u40.a aVar2 = u40.a.f40975b;
                                    return aVar;
                                }
                                int i22 = i18 + (i18 >> 1) + 1;
                                if (i22 > 20) {
                                    i22 = 20;
                                }
                                if (d0Var2.f34261d == 0) {
                                    array = Arrays.copyOf(objArr, i22);
                                    Intrinsics.checkNotNullExpressionValue(array, "copyOf(...)");
                                } else {
                                    array = d0Var2.toArray(new Object[i22]);
                                }
                                d0Var2 = new d0(array, d0Var2.f34262e);
                            }
                            z5 = z11;
                        }
                    } else if (i16 == 4) {
                        i14 = this.f34268f;
                        i15 = this.f34267e;
                        d0Var = (d0) this.f34265c;
                        sc.b(obj);
                        d0Var.b();
                    } else {
                        if (i16 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    }
                    if (d0Var.f34262e > 20) {
                        ArrayList arrayList3 = new ArrayList(d0Var);
                        this.f34270h = jVar;
                        this.f34265c = d0Var;
                        this.f34266d = null;
                        this.f34267e = i15;
                        this.f34268f = i14;
                        this.f34269g = 4;
                        jVar.e(arrayList3, this);
                        u40.a aVar3 = u40.a.f40975b;
                        return aVar;
                    }
                    if (!d0Var.isEmpty()) {
                        this.f34270h = null;
                        this.f34265c = null;
                        this.f34266d = null;
                        this.f34267e = i15;
                        this.f34268f = i14;
                        this.f34269g = 5;
                        jVar.e(d0Var, this);
                        u40.a aVar4 = u40.a.f40975b;
                        return aVar;
                    }
                }
                sc.b(obj);
            } else {
                i11 = this.f34268f;
                int i23 = this.f34267e;
                Iterator it3 = this.f34266d;
                sc.b(obj);
                arrayList = new ArrayList(20);
                it = it3;
                i13 = i23;
                i12 = i11;
            }
            return o40.w.f31517a;
        }
        sc.b(obj);
        i11 = 0;
        i12 = 0;
        arrayList = new ArrayList(20);
        it = this.f34271i;
        i13 = 20;
        while (it.hasNext()) {
            Object next2 = it.next();
            if (i11 > 0) {
                i11--;
            } else {
                arrayList.add(next2);
                if (arrayList.size() == 20) {
                    this.f34270h = jVar;
                    this.f34265c = arrayList;
                    this.f34266d = it;
                    this.f34267e = i13;
                    this.f34268f = i12;
                    this.f34269g = 1;
                    jVar.e(arrayList, this);
                    u40.a aVar5 = u40.a.f40975b;
                    return aVar;
                }
            }
        }
        if (!arrayList.isEmpty()) {
            this.f34270h = null;
            this.f34265c = null;
            this.f34266d = null;
            this.f34267e = i13;
            this.f34268f = i12;
            this.f34269g = 2;
            jVar.e(arrayList, this);
            u40.a aVar6 = u40.a.f40975b;
            return aVar;
        }
        return o40.w.f31517a;
    }
}
