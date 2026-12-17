package b8;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class s implements i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f2560b = Collections.newSetFromMap(new WeakHashMap());

    @Override // b8.i
    public final void onDestroy() {
        ArrayList arrayListE = i8.l.e(this.f2560b);
        int size = arrayListE.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayListE.get(i11);
            i11++;
            ((f8.f) obj).onDestroy();
        }
    }

    @Override // b8.i
    public final void onStart() {
        ArrayList arrayListE = i8.l.e(this.f2560b);
        int size = arrayListE.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayListE.get(i11);
            i11++;
            ((f8.f) obj).onStart();
        }
    }

    @Override // b8.i
    public final void onStop() {
        ArrayList arrayListE = i8.l.e(this.f2560b);
        int size = arrayListE.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayListE.get(i11);
            i11++;
            ((f8.f) obj).onStop();
        }
    }
}
