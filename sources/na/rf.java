package na;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class rf {
    /* JADX WARN: Code duplicated, block: B:13:0x001f A[FALL_THROUGH] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1091)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public static boolean a(int r5, java.lang.CharSequence r6) {
        /*
            int r1 = r6.length()
            r0 = r1
            if (r5 >= r0) goto L23
            java.lang.String r2 = "Smob - Mod obfuscation tool v4.6 by Kirlif'"
            char r1 = r6.charAt(r5)
            r5 = r1
            switch(r5) {
                case 33: goto L1f;
                case 34: goto L1f;
                case 35: goto L1f;
                case 36: goto L1f;
                case 37: goto L1f;
                case 38: goto L1f;
                case 39: goto L1f;
                case 40: goto L1f;
                case 41: goto L1f;
                case 42: goto L1f;
                case 43: goto L1f;
                case 44: goto L1f;
                case 45: goto L1f;
                case 46: goto L1f;
                case 47: goto L1f;
                default: goto L11;
            }
        L11:
            r2 = 5
            switch(r5) {
                case 58: goto L1f;
                case 59: goto L1f;
                case 60: goto L1f;
                case 61: goto L1f;
                case 62: goto L1f;
                case 63: goto L1f;
                case 64: goto L1f;
                default: goto L15;
            }
        L15:
            r3 = 6
            switch(r5) {
                case 91: goto L1f;
                case 92: goto L1f;
                case 93: goto L1f;
                case 94: goto L1f;
                case 95: goto L1f;
                case 96: goto L1f;
                default: goto L19;
            }
        L19:
            r4 = 7
            switch(r5) {
                case 123: goto L1f;
                case 124: goto L1f;
                case 125: goto L1f;
                case 126: goto L1f;
                default: goto L1d;
            }
        L1d:
            r3 = 1
            goto L24
        L1f:
            r4 = 6
            r1 = 1
            r5 = r1
            return r5
        L23:
            r3 = 3
        L24:
            r1 = 0
            r5 = r1
            return r5
            r3 = 3
        */
        throw new UnsupportedOperationException("Method not decompiled: na.rf.a(int, java.lang.CharSequence):boolean");
    }

    public static int b(char c8, int i11, int i12, CharSequence charSequence) {
        while (i11 < i12) {
            if (charSequence.charAt(i11) != c8) {
                return i11;
            }
            i11++;
        }
        return i12;
    }

    public static int c(CharSequence charSequence, int i11, int i12) {
        while (i11 < i12) {
            char cCharAt = charSequence.charAt(i11);
            if (cCharAt != '\t' && cCharAt != ' ') {
                return i11;
            }
            i11++;
        }
        return i12;
    }
}
