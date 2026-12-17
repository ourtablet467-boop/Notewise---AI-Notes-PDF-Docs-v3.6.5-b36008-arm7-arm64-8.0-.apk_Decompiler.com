package oe;

import java.util.Date;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d implements ne.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f32539g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f32540h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f32542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f32543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f32544d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f32545e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f32538f = new a(0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f32541i = new c();

    /* JADX WARN: Type inference failed for: r0v1, types: [oe.b] */
    /* JADX WARN: Type inference failed for: r0v2, types: [oe.b] */
    static {
        final int i11 = 0;
        f32539g = new me.e() { // from class: oe.b
            /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
            @Override // me.a
            public final void a(Object obj, Object obj2) {
                switch (i11) {
                    case 0:
                        ((me.f) obj2).c((String) obj);
                        break;
                    default:
                        ((me.f) obj2).d(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final int i12 = 1;
        f32540h = new me.e() { // from class: oe.b
            /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
            @Override // me.a
            public final void a(Object obj, Object obj2) {
                switch (i12) {
                    case 0:
                        ((me.f) obj2).c((String) obj);
                        break;
                    default:
                        ((me.f) obj2).d(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public d() {
        HashMap map = new HashMap();
        this.f32542b = map;
        HashMap map2 = new HashMap();
        this.f32543c = map2;
        this.f32544d = f32538f;
        this.f32545e = false;
        map2.put(String.class, f32539g);
        map.remove(String.class);
        map2.put(Boolean.class, f32540h);
        map.remove(Boolean.class);
        map2.put(Date.class, f32541i);
        map.remove(Date.class);
    }

    @Override // ne.a
    public final ne.a a(Class cls, me.c cVar) {
        this.f32542b.put(cls, cVar);
        this.f32543c.remove(cls);
        return this;
    }
}
