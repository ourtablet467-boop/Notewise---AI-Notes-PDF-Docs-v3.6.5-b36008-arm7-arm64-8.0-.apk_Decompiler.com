package uc;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class q0 implements Comparable, Serializable {
    public abstract int a(q0 q0Var);

    public abstract void b(StringBuilder sb2);

    public abstract void c(StringBuilder sb2);

    public abstract boolean d();

    public final boolean equals(Object obj) {
        if (obj instanceof q0) {
            try {
                if (a((q0) obj) == 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    public abstract int hashCode();
}
