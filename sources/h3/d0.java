package h3;

import android.content.Context;
import android.os.Build;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f21566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f21567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a0 f21568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f21569d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Surface f21570e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f21571f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f21572g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f21573h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f21574i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f21575j;
    public long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f21576l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f21577m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f21578n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f21579o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f21580p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f21581q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f21582r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f21583s;

    public d0(Context context) {
        this.f21567b = context;
        f fVar = new f();
        fVar.f21603a = new e();
        fVar.f21604b = new e();
        fVar.f21606d = -9223372036854775807L;
        this.f21566a = fVar;
        this.f21571f = -1.0f;
        this.f21574i = 1.0f;
        this.f21575j = 0;
    }

    public final void a() {
        Surface surface;
        if (Build.VERSION.SDK_INT >= 30 && (surface = this.f21570e) != null && this.f21575j != Integer.MIN_VALUE && this.f21573h != 0.0f) {
            if (!surface.isValid()) {
                return;
            }
            this.f21573h = 0.0f;
            h.e.k(this.f21570e, 0.0f);
        }
    }

    public final void b() {
        this.f21577m = 0L;
        this.f21581q = -1L;
        this.f21578n = -1L;
        this.k = 0L;
        this.f21576l = 0L;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a5  */
    public final void c() {
        float f10;
        float f11;
        if (Build.VERSION.SDK_INT >= 30) {
            if (this.f21570e == null) {
                return;
            }
            f fVar = this.f21566a;
            if (!fVar.f21603a.a()) {
                f10 = this.f21571f;
            } else if (fVar.f21603a.a()) {
                e eVar = fVar.f21603a;
                long j11 = eVar.f21588e;
                long j12 = 0;
                if (j11 != 0) {
                    j12 = eVar.f21589f / j11;
                }
                f10 = (float) (1.0E9d / j12);
            } else {
                f10 = -1.0f;
            }
            float f12 = this.f21572g;
            if (f10 == f12) {
                return;
            }
            if (f10 != -1.0f && f12 != -1.0f) {
                if (fVar.f21603a.a()) {
                    if ((fVar.f21603a.a() ? fVar.f21603a.f21589f : -9223372036854775807L) >= 5000000000L) {
                        f11 = 0.1f;
                    } else {
                        f11 = 1.0f;
                    }
                } else {
                    f11 = 1.0f;
                }
                if (Math.abs(f10 - this.f21572g) >= f11) {
                    this.f21572g = f10;
                    d(false);
                }
            } else if (f10 != -1.0f || fVar.f21607e >= 30) {
                this.f21572g = f10;
                d(false);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003b  */
    public final void d(boolean z5) {
        Surface surface;
        float f10;
        if (Build.VERSION.SDK_INT >= 30 && (surface = this.f21570e) != null && this.f21575j != Integer.MIN_VALUE) {
            if (!surface.isValid()) {
                return;
            }
            if (this.f21569d) {
                float f11 = this.f21572g;
                if (f11 != -1.0f) {
                    f10 = f11 * this.f21574i;
                } else {
                    f10 = 0.0f;
                }
            } else {
                f10 = 0.0f;
            }
            if (!z5 && this.f21573h == f10) {
                return;
            }
            this.f21573h = f10;
            h.e.k(this.f21570e, f10);
        }
    }
}
