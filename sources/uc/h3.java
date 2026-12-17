package uc;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class h3 extends AbstractMap {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient Set f41205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient Set f41206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient com.google.android.gms.internal.mlkit_vision_digital_ink.s3 f41207d;

    public abstract Set a();

    public Set b() {
        return new v(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set setA = this.f41205b;
        if (setA == null) {
            setA = a();
            this.f41205b = setA;
        }
        return setA;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        Set setB = this.f41206c;
        if (setB == null) {
            setB = b();
            this.f41206c = setB;
        }
        return setB;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        com.google.android.gms.internal.mlkit_vision_digital_ink.s3 s3Var = this.f41207d;
        if (s3Var == null) {
            s3Var = new com.google.android.gms.internal.mlkit_vision_digital_ink.s3(this, 8);
            this.f41207d = s3Var;
        }
        return s3Var;
    }
}
