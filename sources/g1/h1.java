package g1;

import com.yygg.note.app.database.room.AppRoomDatabase_Impl;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import la.h8;
import na.db;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h1 implements d50.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f19671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f19673d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f19674e;

    public /* synthetic */ h1(Object obj, Object obj2, Object obj3, int i11) {
        this.f19671b = i11;
        this.f19672c = obj;
        this.f19673d = obj2;
        this.f19674e = obj3;
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    @Override // d50.a
    public final Object invoke(Object obj) throws Exception {
        switch (this.f19671b) {
            case 0:
                c60.g gVar = (c60.g) this.f19672c;
                pf.p pVar = (pf.p) this.f19673d;
                j jVar = (j) this.f19674e;
                Throwable th2 = (Throwable) obj;
                gVar.invoke(th2);
                p50.e eVar = (p50.e) pVar.f35394e;
                eVar.k(th2, false);
                while (true) {
                    Object objE = eVar.e();
                    if (objE instanceof p50.k) {
                        objE = null;
                    }
                    if (objE == null) {
                        return o40.w.f31517a;
                    }
                    jVar.invoke(objE, th2);
                }
                break;
            case 1:
                px.d dVar = (px.d) this.f19672c;
                String str = (String) this.f19673d;
                px.a aVar = (px.a) this.f19674e;
                p5.c cVarP0 = ((p5.a) obj).P0("UPDATE RMFileSyncQueue SET state = ? WHERE fileId = ? AND operationType = ?");
                try {
                    cVarP0.c(1, dVar.getNumber());
                    if (str == null) {
                        cVarP0.g(2);
                    } else {
                        cVarP0.a0(2, str);
                    }
                    cVarP0.c(3, aVar == null ? 0 : aVar.getNumber());
                    cVarP0.H0();
                    cVarP0.close();
                } catch (Throwable th3) {
                    cVarP0.close();
                    throw th3;
                }
                break;
            case 2:
                px.d dVar2 = (px.d) this.f19672c;
                String str2 = (String) this.f19673d;
                px.b bVar = (px.b) this.f19674e;
                p5.c cVarP1 = ((p5.a) obj).P0("UPDATE RMNoteWriteQueue SET state = ? WHERE noteId = ? AND operationType = ?");
                try {
                    cVarP1.c(1, dVar2.getNumber());
                    if (str2 == null) {
                        cVarP1.g(2);
                    } else {
                        cVarP1.a0(2, str2);
                    }
                    cVarP1.c(3, h8.b(bVar));
                    cVarP1.H0();
                    cVarP1.close();
                } catch (Throwable th4) {
                    cVarP1.close();
                    throw th4;
                }
                break;
            case 3:
                ko.x xVar = (ko.x) this.f19672c;
                List<eo.g> list = (List) this.f19673d;
                px.d dVar3 = (px.d) this.f19674e;
                xVar.getClass();
                for (eo.g gVar2 : list) {
                    xVar.i(gVar2.f18181d, gVar2.f18178a, gVar2.f18179b, dVar3);
                }
                return o40.w.f31517a;
            case 4:
                ko.e0 e0Var = (ko.e0) this.f19672c;
                List<eo.j> list2 = (List) this.f19673d;
                px.d dVar4 = (px.d) this.f19674e;
                for (eo.j jVar2 : list2) {
                    db.c((AppRoomDatabase_Impl) e0Var.f26560b, false, true, new ko.w(dVar4, jVar2.f18189a, jVar2.f18190b, jVar2.f18191c, 1));
                }
                return o40.w.f31517a;
            case 5:
                ko.g0 g0Var = (ko.g0) this.f19672c;
                List<eo.k> list3 = (List) this.f19673d;
                px.d dVar5 = (px.d) this.f19674e;
                g0Var.getClass();
                for (eo.k kVar : list3) {
                    g0Var.A(kVar.f18197d, kVar.f18195b, kVar.f18194a, dVar5);
                }
                return o40.w.f31517a;
            default:
                w4.f fVar = (w4.f) this.f19672c;
                s1.c0 c0Var = (s1.c0) this.f19673d;
                u4.j jVar3 = (u4.j) this.f19674e;
                androidx.lifecycle.w wVar = (androidx.lifecycle.w) obj;
                ArrayList arrayList = fVar.f43847g;
                boolean z5 = false;
                if (arrayList == null || !arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj2 = arrayList.get(i11);
                        i11++;
                        if (Intrinsics.areEqual(((o40.h) obj2).f31491b, c0Var.B)) {
                            z5 = true;
                            break;
                        }
                    }
                }
                if (wVar != null && !z5) {
                    s1.m1 m1VarZ = c0Var.z();
                    m1VarZ.b();
                    androidx.lifecycle.y yVar = m1VarZ.f38714f;
                    if (yVar.f1086d.a(androidx.lifecycle.o.f1052d)) {
                        yVar.a((androidx.lifecycle.v) fVar.f43849i.invoke(jVar3));
                    }
                }
                return o40.w.f31517a;
        }
        return null;
    }
}
