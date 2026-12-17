package c30;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f3997a;

    public s(ArrayList arrayList) {
        this.f3997a = arrayList;
    }

    public final void a(double d11, b10.e eVar, l10.a aVar) {
        ArrayList arrayList = this.f3997a;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            ((s) obj).a(d11, eVar, aVar);
        }
    }

    public final void b(long j11, b10.e eVar, l10.a aVar) {
        ArrayList arrayList = this.f3997a;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            ((s) obj).b(j11, eVar, aVar);
        }
    }
}
