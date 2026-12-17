package f8;

import android.graphics.drawable.Drawable;
import e8.h;
import i8.l;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e8.c f19108d;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public b() {
        if (!l.i(IntCompanionObject.MIN_VALUE, IntCompanionObject.MIN_VALUE)) {
            throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: -2147483648 and height: -2147483648");
        }
        this.f19106b = IntCompanionObject.MIN_VALUE;
        this.f19107c = IntCompanionObject.MIN_VALUE;
    }

    @Override // f8.f
    public final void b(h hVar) {
    }

    @Override // f8.f
    public final void c(e8.c cVar) {
        this.f19108d = cVar;
    }

    @Override // f8.f
    public final void e(h hVar) {
        hVar.l(this.f19106b, this.f19107c);
    }

    @Override // f8.f
    public void g(Drawable drawable) {
    }

    @Override // f8.f
    public void i(Drawable drawable) {
    }

    @Override // f8.f
    public final e8.c j() {
        return this.f19108d;
    }

    @Override // b8.i
    public final void onDestroy() {
    }

    @Override // b8.i
    public final void onStart() {
    }

    @Override // b8.i
    public final void onStop() {
    }
}
