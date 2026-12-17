package g5;

import android.database.Observable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class v0 extends Observable {
    public final boolean a() {
        return !((Observable) this).mObservers.isEmpty();
    }

    public final void b() {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((w0) ((Observable) this).mObservers.get(size)).a();
        }
    }

    public final void c(int i11, int i12) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((w0) ((Observable) this).mObservers.get(size)).e(i11, i12);
        }
    }

    public final void d(int i11, int i12, Object obj) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((w0) ((Observable) this).mObservers.get(size)).c(i11, i12, obj);
        }
    }

    public final void e(int i11, int i12) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((w0) ((Observable) this).mObservers.get(size)).d(i11, i12);
        }
    }

    public final void f(int i11, int i12) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((w0) ((Observable) this).mObservers.get(size)).f(i11, i12);
        }
    }

    public final void g() {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((w0) ((Observable) this).mObservers.get(size)).g();
        }
    }
}
