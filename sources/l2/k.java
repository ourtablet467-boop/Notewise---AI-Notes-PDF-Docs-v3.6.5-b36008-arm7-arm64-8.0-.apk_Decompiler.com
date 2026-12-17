package l2;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class k implements j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h f26961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h f26962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h f26963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h f26964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ByteBuffer f26965f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ByteBuffer f26966g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f26967h;

    public k() {
        ByteBuffer byteBuffer = j.f26960a;
        this.f26965f = byteBuffer;
        this.f26966g = byteBuffer;
        h hVar = h.f26953e;
        this.f26963d = hVar;
        this.f26964e = hVar;
        this.f26961b = hVar;
        this.f26962c = hVar;
    }

    @Override // l2.j
    public boolean a() {
        return this.f26967h && this.f26966g == j.f26960a;
    }

    @Override // l2.j
    public ByteBuffer b() {
        ByteBuffer byteBuffer = this.f26966g;
        this.f26966g = j.f26960a;
        return byteBuffer;
    }

    @Override // l2.j
    public final h c(h hVar) {
        this.f26963d = hVar;
        this.f26964e = h(hVar);
        return isActive() ? this.f26964e : h.f26953e;
    }

    @Override // l2.j
    public final void e() {
        this.f26967h = true;
        j();
    }

    @Override // l2.j
    public final void f(i iVar) {
        this.f26966g = j.f26960a;
        this.f26967h = false;
        this.f26961b = this.f26963d;
        this.f26962c = this.f26964e;
        i();
    }

    public abstract h h(h hVar);

    public void i() {
    }

    @Override // l2.j
    public boolean isActive() {
        return this.f26964e != h.f26953e;
    }

    public void j() {
    }

    public void k() {
    }

    public final ByteBuffer l(int i11) {
        if (this.f26965f.capacity() < i11) {
            this.f26965f = ByteBuffer.allocateDirect(i11).order(ByteOrder.nativeOrder());
        } else {
            this.f26965f.clear();
        }
        ByteBuffer byteBuffer = this.f26965f;
        this.f26966g = byteBuffer;
        return byteBuffer;
    }

    @Override // l2.j
    public final void reset() {
        ByteBuffer byteBuffer = j.f26960a;
        this.f26966g = byteBuffer;
        this.f26967h = false;
        this.f26965f = byteBuffer;
        h hVar = h.f26953e;
        this.f26963d = hVar;
        this.f26964e = hVar;
        this.f26961b = hVar;
        this.f26962c = hVar;
        k();
    }
}
