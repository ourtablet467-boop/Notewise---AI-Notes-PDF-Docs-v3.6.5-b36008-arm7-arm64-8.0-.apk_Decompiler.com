package k8;

import com.caverock.androidsvg.SVGParseException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class k1 extends u0 {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // k8.u0, k8.v0
    public final void k(z0 z0Var) throws SVGParseException {
        if (z0Var instanceof j1) {
            this.f26103i.add(z0Var);
            return;
        }
        throw new SVGParseException("Text content elements cannot contain " + z0Var + " elements.");
    }
}
