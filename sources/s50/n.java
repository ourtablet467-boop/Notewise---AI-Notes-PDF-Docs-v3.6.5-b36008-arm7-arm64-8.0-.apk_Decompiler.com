package s50;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f38971e = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f38972f = AtomicLongFieldUpdater.newUpdater(n.class, "_state$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final g60.v f38973g = new g60.v("REMOVE_FROZEN", 4);
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f38974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f38975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f38976c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f38977d;

    public n(int i11, boolean z5) {
        this.f38974a = i11;
        this.f38975b = z5;
        int i12 = i11 - 1;
        this.f38976c = i12;
        this.f38977d = new AtomicReferenceArray(i11);
        if (i12 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i11 & i12) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final int a(Object obj) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f38972f;
            long j11 = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j11) != 0) {
                return (2305843009213693952L & j11) != 0 ? 2 : 1;
            }
            int i11 = (int) (1073741823 & j11);
            int i12 = (int) ((1152921503533105152L & j11) >> 30);
            int i13 = this.f38976c;
            if (((i12 + 2) & i13) == (i11 & i13)) {
                return 1;
            }
            boolean z5 = this.f38975b;
            AtomicReferenceArray atomicReferenceArray = this.f38977d;
            if (z5 || atomicReferenceArray.get(i12 & i13) == null) {
                if (f38972f.compareAndSet(this, j11, ((-1152921503533105153L) & j11) | (((long) ((i12 + 1) & 1073741823)) << 30))) {
                    atomicReferenceArray.set(i12 & i13, obj);
                    n nVarC = this;
                    while (true) {
                        if ((atomicLongFieldUpdater.get(nVarC) & 1152921504606846976L) == 0) {
                            return 0;
                        }
                        nVarC = nVarC.c();
                        AtomicReferenceArray atomicReferenceArray2 = nVarC.f38977d;
                        int i14 = nVarC.f38976c & i12;
                        Object obj2 = atomicReferenceArray2.get(i14);
                        if ((obj2 instanceof m) && ((m) obj2).f38970a == i12) {
                            atomicReferenceArray2.set(i14, obj);
                        } else {
                            nVarC = null;
                        }
                        if (nVarC == null) {
                            return 0;
                        }
                    }
                }
            } else {
                int i15 = this.f38974a;
                if (i15 < 1024 || ((i12 - i11) & 1073741823) > (i15 >> 1)) {
                    return 1;
                }
            }
        }
    }

    public final boolean b() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j11;
        do {
            atomicLongFieldUpdater = f38972f;
            j11 = atomicLongFieldUpdater.get(this);
            if ((j11 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j11) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j11, 2305843009213693952L | j11));
        return true;
    }

    public final n c() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j11;
        n nVar;
        while (true) {
            atomicLongFieldUpdater = f38972f;
            j11 = atomicLongFieldUpdater.get(this);
            if ((j11 & 1152921504606846976L) != 0) {
                nVar = this;
                break;
            }
            long j12 = 1152921504606846976L | j11;
            nVar = this;
            if (atomicLongFieldUpdater.compareAndSet(nVar, j11, j12)) {
                j11 = j12;
                break;
            }
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f38971e;
            n nVar2 = (n) atomicReferenceFieldUpdater.get(this);
            if (nVar2 != null) {
                return nVar2;
            }
            n nVar3 = new n(nVar.f38974a * 2, nVar.f38975b);
            int i11 = (int) (1073741823 & j11);
            int i12 = (int) ((1152921503533105152L & j11) >> 30);
            while (true) {
                int i13 = nVar.f38976c;
                int i14 = i11 & i13;
                if (i14 == (i13 & i12)) {
                    break;
                }
                Object mVar = nVar.f38977d.get(i14);
                if (mVar == null) {
                    mVar = new m(i11);
                }
                nVar3.f38977d.set(nVar3.f38976c & i11, mVar);
                i11++;
            }
            atomicLongFieldUpdater.set(nVar3, (-1152921504606846977L) & j11);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, nVar3) && atomicReferenceFieldUpdater.get(this) == null) {
            }
        }
    }

    public final Object d() {
        n nVarC = this;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f38972f;
            long j11 = atomicLongFieldUpdater.get(nVarC);
            if ((j11 & 1152921504606846976L) != 0) {
                return f38973g;
            }
            int i11 = (int) (j11 & 1073741823);
            int i12 = nVarC.f38976c;
            int i13 = i11 & i12;
            if ((((int) ((1152921503533105152L & j11) >> 30)) & i12) != i13) {
                AtomicReferenceArray atomicReferenceArray = nVarC.f38977d;
                Object obj = atomicReferenceArray.get(i13);
                boolean z5 = nVarC.f38975b;
                if (obj == null) {
                    if (z5) {
                    }
                } else if (!(obj instanceof m)) {
                    long j12 = (i11 + 1) & 1073741823;
                    if (f38972f.compareAndSet(nVarC, j11, (j11 & (-1073741824)) | j12)) {
                        atomicReferenceArray.set(i13, null);
                        return obj;
                    }
                    nVarC = this;
                    if (z5) {
                        while (true) {
                            long j13 = atomicLongFieldUpdater.get(nVarC);
                            int i14 = (int) (j13 & 1073741823);
                            if ((j13 & 1152921504606846976L) != 0) {
                                nVarC = nVarC.c();
                            } else {
                                n nVar = nVarC;
                                if (f38972f.compareAndSet(nVar, j13, (j13 & (-1073741824)) | j12)) {
                                    nVar.f38977d.set(i14 & nVar.f38976c, null);
                                    nVarC = null;
                                } else {
                                    nVarC = nVar;
                                }
                            }
                            if (nVarC == null) {
                                return obj;
                            }
                        }
                    }
                }
            }
            return null;
        }
    }
}
