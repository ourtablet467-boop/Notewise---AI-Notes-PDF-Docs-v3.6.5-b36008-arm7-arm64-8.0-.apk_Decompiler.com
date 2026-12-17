package k8;

import android.graphics.Matrix;
import com.caverock.androidsvg.SVGParseException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class y extends x0 implements v0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f26136h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Boolean f26137i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Matrix f26138j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f26139l;

    @Override // k8.v0
    public final List getChildren() {
        return this.f26136h;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // k8.v0
    public final void k(z0 z0Var) throws SVGParseException {
        if (z0Var instanceof q0) {
            this.f26136h.add(z0Var);
            return;
        }
        throw new SVGParseException("Gradient elements cannot contain " + z0Var + " elements.");
    }
}
