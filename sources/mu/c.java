package mu;

import android.graphics.Matrix;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f29413a;

    public c(Matrix matrix) {
        this.f29413a = matrix;
    }

    @Override // mu.e
    public final Matrix a() {
        return this.f29413a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            return this.f29413a.equals(((c) obj).f29413a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f29413a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "SketchBlockResizeInfo{matrix=" + this.f29413a + "}";
    }
}
