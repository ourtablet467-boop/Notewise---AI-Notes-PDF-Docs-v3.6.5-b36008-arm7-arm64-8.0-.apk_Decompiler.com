package ev;

import cy.g7;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedList f18490b = new LinkedList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18491c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f18492d = 0.0f;

    public d(g7 g7Var) {
        this.f18489a = Math.max(3, g7Var.p().w() * 3);
    }

    public static float a(d dVar, float f10) {
        float f11 = dVar.f18492d;
        int i11 = dVar.f18491c;
        float f12 = (f11 * i11) + f10;
        int i12 = i11 + 1;
        dVar.f18491c = i12;
        dVar.f18492d = f12 / i12;
        LinkedList linkedList = dVar.f18490b;
        linkedList.offerLast(Float.valueOf(f10));
        while (linkedList.size() > dVar.f18489a) {
            linkedList.pollFirst();
        }
        return linkedList.isEmpty() ? f10 : ((Float) linkedList.stream().reduce(Float.valueOf(0.0f), new o(1))).floatValue() / linkedList.size();
    }
}
