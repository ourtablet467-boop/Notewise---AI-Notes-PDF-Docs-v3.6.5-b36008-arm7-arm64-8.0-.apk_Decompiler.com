package s7;

import com.bumptech.glide.Registry$NoModelLoaderAvailableException;
import java.util.ArrayList;
import java.util.HashSet;
import ko.g0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a0 f39058e = new a0(10);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b0 f39059f = new b0(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g0 f39063d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f39060a = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet f39062c = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a0 f39061b = f39058e;

    public x(g0 g0Var) {
        this.f39063d = g0Var;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final synchronized ArrayList a(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            ArrayList arrayList2 = this.f39060a;
            int size = arrayList2.size();
            int i11 = 0;
            while (true) {
                while (true) {
                    if (i11 < size) {
                        Object obj = arrayList2.get(i11);
                        i11++;
                        w wVar = (w) obj;
                        if (!this.f39062c.contains(wVar)) {
                            if (wVar.f39055a.isAssignableFrom(cls)) {
                                this.f39062c.add(wVar);
                                arrayList.add(wVar.f39057c.A(this));
                                this.f39062c.remove(wVar);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            this.f39062c.clear();
            throw th2;
        }
        return arrayList;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final synchronized r b(Class cls, Class cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = this.f39060a;
            int size = arrayList2.size();
            boolean z5 = false;
            int i11 = 0;
            loop0: while (true) {
                while (i11 < size) {
                    Object obj = arrayList2.get(i11);
                    i11++;
                    w wVar = (w) obj;
                    if (this.f39062c.contains(wVar)) {
                        z5 = true;
                    } else if (wVar.f39055a.isAssignableFrom(cls) && wVar.f39056b.isAssignableFrom(cls2)) {
                        this.f39062c.add(wVar);
                        arrayList.add(wVar.f39057c.A(this));
                        this.f39062c.remove(wVar);
                    }
                }
                break loop0;
            }
            if (arrayList.size() > 1) {
                a0 a0Var = this.f39061b;
                g0 g0Var = this.f39063d;
                a0Var.getClass();
                return new b(2, arrayList, g0Var);
            }
            if (arrayList.size() == 1) {
                return (r) arrayList.get(0);
            }
            if (z5) {
                return f39059f;
            }
            throw new Registry$NoModelLoaderAvailableException("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        } catch (Throwable th2) {
            this.f39062c.clear();
            throw th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final synchronized ArrayList c(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            ArrayList arrayList2 = this.f39060a;
            int size = arrayList2.size();
            int i11 = 0;
            while (true) {
                while (i11 < size) {
                    Object obj = arrayList2.get(i11);
                    i11++;
                    w wVar = (w) obj;
                    if (!arrayList.contains(wVar.f39056b) && wVar.f39055a.isAssignableFrom(cls)) {
                        arrayList.add(wVar.f39056b);
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return arrayList;
    }
}
