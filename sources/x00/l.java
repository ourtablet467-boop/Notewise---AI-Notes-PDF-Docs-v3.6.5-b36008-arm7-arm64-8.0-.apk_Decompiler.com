package x00;

import java.util.LinkedList;
import java.util.ListIterator;
import r60.u;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class l implements u60.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char f44804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f44805b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedList f44806c = new LinkedList();

    public l(char c8) {
        this.f44804a = c8;
    }

    @Override // u60.a
    public final int a(o60.d dVar, o60.d dVar2) {
        int i11 = dVar.f31557g;
        LinkedList<u60.a> linkedList = this.f44806c;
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
        LinkedList<u60.a> linkedList = this.f44806c;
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
        return this.f44804a;
    }

    @Override // u60.a
    public final int d() {
        return this.f44805b;
    }

    @Override // u60.a
    public final char e() {
        return this.f44804a;
    }

    public final void f(u60.a aVar) {
        int iD = aVar.d();
        LinkedList linkedList = this.f44806c;
        ListIterator listIterator = linkedList.listIterator();
        while (listIterator.hasNext()) {
            int iD2 = ((u60.a) listIterator.next()).d();
            if (iD > iD2) {
                listIterator.previous();
                listIterator.add(aVar);
                return;
            } else if (iD == iD2) {
                throw new IllegalArgumentException("Cannot add two delimiter processors for char '" + this.f44804a + "' and minimum length " + iD);
            }
        }
        linkedList.add(aVar);
        this.f44805b = iD;
    }
}
