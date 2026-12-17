package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum wa implements com.google.protobuf.s0 {
    TEXT_FONT_UNKNOWN(0),
    TEXT_FONT_CORMORANT(1),
    TEXT_FONT_GRANDSTANDER(2),
    TEXT_FONT_FAUSTINA(3),
    TEXT_FONT_JOSEFIN_SLAB(4),
    TEXT_FONT_JOSEFIN_SANS(5),
    TEXT_FONT_LOBSTER_TWO(6),
    TEXT_FONT_LORA(7),
    TEXT_FONT_MONTSERRAT(8),
    TEXT_FONT_PLAYFAIR_DISPLAY(9),
    TEXT_FONT_PT_SANS(10),
    TEXT_FONT_ROBOTO(11),
    TEXT_FONT_ROBOTO_CONDENSED(12),
    TEXT_FONT_ROBOTO_MONO(13),
    TEXT_FONT_ROBOTO_SERIF(14),
    TEXT_FONT_ROBOTO_SLAB(15),
    TEXT_FONT_CAVEAT(16),
    f16231t(17),
    TEXT_FONT_FIRA_SANS(18),
    TEXT_FONT_INTER(19),
    TEXT_FONT_KALAM(20),
    TEXT_FONT_MERIENDA(21),
    TEXT_FONT_NOTO_SANS(22),
    TEXT_FONT_OPEN_SANS(23),
    TEXT_FONT_OSWALD(24),
    TEXT_FONT_PACIFICO(25),
    TEXT_FONT_POPPINS(26),
    TEXT_FONT_RALEWAY(27),
    TEXT_FONT_SHADOWS_INTO_LIGHT(28),
    TEXT_FONT_NOTO_SANS_JP(com.huawei.hms.network.embedded.a1.f11732q),
    TEXT_FONT_NOTO_SANS_KR(102),
    TEXT_FONT_NOTO_SANS_SC(103),
    TEXT_FONT_NOTO_SANS_TC(104),
    TEXT_FONT_NOTO_SERIF_JP(105),
    TEXT_FONT_NOTO_SERIF_KR(106),
    TEXT_FONT_NOTO_SERIF_SC(107),
    TEXT_FONT_NOTO_SERIF_TC(108),
    TEXT_FONT_JIANGXI_ZHUOKAI(109),
    TEXT_FONT_ZHUQUE_FANGSONG(110),
    TEXT_FONT_LXGW_WENKAI(111),
    TEXT_FONT_DEYIHEI(112),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16238b;

    wa(int i11) {
        this.f16238b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static wa a(int i11) {
        switch (i11) {
            case 0:
                return TEXT_FONT_UNKNOWN;
            case 1:
                return TEXT_FONT_CORMORANT;
            case 2:
                return TEXT_FONT_GRANDSTANDER;
            case 3:
                return TEXT_FONT_FAUSTINA;
            case 4:
                return TEXT_FONT_JOSEFIN_SLAB;
            case 5:
                return TEXT_FONT_JOSEFIN_SANS;
            case 6:
                return TEXT_FONT_LOBSTER_TWO;
            case 7:
                return TEXT_FONT_LORA;
            case 8:
                return TEXT_FONT_MONTSERRAT;
            case 9:
                return TEXT_FONT_PLAYFAIR_DISPLAY;
            case 10:
                return TEXT_FONT_PT_SANS;
            case 11:
                return TEXT_FONT_ROBOTO;
            case 12:
                return TEXT_FONT_ROBOTO_CONDENSED;
            case 13:
                return TEXT_FONT_ROBOTO_MONO;
            case 14:
                return TEXT_FONT_ROBOTO_SERIF;
            case 15:
                return TEXT_FONT_ROBOTO_SLAB;
            case 16:
                return TEXT_FONT_CAVEAT;
            case 17:
                return f16231t;
            case 18:
                return TEXT_FONT_FIRA_SANS;
            case 19:
                return TEXT_FONT_INTER;
            case 20:
                return TEXT_FONT_KALAM;
            case 21:
                return TEXT_FONT_MERIENDA;
            case 22:
                return TEXT_FONT_NOTO_SANS;
            case 23:
                return TEXT_FONT_OPEN_SANS;
            case 24:
                return TEXT_FONT_OSWALD;
            case 25:
                return TEXT_FONT_PACIFICO;
            case 26:
                return TEXT_FONT_POPPINS;
            case 27:
                return TEXT_FONT_RALEWAY;
            case 28:
                return TEXT_FONT_SHADOWS_INTO_LIGHT;
            default:
                switch (i11) {
                    case com.huawei.hms.network.embedded.a1.f11732q /* 101 */:
                        return TEXT_FONT_NOTO_SANS_JP;
                    case 102:
                        return TEXT_FONT_NOTO_SANS_KR;
                    case 103:
                        return TEXT_FONT_NOTO_SANS_SC;
                    case 104:
                        return TEXT_FONT_NOTO_SANS_TC;
                    case 105:
                        return TEXT_FONT_NOTO_SERIF_JP;
                    case 106:
                        return TEXT_FONT_NOTO_SERIF_KR;
                    case 107:
                        return TEXT_FONT_NOTO_SERIF_SC;
                    case 108:
                        return TEXT_FONT_NOTO_SERIF_TC;
                    case 109:
                        return TEXT_FONT_JIANGXI_ZHUOKAI;
                    case 110:
                        return TEXT_FONT_ZHUQUE_FANGSONG;
                    case 111:
                        return TEXT_FONT_LXGW_WENKAI;
                    case 112:
                        return TEXT_FONT_DEYIHEI;
                    default:
                        return null;
                }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f16238b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
