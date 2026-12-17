package o60;

import java.util.LinkedList;
import java.util.ListIterator;
import r60.u;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class q implements u60.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char f31629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f31630b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedList f31631c = new LinkedList();

    public q(char c8) {
        this.f31629a = c8;
    }

    @Override // u60.a
    public final int a(d dVar, d dVar2) {
        int i11 = dVar.f31557g;
        LinkedList<u60.a> linkedList = this.f31631c;
        for (u60.a aVar : linkedList) {
            if (aVar.d() <= i11) {
                return aVar.a(dVar, dVar2);
            }
        }
        aVar = (u60.a) linkedList.getFirst();
        return aVar.a(dVar, dVar2);
    }

    @Override // u60.a
    public final void b(u uVar, u uVar2, int i11) {
        LinkedList<u60.a> linkedList = this.f31631c;
        for (u60.a aVar : linkedList) {
            if (aVar.d() <= i11) {
                aVar.b(uVar, uVar2, i11);
            }
        }
        aVar = (u60.a) linkedList.getFirst();
        aVar.b(uVar, uVar2, i11);
    }

    @Override // u60.a
    public final char c() {
        return this.f31629a;
    }

    @Override // u60.a
    public final int d() {
        return this.f31630b;
    }

    @Override // u60.a
    public final char e() {
        return this.f31629a;
    }

    public final void f(u60.a aVar) {
        int iD = aVar.d();
        LinkedList linkedList = this.f31631c;
        ListIterator listIterator = linkedList.listIterator();
        while (listIterator.hasNext()) {
            int iD2 = ((u60.a) listIterator.next()).d();
            if (iD > iD2) {
                listIterator.previous();
                listIterator.add(aVar);
                return;
            } else if (iD == iD2) {
                throw new IllegalArgumentException("Cannot add two delimiter processors for char '" + this.f31629a + "' and minimum length " + iD);
            }
        }
        linkedList.add(aVar);
        this.f31630b = iD;
    }
}
