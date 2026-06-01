package titan.core.products.reflex_3;

import defpackage.fkj;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public final class R3SmartphoneSettingsCommandKt {

    @fkj
    public static final String R3_SMARTPHONE_SETTING = "r3_smartphone_setting";
    private static final byte commandId = 3;
    private static final byte keyId = 35;

    @fkj
    private static HashMap<Integer, byte[]> parseData;

    static {
        parseData = new HashMap();
    }

    public static final /* synthetic */ HashMap access$getParseData$p() {
        return parseData;
    }
}