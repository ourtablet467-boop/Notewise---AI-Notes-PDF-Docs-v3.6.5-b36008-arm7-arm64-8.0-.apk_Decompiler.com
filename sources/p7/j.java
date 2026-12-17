package p7;

import android.graphics.Bitmap;
import i8.l;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f34436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bitmap.Config f34438c;

    public j(e eVar) {
        this.f34436a = eVar;
    }

    @Override // p7.h
    public final void a() {
        this.f34436a.v(this);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (this.f34437b == jVar.f34437b && l.b(this.f34438c, jVar.f34438c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i11 = this.f34437b * 31;
        Bitmap.Config config = this.f34438c;
        return i11 + (config != null ? config.hashCode() : 0);
    }

    public final String toString() {
        return k.c(this.f34437b, this.f34438c);
    }
}
