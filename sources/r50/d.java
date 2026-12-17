package r50;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import n50.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d implements q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t40.i f37721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f37722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p50.a f37723d;

    public d(t40.i iVar, int i11, p50.a aVar) {
        this.f37721b = iVar;
        this.f37722c = i11;
        this.f37723d = aVar;
    }

    @Override // q50.h
    public Object a(q50.i iVar, t40.c cVar) {
        Object objH = e0.h(new c5.b(iVar, this, null, 13), cVar);
        return objH == u40.a.f40975b ? objH : o40.w.f31517a;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    @Override // r50.q
    public final q50.h b(t40.i iVar, int i11, p50.a aVar) {
        t40.i iVar2 = this.f37721b;
        t40.i iVarPlus = iVar.plus(iVar2);
        p50.a aVar2 = p50.a.f34282b;
        p50.a aVar3 = this.f37723d;
        int i12 = this.f37722c;
        if (aVar == aVar2) {
            if (i12 != -3) {
                if (i11 == -3) {
                    i11 = i12;
                } else if (i12 != -2) {
                    if (i11 == -2) {
                        i11 = i12;
                    } else {
                        i11 += i12;
                        if (i11 < 0) {
                            i11 = Integer.MAX_VALUE;
                        }
                    }
                }
            }
            aVar = aVar3;
        }
        return (Intrinsics.areEqual(iVarPlus, iVar2) && i11 == i12 && aVar == aVar3) ? this : d(iVarPlus, i11, aVar);
    }

    public abstract Object c(p50.q qVar, t40.c cVar);

    public abstract d d(t40.i iVar, int i11, p50.a aVar);

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        t40.j jVar = t40.j.f39952b;
        t40.i iVar = this.f37721b;
        if (iVar != jVar) {
            arrayList.add("context=" + iVar);
        }
        int i11 = this.f37722c;
        if (i11 != -3) {
            arrayList.add("capacity=" + i11);
        }
        p50.a aVar = p50.a.f34282b;
        p50.a aVar2 = this.f37723d;
        if (aVar2 != aVar) {
            arrayList.add("onBufferOverflow=" + aVar2);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append('[');
        return n2.q.k(sb2, p40.p.D(arrayList, ", ", null, null, null, 62), ']');
    }
}
