package k8;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f26013a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f26014b = 0;

    public final void a() {
        this.f26014b += 1000;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = this.f26013a;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            sb2.append((o) obj);
            sb2.append(' ');
        }
        sb2.append('[');
        return k2.a.X(sb2, this.f26014b, ']');
    }
}
