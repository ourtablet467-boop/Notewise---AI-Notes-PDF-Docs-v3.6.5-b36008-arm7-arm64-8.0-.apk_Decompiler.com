package g;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f19549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f19550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h.a f19551d;

    public /* synthetic */ g(h hVar, String str, h.a aVar, int i11) {
        this.f19548a = i11;
        this.f19549b = hVar;
        this.f19550c = str;
        this.f19551d = aVar;
    }

    /* JADX WARN: Unreachable blocks removed: 4, instructions: 5 */
    @Override // g.c
    public final void a(Object obj) {
        switch (this.f19548a) {
            case 0:
                h hVar = this.f19549b;
                LinkedHashMap linkedHashMap = hVar.f19553b;
                ArrayList arrayList = hVar.f19555d;
                String str = this.f19550c;
                Object obj2 = linkedHashMap.get(str);
                h.a aVar = this.f19551d;
                if (obj2 == null) {
                    throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + aVar + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
                }
                int iIntValue = ((Number) obj2).intValue();
                arrayList.add(str);
                try {
                    hVar.b(iIntValue, aVar, obj);
                    return;
                } catch (Exception e10) {
                    arrayList.remove(str);
                    throw e10;
                }
            default:
                h hVar2 = this.f19549b;
                ArrayList arrayList2 = hVar2.f19555d;
                LinkedHashMap linkedHashMap2 = hVar2.f19553b;
                String str2 = this.f19550c;
                Object obj3 = linkedHashMap2.get(str2);
                h.a aVar2 = this.f19551d;
                if (obj3 == null) {
                    throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + aVar2 + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
                }
                int iIntValue2 = ((Number) obj3).intValue();
                arrayList2.add(str2);
                try {
                    hVar2.b(iIntValue2, aVar2, obj);
                    return;
                } catch (Exception e11) {
                    arrayList2.remove(str2);
                    throw e11;
                }
        }
    }

    public void b() {
        this.f19549b.f(this.f19550c);
    }
}
