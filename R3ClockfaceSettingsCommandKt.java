package titan.core.products.reflex_3;

import defpackage.fkj;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public final class R3ClockfaceSettingsCommandKt {

    @fkj
    public static final String R3_CLOCKFACE_SETTING = "r3_clockface_setting";
    private static final byte commandId = 3;
    private static final byte keyId = 18;

    @fkj
    private static HashMap<Integer, byte[]> parseData;

    static {
        parseData = new HashMap();
    }

    public static final /* synthetic */ HashMap access$getParseData$p() {
        return parseData;
    }
}