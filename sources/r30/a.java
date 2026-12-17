package r30;

import b40.c;
import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import na.eh;
import z30.m;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f37638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f37639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f37640d;

    public /* synthetic */ a(int i11) {
        this.f37638b = i11;
    }

    public final boolean a(b bVar) {
        switch (this.f37638b) {
            case 0:
                if (!this.f37639c) {
                    synchronized (this) {
                        try {
                            if (!this.f37639c) {
                                c cVar = (c) this.f37640d;
                                if (cVar == null) {
                                    cVar = new c(0);
                                    int iNumberOfLeadingZeros = 1 << (32 - Integer.numberOfLeadingZeros(15));
                                    cVar.f2466c = iNumberOfLeadingZeros - 1;
                                    cVar.f2468e = (int) (0.75f * iNumberOfLeadingZeros);
                                    cVar.f2469f = new Object[iNumberOfLeadingZeros];
                                    this.f37640d = cVar;
                                }
                                cVar.b(bVar);
                                return true;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                bVar.dispose();
                return false;
            default:
                if (!this.f37639c) {
                    synchronized (this) {
                        try {
                            if (!this.f37639c) {
                                LinkedList linkedList = (LinkedList) this.f37640d;
                                if (linkedList == null) {
                                    linkedList = new LinkedList();
                                    this.f37640d = linkedList;
                                }
                                linkedList.add(bVar);
                                return true;
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
                bVar.dispose();
                return false;
        }
    }

    public final boolean b(b bVar) {
        switch (this.f37638b) {
            case 0:
                if (this.f37639c) {
                    return false;
                }
                synchronized (this) {
                    try {
                        if (this.f37639c) {
                            return false;
                        }
                        c cVar = (c) this.f37640d;
                        if (cVar != null) {
                            Object[] objArr = (Object[]) cVar.f2469f;
                            int i11 = cVar.f2466c;
                            int iHashCode = bVar.hashCode() * (-1640531527);
                            int i12 = (iHashCode ^ (iHashCode >>> 16)) & i11;
                            Object obj = objArr[i12];
                            if (obj != null) {
                                if (obj.equals(bVar)) {
                                    cVar.h(i12, i11, objArr);
                                } else {
                                    while (true) {
                                        i12 = (i12 + 1) & i11;
                                        Object obj2 = objArr[i12];
                                        if (obj2 == null) {
                                            break;
                                        }
                                        if (obj2.equals(bVar)) {
                                            cVar.h(i12, i11, objArr);
                                        }
                                    }
                                }
                                return true;
                            }
                        }
                        return false;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            default:
                boolean z5 = false;
                if (!this.f37639c) {
                    synchronized (this) {
                        try {
                            if (!this.f37639c) {
                                LinkedList linkedList = (LinkedList) this.f37640d;
                                if (linkedList != null && linkedList.remove(bVar)) {
                                    z5 = true;
                                }
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    break;
                }
                return z5;
        }
    }

    public final boolean c(b bVar) {
        switch (this.f37638b) {
            case 0:
                if (!b(bVar)) {
                    return false;
                }
                bVar.dispose();
                return true;
            default:
                if (!b(bVar)) {
                    return false;
                }
                ((m) bVar).dispose();
                return true;
        }
    }

    @Override // r30.b
    public final void dispose() {
        switch (this.f37638b) {
            case 0:
                if (this.f37639c) {
                    return;
                }
                synchronized (this) {
                    try {
                        if (!this.f37639c) {
                            this.f37639c = true;
                            c cVar = (c) this.f37640d;
                            ArrayList arrayList = null;
                            this.f37640d = null;
                            if (cVar != null) {
                                for (Object obj : (Object[]) cVar.f2469f) {
                                    if (obj instanceof b) {
                                        try {
                                            ((b) obj).dispose();
                                        } catch (Throwable th2) {
                                            eh.a(th2);
                                            if (arrayList == null) {
                                                arrayList = new ArrayList();
                                            }
                                            arrayList.add(th2);
                                        }
                                    }
                                }
                                if (arrayList != null) {
                                    if (arrayList.size() != 1) {
                                        throw new CompositeException(arrayList);
                                    }
                                    throw b40.b.b((Throwable) arrayList.get(0));
                                }
                            }
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return;
            default:
                if (this.f37639c) {
                    return;
                }
                synchronized (this) {
                    try {
                        if (!this.f37639c) {
                            this.f37639c = true;
                            LinkedList linkedList = (LinkedList) this.f37640d;
                            ArrayList arrayList2 = null;
                            this.f37640d = null;
                            if (linkedList != null) {
                                Iterator it = linkedList.iterator();
                                while (it.hasNext()) {
                                    try {
                                        ((b) it.next()).dispose();
                                    } catch (Throwable th4) {
                                        eh.a(th4);
                                        if (arrayList2 == null) {
                                            arrayList2 = new ArrayList();
                                        }
                                        arrayList2.add(th4);
                                    }
                                }
                                if (arrayList2 != null) {
                                    if (arrayList2.size() != 1) {
                                        throw new CompositeException(arrayList2);
                                    }
                                    throw b40.b.b((Throwable) arrayList2.get(0));
                                }
                            }
                        }
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
                return;
        }
    }
}
