package z60;

import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends d2 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinkedList f47469j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f47470l;

    public c() {
        LinkedList linkedList = new LinkedList();
        this.f47469j = linkedList;
        linkedList.add(new LinkedList());
        this.f47470l = 0;
    }

    public final void c(int i11) {
        int i12 = this.f47470l;
        LinkedList linkedList = this.f47469j;
        ((LinkedList) linkedList.get(i12)).add(this.f47494b);
        for (int i13 = 1; i13 < i11 - 1; i13++) {
            ((LinkedList) linkedList.get(this.f47470l)).add(null);
        }
        this.f47494b = null;
    }

    public final void d() {
        int i11 = this.f47470l;
        LinkedList linkedList = this.f47469j;
        ((LinkedList) linkedList.get(i11)).add(this.f47494b);
        this.f47494b = null;
        linkedList.add(new LinkedList());
        this.f47470l++;
    }

    public final void e() {
        LinkedList linkedList = this.f47469j;
        if (((LinkedList) linkedList.getLast()).size() != 0 || this.f47494b != null) {
            d();
        }
        this.f47470l = linkedList.size() - 1;
        this.k = ((LinkedList) linkedList.get(0)).size();
        for (int i11 = 1; i11 < this.f47470l; i11++) {
            if (((LinkedList) linkedList.get(i11)).size() > this.k) {
                this.k = ((LinkedList) linkedList.get(i11)).size();
            }
        }
        for (int i12 = 0; i12 < this.f47470l; i12++) {
            int size = ((LinkedList) linkedList.get(i12)).size();
            if (size != this.k && ((LinkedList) linkedList.get(i12)).get(0) != null && ((d) ((LinkedList) linkedList.get(i12)).get(0)).f47476b != 11) {
                LinkedList linkedList2 = (LinkedList) linkedList.get(i12);
                while (size < this.k) {
                    linkedList2.add(null);
                    size++;
                }
            }
        }
    }
}
