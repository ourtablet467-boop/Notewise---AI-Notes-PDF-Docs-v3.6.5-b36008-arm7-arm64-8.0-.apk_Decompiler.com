package dt;

import android.graphics.Bitmap;
import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f17038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bitmap f17039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f17040c = false;

    public a(e eVar, Bitmap bitmap) {
        this.f17038a = eVar;
        this.f17039b = bitmap;
    }

    public final RectF a() {
        return this.f17038a.f17050b.f17044c;
    }

    public final RectF b() {
        return this.f17038a.f17050b.f17045d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            e eVar = ((a) obj).f17038a;
            e eVar2 = this.f17038a;
            if (tc.b.r(eVar2.f17050b.f17043b, eVar.f17050b.f17043b) && tc.b.r(eVar2, eVar)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        e eVar = this.f17038a;
        return Arrays.hashCode(new Object[]{eVar.f17050b.f17043b, eVar});
    }
}
